# Documentación para Implementar Facturación Electrónica con la DIAN

ERP -- Módulo de Facturación\
Versión 1.0\
---

## 1. Introducción

La facturación electrónica en Colombia es un proceso regulado por la
DIAN mediante anexos técnicos que definen el formato, la estructura XML,
los requisitos de firma digital y los mecanismos de transmisión.\
Este documento describe **cómo integrar facturación electrónica en un
ERP desarrollado en Spring Boot**, detallando:

-   Pasos técnicos y funcionales.
-   Requerimientos previos.
-   Estructura de datos requerida.
-   Librerías recomendadas.
-   Arquitectura sugerida.
-   Ejemplos de clases en Java.
-   Flujo completo para emitir, firmar y transmitir facturas
    electrónicas.

------------------------------------------------------------------------

## 2. Requerimientos Previos

### 2.1 Técnicos

-   Java 17+
-   Spring Boot 3+
-   Maven
-   Acceso a un certificado digital (.pfx o .pem) para firma
-   Cuenta activa en la DIAN como facturador electrónico
-   Acceso al ambiente de pruebas Habilitación DIAN
-   Internet público con puertos salientes abiertos

### 2.2 Documentación DIAN

Debe descargarse el **Anexo Técnico de Facturación Electrónica**
(versión 1.8 o superior según fecha).

Incluye: - Estructura XML UBL 2.1 - XSD para validación -
Especificaciones de firma XAdES-EPES - Reglas de negocio

------------------------------------------------------------------------

## 3. Flujo General del Proceso

### 3.1 Flujo de emisión de factura electrónica

1.  Registrar los datos del cliente.
2.  Registrar los productos/servicios de la operación.
3.  Construir el XML UBL 2.1.
4.  Firmar el XML con XAdES-EPES.
5.  Enviar el XML firmado a la DIAN.
6.  Recibir:
    -   **ApplicationResponse**
    -   **CUFE**
    -   Estado del documento.
7.  Guardar el XML firmado, PDF y respuesta DIAN.
8.  Enviar factura al cliente.

------------------------------------------------------------------------

## 4. Datos Necesarios

### 4.1 Datos del Emisor

-   NIT
-   Razón social
-   Responsabilidad tributaria
-   Dirección, municipio, departamento, país
-   Obligaciones fiscales
-   Régimen fiscal
-   Preferiblemente código postal

### 4.2 Datos del Adquiriente

-   Tipo de documento (CC, CE, NIT)
-   Número de documento
-   Nombre/Razón social
-   Dirección y ubicación
-   Responsabilidad tributaria
-   Régimen fiscal

### 4.3 Datos de la Factura

-   Número consecutivo
-   Fecha/hora de emisión
-   Forma de pago
-   Método de pago
-   Lista de ítems:
    -   Código del producto
    -   Descripción
    -   Cantidad
    -   Valor unitario
    -   Impuestos (IVA, INC)
-   Totales:
    -   Subtotal
    -   Total impuestos
    -   Total factura

------------------------------------------------------------------------

## 5. Arquitectura Recomendada

    erp/
     └── billing/
           ├── controller/
           ├── service/
           ├── xml/
           │     ├── builder/
           │     ├── signer/
           │     └── validator/
           ├── dian/
           │     ├── client/
           │     ├── dto/
           │     └── util/
           └── repository/

------------------------------------------------------------------------

## 6. Librerías Recomendadas

### 6.1 Para firma XAdES

    <dependency>
      <groupId>xades4j</groupId>
      <artifactId>xades4j</artifactId>
      <version>1.5.1</version>
    </dependency>

### 6.2 Para construcción/validación XML

    <dependency>
      <groupId>org.w3c</groupId>
      <artifactId>dom</artifactId>
    </dependency>

    <dependency>
      <groupId>javax.xml.bind</groupId>
      <artifactId>jaxb-api</artifactId>
    </dependency>

### 6.3 Cliente HTTP

    Spring WebClient

------------------------------------------------------------------------

## 7. Modelo de Datos (Java)

### 7.1 Entidad Factura

``` java
@Entity
public class Invoice {
    @Id @GeneratedValue
    private Long id;
    private String cufe;
    private String consecutive;
    private LocalDateTime issueDate;

    @ManyToOne
    private Customer customer;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL)
    private List<InvoiceItem> items;

    private Double subtotal;
    private Double taxes;
    private Double total;

    private String dianStatus;
    private String signedXmlPath;
}
```

### 7.2 Ítems

``` java
@Entity
public class InvoiceItem {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Invoice invoice;

    private String code;
    private String description;
    private Double quantity;
    private Double unitPrice;
    private Double tax;
}
```

------------------------------------------------------------------------

## 8. Construcción del XML UBL

### 8.1 Servicio Constructor

``` java
@Service
public class UblInvoiceBuilder {

    public Document buildUblInvoice(Invoice invoice) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.newDocument();

        Element root = document.createElement("Invoice");
        root.setAttribute("xmlns", "urn:oasis:names:specification:ubl:schema:xsd:Invoice-2");
        document.appendChild(root);

        // Ejemplo: Id
        Element id = document.createElement("cbc:ID");
        id.setTextContent(invoice.getConsecutive());
        root.appendChild(id);

        return document;
    }
}
```

------------------------------------------------------------------------

## 9. Firmado del XML (XAdES-EPES)

``` java
@Service
public class XmlSigner {

    public Document sign(Document unsignedXml, String pfxPath, String password) throws Exception {
        KeyingDataProvider kp = new PKCS12KeyStoreKeyingDataProvider(
                pfxPath,
                password.toCharArray(),
                new DirectPasswordProvider(password),
                true
        );

        XadesSigner signer = new XadesBesSigningProfile(kp).newSigner();
        DOMSignedDocument signed = signer.sign(new DOMXMLSignatureunsigned(unsignedXml));

        return signed.getDocument();
    }
}
```

------------------------------------------------------------------------

## 10. Envío a la DIAN

### 10.1 Cliente REST

``` java
@Service
public class DianClient {

    private final WebClient client = WebClient.builder()
            .baseUrl("https://vpfe-hab.dian.gov.co/WcfDianCustomerServices.svc")
            .build();

    public String sendInvoice(String signedXml) {
        return client.post()
                .uri("/SendBillAsync")
                .bodyValue(signedXml)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
```

------------------------------------------------------------------------

## 11. Validación y Procesamiento de Respuesta

La DIAN responde con un **ApplicationResponse** que incluye:

-   Estado del documento
-   Código de respuesta
-   CUFE calculado
-   Resultado de validación

Ejemplo de procesamiento:

``` java
@Service
public class DianResponseService {

    public DianStatus parse(String xmlResponse) {
        // Parsear ApplicationResponse
        return new DianStatus("OK", "Documento validado correctamente");
    }
}
```

------------------------------------------------------------------------

## 12. Recomendaciones Finales

-   Implementar un sistema de reintentos para fallos.
-   Guardar siempre:
    -   XML sin firmar
    -   XML firmado
    -   ApplicationResponse
-   Validar contra los XSD oficiales antes de transmitir.
-   Mantener consecutivos sincronizados con la resolución DIAN.

------------------------------------------------------------------------

## 13. Conclusión

Este documento describe el proceso completo necesario para implementar
facturación electrónica con la DIAN en un ERP construido en Spring Boot.
Aunque el proyecto no la implementó por falta de tiempo y credenciales,
se deja este instructivo para facilitar su futura integración.

------------------------------------------------------------------------

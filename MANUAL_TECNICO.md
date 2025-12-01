# Manual Técnico - ERP API

## 1. Objetivo y Alcances del Sistema

### 1.1 Objetivo
El objetivo principal del proyecto **ERP API** es proporcionar una plataforma backend robusta, escalable y segura para la gestión integral de recursos empresariales. El sistema está diseñado para centralizar operaciones críticas como la gestión de usuarios, inventario, manufactura y facturación, sirviendo como núcleo para aplicaciones cliente (web o móvil).

### 1.2 Alcance
El sistema abarca los siguientes módulos y funcionalidades:
- **Gestión de Usuarios y Seguridad**: Autenticación, autorización basada en roles y permisos, y gestión de perfiles.
- **Facturación**: Emisión y gestión de facturas (con documentación técnica preparada para futura integración con DIAN).
- **Inventario y Productos**: Administración de productos, categorías, lotes y unidades de medida.
- **Manufactura**: Control de órdenes de producción y fórmulas.
- **Transacciones**: Registro de movimientos financieros y de inventario.
- **Integraciones**: Conexión con servicios AWS (S3, EventBridge) para almacenamiento y mensajería.

*Nota: La integración directa con la facturación electrónica de la DIAN se encuentra en fase de documentación técnica (ver `facturacion_dian_documentacion.md`), lista para ser implementada.*

## 2. Prerrequisitos

### 2.1 Requerimientos de Hardware
- **Servidor**: Mínimo 2 vCPU, 4GB RAM (Recomendado 8GB para producción).
- **Almacenamiento**: 20GB de espacio libre en disco (más almacenamiento adicional para BD y logs).
- **Red**: Conexión a internet estable para comunicación con servicios AWS y repositorios Maven.

### 2.2 Requerimientos de Software
- **Sistema Operativo**: Linux (Ubuntu/CentOS recomendado) o Windows Server.
- **Java Runtime Environment**: JDK 21.
- **Base de Datos**: PostgreSQL 14 o superior.
- **Herramientas de Construcción**: Maven 3.8+.
- **Servicios AWS**: Cuenta activa con permisos para S3, EventBridge, SQS/SNS.

## 3. Base de Datos

### 3.1 Resumen / Objetivo
El sistema utiliza **PostgreSQL** como motor de base de datos relacional para garantizar la integridad, consistencia y persistencia de los datos transaccionales del ERP.

### 3.2 Requisitos Previos
- Instancia de PostgreSQL en ejecución.
- Base de datos creada (ej. `erp_db`).
- Usuario con privilegios de DDL y DML sobre la base de datos.

### 3.3 Descripción de Bases de Datos y Diagramas
El modelo de datos se estructura en esquemas lógicos reflejados en los paquetes de entidades:
- **User/Auth**: Tablas `users`, `role`, `permission`, `module`.
- **Billing**: Tablas `electronic_invoices`, `invoice_items`, `software_config`.
- **Product**: Tablas `product`, `category`, `batche`, `measure_unit`.
- **Transaction**: Tablas para movimientos de inventario y financieros.

*(Se recomienda generar el diagrama ER actualizado utilizando herramientas de ingeniería inversa desde el esquema de base de datos generado por Hibernate).*

## 4. Aplicación
La aplicación es un monolito modular construido con **Spring Boot 3.2.5**. Expone una API RESTful documentada con OpenAPI (Swagger). La arquitectura sigue el patrón Controlador-Servicio-Repositorio, asegurando separación de responsabilidades.

## 5. Configuraciones Adicionales
El archivo `application.properties` (o `application.yml`) gestiona la configuración clave:
- **Server**: Puerto de ejecución (default: 8080).
- **Datasource**: URL JDBC, usuario y contraseña.
- **JPA**: Dialecto de Hibernate y estrategias de DDL (`update` o `validate`).
- **Security**: Claves secretas para firma de JWT.
- **AWS**: Credenciales (Access Key, Secret Key) y región.
- **Mail**: Configuración SMTP para envío de correos.

## 6. CD del Sistema (Integración y Despliegue Continuo)
El ciclo de vida de construcción se gestiona con **Maven**:
1.  **Compilación**: `mvn clean compile`
2.  **Pruebas**: `mvn test`
3.  **Empaquetado**: `mvn package` (Genera un JAR ejecutable en `target/`).
4.  **Despliegue**: Ejecución del JAR en el servidor destino (`java -jar erp-0.0.1-SNAPSHOT.jar`).

## 7. Revisión Técnica - Backend

### 7.1 Modelos Principales
A continuación se describen las entidades core del negocio:

#### 7.1.1 Usuarios y Seguridad (`co.com.flexiespumas.erp.entities.user`)
- **Users**: Entidad central de usuario. Contiene credenciales, estado y relaciones.
- **Role**: Define el rol del usuario (Admin, Operario, etc.).
- **Permission / Module**: Sistema granular de permisos asociados a módulos del sistema.

#### 7.1.2 Facturación (`co.com.flexiespumas.erp.entities.billing`)
- **ElectronicInvoices**: Cabecera de la factura.
- **InvoiceItems**: Detalle de productos/servicios facturados.
- **SoftwareConfig**: Configuración para integración con proveedores tecnológicos (DIAN).

#### 7.1.3 Productos (`co.com.flexiespumas.erp.entities.product`)
- **Product**: Maestro de productos.
- **Category**: Clasificación jerárquica.
- **Batche**: Gestión de lotes para trazabilidad.

### 7.2 Sincronización y Señales
El sistema utiliza el mecanismo de eventos de Spring Framework (`ApplicationEventPublisher`) y/o mensajería asíncrona con AWS (SQS/SNS) para desacoplar procesos complejos, como notificaciones o actualizaciones de inventario tras una venta.

## 8. Middleware y Protecciones
- **ConfigInterceptor**: Interceptor global (`GenericInterceptor`) configurado para procesar todas las peticiones HTTP, excepto rutas de documentación (Swagger) y autenticación pública.
- **Spring Security FilterChain**: Cadena de filtros que valida tokens JWT antes de permitir el acceso a recursos protegidos.
- **CORS**: Configuración para permitir peticiones desde orígenes confiables (Frontend).

## 9. Autenticación y Flujos

### 9.1 Login Global
Endpoint: `/login`
- El usuario envía credenciales (email/password).
- El sistema valida contra la base de datos (password hasheado con BCrypt).
- Si es exitoso, retorna un **JWT** firmado.

### 9.2 Recuperación de Contraseña
Endpoint: `/auth/recovery` (ejemplo)
- Se verifica el email del usuario.
- Se genera un token temporal o código.
- Se envía un correo electrónico al usuario con instrucciones.

## 10. Emails Transaccionales
Implementado mediante `spring-boot-starter-mail`. Se utiliza para:
- Recuperación de contraseñas.
- Notificaciones de sistema.
- Envío de facturas (futuro).

## 11. Administración
La administración técnica y documentación de la API se realiza a través de **Swagger UI**:
- URL Local: `http://localhost:8080/swagger-ui.html`
- Permite probar endpoints, ver esquemas de datos y códigos de respuesta.

## 12. Comandos de Gestión
El proyecto se gestiona principalmente mediante comandos Maven Wrapper (`mvnw`):
- **Limpiar y Construir**: `./mvnw clean install`
- **Ejecutar en Desarrollo**: `./mvnw spring-boot:run`
- **Ejecutar Tests**: `./mvnw test`

## 13. Configuración y Entorno

### 13.1 Base de Datos
PostgreSQL es el motor persistente. Hibernate se encarga del mapeo ORM. Se recomienda usar migraciones de base de datos (como Flyway o Liquibase, si se añaden en el futuro) para control de versiones del esquema.

### 13.2 Seguridad Web
- **Stateless**: La API no mantiene sesiones de usuario en memoria (usa JWT).
- **HTTPS**: Se recomienda encarecidamente habilitar TLS/SSL en el balanceador de carga o servidor de aplicaciones en producción.

## 14. Operación y Despliegue

### 14.1 Inicialización del Proyecto
1.  Clonar repositorio.
2.  Configurar variables de entorno en el servidor.
3.  Ejecutar el script de construcción Maven.

### 14.2 Migraciones
Actualmente, el esquema se gestiona mediante la propiedad `spring.jpa.hibernate.ddl-auto` (update/validate). Para producción, se sugiere cambiar a una herramienta de migración dedicada.

## 15. Flujos de Datos (Resumen Operativo)
1.  **Cliente** realiza petición HTTP con Token JWT.
2.  **Security Filter** valida el token.
3.  **Controller** recibe la petición y valida el cuerpo (DTO).
4.  **Service** ejecuta la lógica de negocio (cálculos, validaciones complejas).
5.  **Repository** interactúa con la BD PostgreSQL.
6.  **Respuesta** se transforma a DTO y se envía al cliente en formato JSON.

## 16. Consideraciones y Buenas Prácticas
- **Logs**: Utilizar SLF4J/Logback para trazas de error y auditoría.
- **Excepciones**: Manejo centralizado de excepciones (`@ControllerAdvice`) para respuestas de error uniformes.
- **Inyección de Dependencias**: Usar inyección por constructor (`@RequiredArgsConstructor` de Lombok) para facilitar testing.

## 17. Extensión del Sistema
Para añadir un nuevo módulo:
1.  Crear paquete en `entities`.
2.  Crear repositorio en `repositories`.
3.  Implementar lógica en `services`.
4.  Exponer endpoints en `controllers`.
5.  Actualizar DTOs en `request`/`responses`.

## 18. Estructura Mínima (Referencias Útiles)
```
src/main/java/co/com/flexiespumas/erp/
├── configs/
├── controllers/
├── entities/
├── repositories/
├── services/
└── ...
```
Ver `pom.xml` para lista completa de dependencias y versiones.

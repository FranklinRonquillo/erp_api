package co.com.flexiespumas.erp.controllers.billing;

import org.w3c.dom.*;

import co.com.flexiespumas.erp.entities.billing.BillItem;
import co.com.flexiespumas.erp.entities.transaction.Bill;

import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.time.format.DateTimeFormatter;

public class UblGenerator {

    public static void generateInvoiceXML(Bill bill) throws Exception {
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        dbFactory.setNamespaceAware(true);
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.newDocument();

        // Nodo raíz: Invoice
        Element invoice = doc.createElementNS("urn:oasis:names:specification:ubl:schema:xsd:Invoice-2", "Invoice");
        invoice.setAttribute("xmlns:cac", "urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2");
        invoice.setAttribute("xmlns:cbc", "urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2");
        doc.appendChild(invoice);

        // Cabecera UBL
        appendElement(doc, invoice, "cbc:UBLVersionID", "UBL 2.1");
        appendElement(doc, invoice, "cbc:CustomizationID", "DIAN 2.1:Factura Electrónica de Venta");
        appendElement(doc, invoice, "cbc:ProfileID", "Factura Electrónica de Venta");
        appendElement(doc, invoice, "cbc:ID", bill.getCode());
        appendElement(doc, invoice, "cbc:IssueDate", bill.getCreatedAt().format(DateTimeFormatter.ISO_DATE));
        appendElement(doc, invoice, "cbc:InvoiceTypeCode", "01");
        appendElement(doc, invoice, "cbc:DocumentCurrencyCode", "COP");

        // Emisor (empresa)
        Element supplier = doc.createElement("cac:AccountingSupplierParty");
        Element supplierParty = doc.createElement("cac:Party");
        Element supplierName = doc.createElement("cac:PartyName");
        appendElement(doc, supplierName, "cbc:Name", "Mi Empresa S.A.S");
        supplierParty.appendChild(supplierName);
        Element supplierTax = doc.createElement("cac:PartyTaxScheme");
        appendElement(doc, supplierTax, "cbc:CompanyID", "900123456");
        appendElement(doc, supplierTax, "cbc:TaxLevelCode", "R-99-PN");
        supplierParty.appendChild(supplierTax);
        supplier.appendChild(supplierParty);
        invoice.appendChild(supplier);

        // Cliente
        Element customer = doc.createElement("cac:AccountingCustomerParty");
        Element customerParty = doc.createElement("cac:Party");
        Element customerName = doc.createElement("cac:PartyName");
        appendElement(doc, customerName, "cbc:Name", bill.getClient().getName());
        customerParty.appendChild(customerName);
        Element customerTax = doc.createElement("cac:PartyTaxScheme");
        appendElement(doc, customerTax, "cbc:CompanyID", bill.getClient().getPersonalId());
        appendElement(doc, customerTax, "cbc:TaxLevelCode", "0");
        customerParty.appendChild(customerTax);
        customer.appendChild(customerParty);
        invoice.appendChild(customer);

        // Detalles de línea
        int lineId = 1;
        for (BillItem item : bill.getItems()) {
            Element invoiceLine = doc.createElement("cac:InvoiceLine");
            appendElement(doc, invoiceLine, "cbc:ID", String.valueOf(lineId++));
            appendElement(doc, invoiceLine, "cbc:InvoicedQuantity", String.valueOf(item.getQuantity()));
            appendElement(doc, invoiceLine, "cbc:LineExtensionAmount", String.format("%.2f", item.getQuantity() * item.getUnitPrice()));

            Element itemNode = doc.createElement("cac:Item");
            appendElement(doc, itemNode, "cbc:Description", item.getDescription());
            invoiceLine.appendChild(itemNode);

            Element priceNode = doc.createElement("cac:Price");
            appendElement(doc, priceNode, "cbc:PriceAmount", String.format("%.2f", item.getUnitPrice()));
            invoiceLine.appendChild(priceNode);

            invoice.appendChild(invoiceLine);
        }

        // Totales
        Element total = doc.createElement("cac:LegalMonetaryTotal");
        appendElement(doc, total, "cbc:PayableAmount", String.format("%.2f", bill.getTotal()));
        invoice.appendChild(total);

        // Guardar en archivo
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(new File("factura.xml")));

        System.out.println("✅ Archivo factura.xml generado exitosamente.");
    }

    private static void appendElement(Document doc, Element parent, String tagName, String value) {
        Element elem = doc.createElement(tagName);
        elem.setTextContent(value);
        parent.appendChild(elem);
    }
}

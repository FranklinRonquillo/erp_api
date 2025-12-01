package co.com.flexiespumas.erp.services.utils;

import com.itextpdf.text.*;
import com.itextpdf.text.Font;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.utils.FieldTypeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.responses.utils.FileResponse;
import co.com.flexiespumas.erp.services.UtilService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayOutputStream;
import java.text.*;
import java.util.*;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileGeneratorService {

    /*
     * Values
     * */
    private static final DecimalFormatSymbols US_SYMBOLS = new DecimalFormatSymbols(Locale.US);

    public ResponseEntity<Resource> getResourceResponseEntity(String fileType, List<Map<String, Object>> data, Map<String, Long> headers, String fileName) {
        MediaType mediaType;

        ByteArrayResource fileArray = switch (fileType.toLowerCase()) {
            case "excel", "xsl", "xlsx" -> {
                fileName += ".xlsx";
                mediaType = MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                yield this.generateExcelWthFormat(data, headers);
            }
            case "pdf" -> {
                fileName += ".pdf";
                mediaType = MediaType.APPLICATION_PDF;
                yield this.generatePdfWthFormat(data, headers);
            }
            case "xml" -> {
                fileName += ".xml";
                mediaType = MediaType.APPLICATION_XML;
                yield this.generateXmlWthFormat(data, headers);
            }
            case null, default -> throw new BadRequestException(ExceptionCodeEnum.C01GEFI04);
        };

        FileResponse fileResponse = new FileResponse(fileName, fileArray);
        return ResponseEntity.ok()
                .contentLength(fileResponse.getByteArrayResource().contentLength())
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileResponse.getName() + "\"")
                .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION)
                .body(fileResponse.getByteArrayResource());
    }

    public static String formatCurrency(Object value) {
        return new DecimalFormat("$#,##0.00", US_SYMBOLS).format(value);
    }

    public ByteArrayResource generateExcel(List<Map<String, Object>> data, List<String> headers) {
        try {// Crear el workbook y la hoja
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Data");

            // Crear fila de encabezados
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.size(); i++) {
                Cell headerCell = headerRow.createCell(i);
                headerCell.setCellValue(headers.get(i));
                // Aplicar estilos si es necesario (opcional)
            }

            // Rellenar los datos
            int rowIndex = 1; // Iniciamos después del encabezado
            for (Map<String, Object> rowData : data) {
                Row row = sheet.createRow(rowIndex++);
                for (int colIndex = 0; colIndex < headers.size(); colIndex++) {
                    String key = headers.get(colIndex); // Corresponde al key del mapa
                    Cell cell = row.createCell(colIndex);

                    // Obtener el valor correspondiente al key y colocar en la celda
                    Object value = rowData.get(key);
                    if (value != null) {
                        switch (value) {
                            case String s -> cell.setCellValue(s);
                            case Number number -> cell.setCellValue(number.doubleValue());
                            case Boolean b -> cell.setCellValue(b);
                            default -> cell.setCellValue(value.toString()); // Por defecto como string
                        }
                    } else {
                        cell.setCellValue("-");
                    }
                }
            }

            // Ajustar columnas al contenido
            for (int i = 0; i < headers.size(); i++) {
                sheet.autoSizeColumn(i);
            }

            // Escribir a ByteArrayResource
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                workbook.write(outputStream);
                workbook.close();
                return new ByteArrayResource(outputStream.toByteArray());
            }
        } catch (Exception e) {
            throw new BadRequestException(ExceptionCodeEnum.C01GEFI01);
        }
    }

    public ByteArrayResource generateXml(List<Map<String, Object>> data, List<String> headers) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        try {
            // Crear el documento XML
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            org.w3c.dom.Document doc = docBuilder.newDocument();

            // Crear el elemento raíz
            org.w3c.dom.Element rootElement = doc.createElement("Data");
            doc.appendChild(rootElement);

            // Recorrer los datos y agregar elementos al XML
            for (Map<String, Object> rowData : data) {
                org.w3c.dom.Element rowElement = doc.createElement("Row");
                rootElement.appendChild(rowElement);

                // Agregar cada columna como un elemento hijo del elemento "Row"
                for (String key : headers) {
                    Object value = rowData.get(key);
                    String cellValue = (value != null) ? value.toString() : "";

                    String sanitizedKey = sanitizeXmlElementName(key);

                    org.w3c.dom.Element columnElement = doc.createElement(sanitizedKey);
                    columnElement.appendChild(doc.createTextNode(cellValue));
                    rowElement.appendChild(columnElement);
                }
            }

            // Convertir el documento XML a un array de bytes
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(byteArrayOutputStream);

            transformer.transform(source, result);

        } catch (Exception e) {
            throw new BadRequestException(ExceptionCodeEnum.C01GEFI03);
        }

        return new ByteArrayResource(byteArrayOutputStream.toByteArray());
    }

    private String sanitizeXmlElementName(String name) {
        // Eliminar tildes y otros acentos
        String normalized = Normalizer.normalize(name, Normalizer.Form.NFD);
        String withoutAccents = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        // Reemplazar caracteres no permitidos en nombres XML
        return withoutAccents.replaceAll("[^a-zA-Z0-9_\\-]", "_");
    }

    public ByteArrayResource generateExcelWthFormat(List<Map<String, Object>> data, Map<String, Long> headers) {
        try {// Crear el workbook y la hoja
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Data");

            //Estilo base con bordes
            DataFormat dataFormat = workbook.createDataFormat();
            CellStyle borderedCellStyle = workbook.createCellStyle();
            borderedCellStyle.setBorderTop(BorderStyle.THIN);
            borderedCellStyle.setBorderBottom(BorderStyle.THIN);
            borderedCellStyle.setBorderLeft(BorderStyle.THIN);
            borderedCellStyle.setBorderRight(BorderStyle.THIN);
            borderedCellStyle.setWrapText(true);

            //Estilo para texto
            CellStyle textCellStyle = workbook.createCellStyle();
            textCellStyle.cloneStyleFrom(borderedCellStyle);
            textCellStyle.setDataFormat(dataFormat.getFormat("@"));

            // Estilo para fecha
            CellStyle dateCellStyle = workbook.createCellStyle();
            dateCellStyle.cloneStyleFrom(borderedCellStyle);
            dateCellStyle.setDataFormat(dataFormat.getFormat("dd/MM/yyyy"));

            // Estilo para hora
            CellStyle hourCellStyle = workbook.createCellStyle();
            hourCellStyle.cloneStyleFrom(borderedCellStyle);
            hourCellStyle.setDataFormat(dataFormat.getFormat("HH:mm"));

            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.cloneStyleFrom(borderedCellStyle); // Copiar bordes
            headerCellStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex()); // Color de fondo
            headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerCellStyle.setFont(headerFont);

            // Crear fila de encabezados
            Row headerRow = sheet.createRow(0);
            int colIndex = 0;
            for (String header : headers.keySet()) {
                Cell headerCell = headerRow.createCell(colIndex++);
                headerCell.setCellValue(header);
                headerCell.setCellStyle(headerCellStyle);
            }

            // Rellenar los datos
            int rowIndex = 1; // Iniciar después del encabezado
            for (Map<String, Object> rowData : data) {
                Row row = sheet.createRow(rowIndex++);
                colIndex = 0;
                for (Map.Entry<String, Long> entry : headers.entrySet()) {
                    String key = entry.getKey(); // Nombre del encabezado
                    Long type = entry.getValue(); // Tipo de dato
                    Cell cell = row.createCell(colIndex++);
                    Object value = rowData.get(key);

                    if (value != null) {
                        if (value instanceof String value1) {
                            if (value1.isBlank()) {
                                cell.setCellStyle(borderedCellStyle);
                                cell.setCellValue("-");
                            } else if (Objects.equals(type, FieldTypeEnum.DATE.getFieldTypeId())) {
                                try {
                                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                                    Date date = dateFormat.parse(value1);
                                    cell.setCellStyle(dateCellStyle);
                                    cell.setCellValue(date);
                                } catch (ParseException e) {
                                    cell.setCellStyle(dateCellStyle);
                                    cell.setCellValue(value1);
                                }
                            } else if (Objects.equals(type, FieldTypeEnum.HOUR.getFieldTypeId())) {
                                try {
                                    SimpleDateFormat hourFormat = new SimpleDateFormat("HH:mm");
                                    Date hour = hourFormat.parse(value1);
                                    cell.setCellStyle(hourCellStyle);
                                    cell.setCellValue(hour);
                                } catch (ParseException e) {
                                    cell.setCellStyle(hourCellStyle);
                                    cell.setCellValue(value1);
                                }
                            } else {
                                cell.setCellStyle(textCellStyle);
                                cell.setCellValue(value1);
                            }
                        } else if (value instanceof Number value1) {
                            if (Objects.equals(type, FieldTypeEnum.CURRENCY.getFieldTypeId())){
                                CellStyle currencyCellStyle = workbook.createCellStyle();
                                currencyCellStyle.cloneStyleFrom(borderedCellStyle);
                                currencyCellStyle.setDataFormat(dataFormat.getFormat("$#,##0.00"));
                                cell.setCellStyle(currencyCellStyle);
                                cell.setCellValue(value1.doubleValue());
                            } else {
                                cell.setCellStyle(borderedCellStyle);
                                cell.setCellValue(value1.doubleValue());
                            }

                        } else if (value instanceof Boolean value1) {
                            cell.setCellStyle(borderedCellStyle);
                            cell.setCellValue(value1);
                        } else if (value instanceof List<?> value1) {
                            cell.setCellStyle(borderedCellStyle);
                            cell.setCellValue(value1.toString().replace("[", "").replace("]", ""));
                        } else {
                            cell.setCellStyle(textCellStyle);
                            cell.setCellValue(value.toString()); // Por defecto como string
                        }
                    } else {
                        cell.setCellStyle(borderedCellStyle);
                        cell.setCellValue("-");
                    }
                }
            }

            // Ajustar columnas al contenido
            final int MAX_COLUMN_WIDTH = 50 * 256; // Máximo en unidades de caracteres (256 unidades por carácter)
            for (int i = 0; i < headers.size(); i++) {
                sheet.autoSizeColumn(i);
                int currentWidth = sheet.getColumnWidth(i);
                if (currentWidth > MAX_COLUMN_WIDTH) {
                    sheet.setColumnWidth(i, MAX_COLUMN_WIDTH);
                }
            }

            // Escribir a ByteArrayResource
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                workbook.write(outputStream);
                workbook.close();
                return new ByteArrayResource(outputStream.toByteArray());
            }
        } catch (Exception e) {
            throw new BadRequestException(ExceptionCodeEnum.C01GEFI01);
        }
    }

    public ByteArrayResource generatePdfWthFormat(List<Map<String, Object>> data, Map<String, Long> headers) {
        Document document = new Document(headers.size() > 12 ? PageSize.A2.rotate() : PageSize.A4.rotate());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Crear una tabla con el número de columnas según los headers
            PdfPTable table = new PdfPTable(headers.size());
            table.setWidthPercentage(100);

            // Configurar la fuente
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
            Font bodyFont = new Font(Font.FontFamily.HELVETICA, 10);

            // Agregar los headers
            for (String header : headers.keySet()) {
                PdfPCell headerCell = new PdfPCell(new Phrase(header, headerFont));
                headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(headerCell);
            }

            // Agregar los datos
            for (Map<String, Object> rowData : data) {
                for (Map.Entry<String, Long> entry : headers.entrySet()) {
                    String key = entry.getKey();
                    Long type = entry.getValue();
                    Object value = rowData.get(key);
                    String cellValue = "-";
                    if (value != null) {
                        if (value instanceof List<?> value1) {
                            cellValue = value1.toString().replace("[", "").replace("]", "");
                        } else {
                            cellValue = Objects.equals(type, FieldTypeEnum.CURRENCY.getFieldTypeId()) ? UtilService.formatCurrency(value) : value.toString();
                        }
                    }
                    PdfPCell cell = new PdfPCell(new Phrase(cellValue, bodyFont));
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    table.addCell(cell);
                }
            }

            document.add(table);
            document.close();
        } catch (DocumentException e) {
            throw new BadRequestException(ExceptionCodeEnum.C01GEFI02);
        }

        return new ByteArrayResource(out.toByteArray());
    }

    public ByteArrayResource generateXmlWthFormat(List<Map<String, Object>> data, Map<String, Long> headers) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        try {
            // Crear el documento XML
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            org.w3c.dom.Document doc = docBuilder.newDocument();

            // Crear el elemento raíz
            org.w3c.dom.Element rootElement = doc.createElement("Data");
            doc.appendChild(rootElement);

            // Recorrer los datos y agregar elementos al XML
            for (Map<String, Object> rowData : data) {
                org.w3c.dom.Element rowElement = doc.createElement("Row");
                rootElement.appendChild(rowElement);

                // Agregar cada columna como un elemento hijo del elemento "Row"
                for (Map.Entry<String, Long> entry : headers.entrySet()) {
                    String key = entry.getKey();
                    Long type = entry.getValue();
                    Object value = rowData.get(key);
                    String cellValue = "";
                    if (value != null) {
                        if (value instanceof List<?> value1) {
                            cellValue = value1.toString().replace("[", "").replace("]", "");
                        } else {
                            cellValue = Objects.equals(type, FieldTypeEnum.CURRENCY.getFieldTypeId()) ? UtilService.formatCurrency(value) : value.toString();
                        }
                    }

                    String sanitizedKey = sanitizeXmlElementName(key);

                    org.w3c.dom.Element columnElement = doc.createElement(sanitizedKey);
                    columnElement.appendChild(doc.createTextNode(cellValue));
                    rowElement.appendChild(columnElement);
                }
            }

            // Convertir el documento XML a un array de bytes
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(byteArrayOutputStream);

            transformer.transform(source, result);

        } catch (Exception e) {
            throw new BadRequestException(ExceptionCodeEnum.C01GEFI03);
        }

        return new ByteArrayResource(byteArrayOutputStream.toByteArray());
    }
}

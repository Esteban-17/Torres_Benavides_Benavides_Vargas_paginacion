package co.edu.uptc.utilities;

import javafx.collections.ObservableList;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import co.edu.uptc.view.TablaResultados.FilaResultado;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utilidad para exportar resultados a archivos Excel.
 */
public class ExportadorExcel {
    
    /**
     * Exporta los resultados de una simulación a un archivo Excel
     * @param data datos de la simulación
     * @param algorithmName nombre del algoritmo (FIFO o LRU)
     */
    public static void exportarResultados(ObservableList<FilaResultado> data, String algorithmName) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Resultados " + algorithmName);
        
        // Crear estilos
        CellStyle headerStyle = createHeaderStyle(workbook);
        CellStyle faultStyle = createFaultStyle(workbook);
        CellStyle hitStyle = createHitStyle(workbook);
        
        // Crear encabezados
        Row headerRow = sheet.createRow(0);
        String[] headers;
        
        if ("LRU".equals(algorithmName)) {
            headers = new String[]{"Acceso", "Página", "Estado Memoria", "¿Fallo?", "Víctima", "LRU (menos reciente)"};
        } else {
            headers = new String[]{"Acceso", "Página", "Estado Memoria", "¿Fallo?", "Víctima"};
        }
        
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Llenar datos
        int rowNum = 1;
        for (FilaResultado fila : data) {
            Row row = sheet.createRow(rowNum++);
            
            Cell cell0 = row.createCell(0);
            cell0.setCellValue(fila.getAccessNumber());
            
            Cell cell1 = row.createCell(1);
            cell1.setCellValue(fila.getPage());
            
            Cell cell2 = row.createCell(2);
            cell2.setCellValue(fila.getMemoryState());
            
            Cell cell3 = row.createCell(3);
            cell3.setCellValue(fila.getFaultSymbol());
            
            Cell cell4 = row.createCell(4);
            cell4.setCellValue(fila.getVictimInfo());
            
            // Aplicar estilo según si es fallo o hit
            CellStyle rowStyle = fila.isFault() ? faultStyle : hitStyle;
            for (int i = 0; i < (("LRU".equals(algorithmName)) ? 6 : 5); i++) {
                row.getCell(i).setCellStyle(rowStyle);
            }
            
            if ("LRU".equals(algorithmName)) {
                Cell cell5 = row.createCell(5);
                cell5.setCellValue(fila.getLruPage());
                cell5.setCellStyle(rowStyle);
            }
        }
        
        // Ajustar ancho de columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        // Guardar archivo
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = "resultados/resultados_" + algorithmName + "_" + timestamp + ".xlsx";
            
            // Crear directorio si no existe
            new java.io.File("resultados").mkdirs();
            
            FileOutputStream outputStream = new FileOutputStream(filename);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            
            System.out.println("Archivo exportado: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Crea el estilo para los encabezados
     */
    private static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
    
    /**
     * Crea el estilo para filas con fallo
     */
    private static CellStyle createFaultStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.ROSE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
    
    /**
     * Crea el estilo para filas con hit
     */
    private static CellStyle createHitStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
    
    /**
     * Exporta las estadísticas de comparación a Excel
     */
    public static void exportarComparacion(String[][] data, String filename) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Comparación FIFO vs LRU");
        
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        // Crear datos
        int rowNum = 0;
        for (String[] rowData : data) {
            Row row = sheet.createRow(rowNum++);
            for (int i = 0; i < rowData.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(rowData[i]);
                if (rowNum == 1) {
                    cell.setCellStyle(headerStyle);
                }
            }
        }
        
        // Ajustar columnas
        for (int i = 0; i < data[0].length; i++) {
            sheet.autoSizeColumn(i);
        }
        
        // Guardar
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fullFilename = "resultados/" + filename + "_" + timestamp + ".xlsx";
            
            new java.io.File("resultados").mkdirs();
            
            FileOutputStream outputStream = new FileOutputStream(fullFilename);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
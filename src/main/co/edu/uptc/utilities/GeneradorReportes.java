package co.edu.uptc.utilities;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.*;

import co.edu.uptc.controller.ComparacionController;
import co.edu.uptc.model.EstadisticasSimulacion;
import co.edu.uptc.model.ResultadoAcceso;

import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Utilidad para generar reportes en PDF.
 */
public class GeneradorReportes {
    
    private static final float MARGIN = 50;
    private static final float FONT_SIZE = 12;
    private static final float LEADING = 14.5f;
    
    /**
     * Genera un reporte PDF completo con los resultados de ambas simulaciones
     */
    public static void generarReportePDF(List<ResultadoAcceso> fifoHistory,
                                        List<ResultadoAcceso> lruHistory,
                                        EstadisticasSimulacion fifoStats,
                                        EstadisticasSimulacion lruStats,
                                        ComparacionController comparacionController) throws IOException {
        
        // Crear directorio si no existe
        new java.io.File("resultados").mkdirs();
        
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = "resultados/reporte_completo_" + timestamp + ".pdf";
        
        PDDocument document = new PDDocument();
        
        try {
            // Página 1: Portada
            addCoverPage(document);
            
            // Página 2: Resultados FIFO
            addSimulationResults(document, "FIFO", fifoHistory, fifoStats);
            
            // Página 3: Resultados LRU
            addSimulationResults(document, "LRU", lruHistory, lruStats);
            
            // Página 4: Comparación
            addComparisonPage(document, fifoStats, lruStats, comparacionController);
            
            // Página 5: Análisis detallado
            addDetailedAnalysis(document, comparacionController);
            
            // Guardar documento
            document.save(filename);
            System.out.println("Reporte PDF generado: " + filename);
            
        } finally {
            document.close();
        }
    }
    
    /**
     * Agrega la portada del reporte
     */
    private static void addCoverPage(PDDocument document) throws IOException {
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        
        try {
            float pageHeight = page.getMediaBox().getHeight();
            float pageWidth = page.getMediaBox().getWidth();
            
            // Título
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 24);
            contentStream.newLineAtOffset(MARGIN, pageHeight - 200);
            contentStream.showText("SIMULACIÓN DE PAGINACIÓN");
            contentStream.endText();
            
            // Subtítulo
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
            contentStream.newLineAtOffset(MARGIN, pageHeight - 240);
            contentStream.showText("Algoritmos FIFO y LRU");
            contentStream.endText();
            
            // Información
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA, 12);
            contentStream.newLineAtOffset(MARGIN, pageHeight - 300);
            contentStream.showText("Universidad Pedagógica y Tecnológica de Colombia");
            contentStream.endText();
            
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA, 12);
            contentStream.newLineAtOffset(MARGIN, pageHeight - 320);
            contentStream.showText("Sistemas Operativos - Taller #2");
            contentStream.endText();
            
            // Fecha
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA, 12);
            contentStream.newLineAtOffset(MARGIN, pageHeight - 360);
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            contentStream.showText("Fecha de generación: " + fecha);
            contentStream.endText();
            
        } finally {
            contentStream.close();
        }
    }
    
    /**
     * Agrega los resultados de una simulación
     */
    private static void addSimulationResults(PDDocument document, String algorithmName,
                                            List<ResultadoAcceso> history,
                                            EstadisticasSimulacion stats) throws IOException {
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        
        try {
            float pageHeight = page.getMediaBox().getHeight();
            float yPosition = pageHeight - MARGIN;
            
            // Título
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Resultados - Algoritmo " + algorithmName);
            contentStream.endText();
            
            yPosition -= 40;
            
            // Estadísticas
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Estadísticas:");
            contentStream.endText();
            
            yPosition -= 25;
            
            String[] statsLines = {
                "Accesos totales: 20",
                "Fallos de página: " + stats.getTotalFaults(),
                "Tasa de fallos: " + stats.getFaultRateFormatted(),
                "Reemplazos realizados: " + stats.getTotalReplacements(),
                "Hits: " + (20 - stats.getTotalFaults()),
                "Hit rate: " + String.format("%.2f%%", ((20.0 - stats.getTotalFaults()) / 20.0) * 100)
            };
            
            contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE);
            for (String line : statsLines) {
                contentStream.beginText();
                contentStream.newLineAtOffset(MARGIN + 20, yPosition);
                contentStream.showText(line);
                contentStream.endText();
                yPosition -= LEADING;
            }
            
            yPosition -= 20;
            
            // Tabla de resultados (primeros 10 accesos)
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Tabla de Accesos (primeros 10):");
            contentStream.endText();
            
            yPosition -= 25;
            
            // Encabezados de tabla
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 10);
            contentStream.beginText();
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Acc  Pág  Estado      Fallo  Víctima");
            contentStream.endText();
            
            yPosition -= 15;
            
            // Datos de tabla
            contentStream.setFont(PDType1Font.HELVETICA, 9);
            for (int i = 0; i < Math.min(10, history.size()); i++) {
                ResultadoAcceso result = history.get(i);
                String line = String.format("%-4d %-4d %-12s %-6s %s",
                    i + 1,
                    result.getPageNumber(),
                    result.getMemoryStateAsString(),
                    result.getFaultSymbol(),
                    result.getVictimInfo()
                );
                
                contentStream.beginText();
                contentStream.newLineAtOffset(MARGIN, yPosition);
                contentStream.showText(line);
                contentStream.endText();
                yPosition -= 12;
            }
            
        } finally {
            contentStream.close();
        }
    }
    
    /**
     * Agrega la página de comparación
     */
    private static void addComparisonPage(PDDocument document,
                                         EstadisticasSimulacion fifoStats,
                                         EstadisticasSimulacion lruStats,
                                         ComparacionController controller) throws IOException {
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        
        try {
            float pageHeight = page.getMediaBox().getHeight();
            float yPosition = pageHeight - MARGIN;
            
            // Título
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Comparación FIFO vs LRU");
            contentStream.endText();
            
            yPosition -= 40;
            
            // Tabla comparativa
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
            contentStream.beginText();
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Métrica                    FIFO      LRU     Diferencia");
            contentStream.endText();
            
            yPosition -= 20;
            
            contentStream.setFont(PDType1Font.HELVETICA, 11);
            
            String[][] comparisons = {
                {"Fallos de página", 
                 String.valueOf(fifoStats.getTotalFaults()),
                 String.valueOf(lruStats.getTotalFaults()),
                 String.format("%+d", fifoStats.getTotalFaults() - lruStats.getTotalFaults())},
                {"Tasa de fallos",
                 String.format("%.2f%%", fifoStats.getFaultRate()),
                 String.format("%.2f%%", lruStats.getFaultRate()),
                 String.format("%+.2f%%", fifoStats.getFaultRate() - lruStats.getFaultRate())},
                {"Reemplazos",
                 String.valueOf(fifoStats.getTotalReplacements()),
                 String.valueOf(lruStats.getTotalReplacements()),
                 String.format("%+d", fifoStats.getTotalReplacements() - lruStats.getTotalReplacements())}
            };
            
            for (String[] row : comparisons) {
                String line = String.format("%-26s %-9s %-8s %s", row[0], row[1], row[2], row[3]);
                contentStream.beginText();
                contentStream.newLineAtOffset(MARGIN, yPosition);
                contentStream.showText(line);
                contentStream.endText();
                yPosition -= LEADING;
            }
            
            yPosition -= 30;
            
            // Mejor algoritmo
            var comparison = controller.compareAlgorithms(fifoStats, lruStats);
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Mejor Algoritmo: " + comparison.get("betterAlgorithm"));
            contentStream.endText();
            
            yPosition -= 30;
            
            // Razón (con wrapping de texto)
            contentStream.setFont(PDType1Font.HELVETICA, 11);
            String reason = (String) comparison.get("reason");
            String[] reasonLines = wrapText(reason, 80);
            
            for (String line : reasonLines) {
                contentStream.beginText();
                contentStream.newLineAtOffset(MARGIN, yPosition);
                contentStream.showText(line);
                contentStream.endText();
                yPosition -= LEADING;
            }
            
        } finally {
            contentStream.close();
        }
    }
    
    /**
     * Agrega la página de análisis detallado
     */
    private static void addDetailedAnalysis(PDDocument document,
                                           ComparacionController controller) throws IOException {
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        
        try {
            float pageHeight = page.getMediaBox().getHeight();
            float yPosition = pageHeight - MARGIN;
            
            // Título
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText("Análisis Detallado");
            contentStream.endText();
            
            yPosition -= 40;
            
            // Anomalía de Belady
            addAnalysisSection(contentStream, "1. Anomalía de Belady", 
                              controller.analyzeBelady(), yPosition);
            
        } finally {
            contentStream.close();
        }
    }
    
    /**
     * Agrega una sección de análisis
     */
    private static void addAnalysisSection(PDPageContentStream contentStream,
                                          String title, String content,
                                          float startY) throws IOException {
        float yPosition = startY;
        
        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText(title);
        contentStream.endText();
        
        yPosition -= 20;
        
        contentStream.setFont(PDType1Font.HELVETICA, 10);
        String[] lines = wrapText(content, 90);
        
        for (String line : lines) {
            if (yPosition < MARGIN + 50) break; // No escribir fuera de la página
            contentStream.beginText();
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText(line);
            contentStream.endText();
            yPosition -= 12;
        }
    }
    
    /**
     * Divide el texto en líneas de longitud máxima
     */
    private static String[] wrapText(String text, int maxLength) {
        String[] words = text.split(" ");
        java.util.List<String> lines = new java.util.ArrayList<>();
        StringBuilder currentLine = new StringBuilder();
        
        for (String word : words) {
            if (currentLine.length() + word.length() + 1 > maxLength) {
                lines.add(currentLine.toString());
                currentLine = new StringBuilder(word);
            } else {
                if (currentLine.length() > 0) {
                    currentLine.append(" ");
                }
                currentLine.append(word);
            }
        }
        
        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }
        
        return lines.toArray(new String[0]);
    }
}
package co.edu.uptc.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Map;

import co.edu.uptc.controller.ComparacionController;
import co.edu.uptc.controller.SimulacionController;
import co.edu.uptc.model.EstadisticasSimulacion;
import co.edu.uptc.utilities.GeneradorReportes;

/**
 * Panel de comparación entre FIFO y LRU.
 * Muestra estadísticas comparativas, gráficas y análisis.
 */
public class PanelComparacion extends VBox {
    
    private SimulacionController simulacionController;
    private ComparacionController comparacionController;
    
    // Componentes de la interfaz
    private Button btnGenerateReport;
    private Button btnExportPDF;
    
    private TableView<MetricRow> comparisonTable;
    private BarChart<String, Number> faultsChart;
    private TextArea analysisArea;
    
    /**
     * Constructor
     */
    public PanelComparacion(SimulacionController simulacionController, 
                           ComparacionController comparacionController) {
        this.simulacionController = simulacionController;
        this.comparacionController = comparacionController;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    /**
     * Inicializa los componentes
     */
    private void initializeComponents() {
        // Botones
        btnGenerateReport = new Button("Generar Análisis Completo");
        btnGenerateReport.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        
        btnExportPDF = new Button("Exportar a PDF");
        btnExportPDF.setStyle("-fx-background-color: #FF5722; -fx-text-fill: white; -fx-font-weight: bold;");
        
        // Tabla de comparación
        comparisonTable = createComparisonTable();
        
        // Gráfica de barras
        faultsChart = createBarChart();
        
        // Área de análisis
        analysisArea = new TextArea();
        analysisArea.setEditable(false);
        analysisArea.setPrefHeight(300);
        analysisArea.setWrapText(true);
        analysisArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");
        analysisArea.setText("Ejecute ambas simulaciones (FIFO y LRU) para ver el análisis comparativo.");
    }
    
    /**
     * Crea la tabla de comparación
     */
    @SuppressWarnings("unchecked")
    private TableView<MetricRow> createComparisonTable() {
        TableView<MetricRow> table = new TableView<>();
        
        TableColumn<MetricRow, String> colMetric = new TableColumn<>("Métrica");
        colMetric.setCellValueFactory(data -> data.getValue().metricProperty());
        colMetric.setMinWidth(200);
        
        TableColumn<MetricRow, String> colFIFO = new TableColumn<>("FIFO");
        colFIFO.setCellValueFactory(data -> data.getValue().fifoValueProperty());
        colFIFO.setMinWidth(150);
        colFIFO.setStyle("-fx-alignment: CENTER;");
        
        TableColumn<MetricRow, String> colLRU = new TableColumn<>("LRU");
        colLRU.setCellValueFactory(data -> data.getValue().lruValueProperty());
        colLRU.setMinWidth(150);
        colLRU.setStyle("-fx-alignment: CENTER;");
        
        TableColumn<MetricRow, String> colDiff = new TableColumn<>("Diferencia");
        colDiff.setCellValueFactory(data -> data.getValue().differenceProperty());
        colDiff.setMinWidth(150);
        colDiff.setStyle("-fx-alignment: CENTER;");
        
        table.getColumns().addAll(colMetric, colFIFO, colLRU, colDiff);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(200);
        
        return table;
    }
    
    /**
     * Crea la gráfica de barras
     */
    private BarChart<String, Number> createBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Algoritmo");
        
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Cantidad");
        
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Comparación de Fallos de Página");
        chart.setPrefHeight(300);
        chart.setLegendVisible(false);
        
        return chart;
    }
    
    /**
     * Configura el layout
     */
    private void setupLayout() {
        this.setPadding(new Insets(15));
        this.setSpacing(15);
        
        // Panel superior
        HBox topPanel = createTopPanel();
        
        // Panel de tabla y gráfica
        HBox middlePanel = new HBox(15);
        VBox tablePanel = new VBox(10);
        tablePanel.setPadding(new Insets(10));
        tablePanel.setStyle("-fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: white;");
        Label tableLabel = new Label("Tabla Comparativa de Métricas:");
        tableLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        tablePanel.getChildren().addAll(tableLabel, comparisonTable);
        
        VBox chartPanel = new VBox(10);
        chartPanel.setPadding(new Insets(10));
        chartPanel.setStyle("-fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: white;");
        chartPanel.getChildren().add(faultsChart);
        
        HBox.setHgrow(tablePanel, Priority.ALWAYS);
        HBox.setHgrow(chartPanel, Priority.ALWAYS);
        middlePanel.getChildren().addAll(tablePanel, chartPanel);
        
        // Panel de análisis
        VBox analysisPanel = new VBox(10);
        analysisPanel.setPadding(new Insets(10));
        analysisPanel.setStyle("-fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: white;");
        Label analysisLabel = new Label("Análisis Detallado:");
        analysisLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        analysisPanel.getChildren().addAll(analysisLabel, analysisArea);
        VBox.setVgrow(analysisArea, Priority.ALWAYS);
        
        this.getChildren().addAll(topPanel, middlePanel, analysisPanel);
    }
    
    /**
     * Crea el panel superior
     */
    private HBox createTopPanel() {
        HBox panel = new HBox(10);
        panel.setAlignment(Pos.CENTER_LEFT);
        panel.setPadding(new Insets(10));
        panel.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 5;");
        
        Label title = new Label("Análisis Comparativo: FIFO vs LRU");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.getChildren().addAll(btnGenerateReport, btnExportPDF);
        
        panel.getChildren().addAll(title, spacer, buttonBox);
        
        return panel;
    }
    
    /**
     * Configura los manejadores de eventos
     */
    private void setupEventHandlers() {
        btnGenerateReport.setOnAction(e -> generateCompleteAnalysis());
        btnExportPDF.setOnAction(e -> exportToPDF());
    }
    
    /**
     * Actualiza la comparación con los datos actuales
     */
    public void updateComparison() {
        if (!simulacionController.areSimulationsComplete()) {
            showAlert("Simulaciones Incompletas", 
                     "Debe ejecutar ambas simulaciones (FIFO y LRU) antes de ver la comparación.",
                     Alert.AlertType.WARNING);
            return;
        }
        
        EstadisticasSimulacion fifoStats = simulacionController.getFIFOStats();
        EstadisticasSimulacion lruStats = simulacionController.getLRUStats();
        
        updateComparisonTable(fifoStats, lruStats);
        updateChart(fifoStats, lruStats);
        displayBasicComparison(fifoStats, lruStats);
    }
    
    /**
     * Actualiza la tabla de comparación
     */
    private void updateComparisonTable(EstadisticasSimulacion fifoStats, EstadisticasSimulacion lruStats) {
        comparisonTable.getItems().clear();
        
        int faultsDiff = fifoStats.getTotalFaults() - lruStats.getTotalFaults();
        double rateDiff = fifoStats.getFaultRate() - lruStats.getFaultRate();
        int replacementsDiff = fifoStats.getTotalReplacements() - lruStats.getTotalReplacements();
        
        comparisonTable.getItems().addAll(
            new MetricRow("Fallos de página totales",
                         String.valueOf(fifoStats.getTotalFaults()),
                         String.valueOf(lruStats.getTotalFaults()),
                         String.format("%+d", faultsDiff)),
            
            new MetricRow("Tasa de fallos (%)",
                         String.format("%.2f%%", fifoStats.getFaultRate()),
                         String.format("%.2f%%", lruStats.getFaultRate()),
                         String.format("%+.2f%%", rateDiff)),
            
            new MetricRow("Reemplazos realizados",
                         String.valueOf(fifoStats.getTotalReplacements()),
                         String.valueOf(lruStats.getTotalReplacements()),
                         String.format("%+d", replacementsDiff)),
            
            new MetricRow("Hits",
                         String.valueOf(20 - fifoStats.getTotalFaults()),
                         String.valueOf(20 - lruStats.getTotalFaults()),
                         String.format("%+d", lruStats.getTotalFaults() - fifoStats.getTotalFaults())),
            
            new MetricRow("Mejor algoritmo",
                         "-",
                         "-",
                         comparacionController.compareAlgorithms(fifoStats, lruStats)
                             .get("betterAlgorithm").toString())
        );
    }
    
    /**
     * Actualiza la gráfica
     */
    private void updateChart(EstadisticasSimulacion fifoStats, EstadisticasSimulacion lruStats) {
        faultsChart.getData().clear();
        
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Fallos de Página");
        
        series.getData().add(new XYChart.Data<>("FIFO", fifoStats.getTotalFaults()));
        series.getData().add(new XYChart.Data<>("LRU", lruStats.getTotalFaults()));
        
        faultsChart.getData().add(series);
    }
    
    /**
     * Muestra la comparación básica
     */
    private void displayBasicComparison(EstadisticasSimulacion fifoStats, EstadisticasSimulacion lruStats) {
        Map<String, Object> comparison = comparacionController.compareAlgorithms(fifoStats, lruStats);
        
        StringBuilder text = new StringBuilder();
        text.append("═══════════════════════════════════════════════════════════\n");
        text.append("            COMPARACIÓN BÁSICA FIFO vs LRU\n");
        text.append("═══════════════════════════════════════════════════════════\n\n");
        
        text.append("MEJOR ALGORITMO: ").append(comparison.get("betterAlgorithm")).append("\n\n");
        text.append("RAZÓN:\n").append(comparison.get("reason")).append("\n\n");
        
        if ((double) comparison.get("improvementPercentage") != 0) {
            text.append(String.format("MEJORA: %.2f%%\n\n", comparison.get("improvementPercentage")));
        }
        
        text.append("Para ver el análisis completo, presione 'Generar Análisis Completo'.\n");
        
        analysisArea.setText(text.toString());
    }
    
    /**
     * Genera el análisis completo
     */
    private void generateCompleteAnalysis() {
        if (!simulacionController.areSimulationsComplete()) {
            showAlert("Simulaciones Incompletas", 
                     "Debe ejecutar ambas simulaciones antes de generar el análisis.",
                     Alert.AlertType.WARNING);
            return;
        }
        
        EstadisticasSimulacion fifoStats = simulacionController.getFIFOStats();
        EstadisticasSimulacion lruStats = simulacionController.getLRUStats();
        
        String analysis = comparacionController.generateComprehensiveComparison(fifoStats, lruStats);
        analysisArea.setText(analysis);
        
        showAlert("Análisis Generado", 
                 "El análisis completo ha sido generado exitosamente.",
                 Alert.AlertType.INFORMATION);
    }
    
    /**
     * Exporta a PDF
     */
    private void exportToPDF() {
        if (!simulacionController.areSimulationsComplete()) {
            showAlert("Simulaciones Incompletas", 
                     "Debe ejecutar ambas simulaciones antes de exportar.",
                     Alert.AlertType.WARNING);
            return;
        }
        
        try {
            GeneradorReportes.generarReportePDF(
                simulacionController.getFIFOHistory(),
                simulacionController.getLRUHistory(),
                simulacionController.getFIFOStats(),
                simulacionController.getLRUStats(),
                comparacionController
            );
            
            showAlert("Exportación Exitosa", 
                     "El reporte PDF ha sido generado exitosamente en la carpeta 'resultados'.",
                     Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Error de Exportación", 
                     "Error al generar el PDF: " + e.getMessage(),
                     Alert.AlertType.ERROR);
        }
    }
    
    /**
     * Muestra un diálogo de alerta
     */
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Clase interna para las filas de la tabla de métricas
     */
    public static class MetricRow {
        private final javafx.beans.property.SimpleStringProperty metric;
        private final javafx.beans.property.SimpleStringProperty fifoValue;
        private final javafx.beans.property.SimpleStringProperty lruValue;
        private final javafx.beans.property.SimpleStringProperty difference;
        
        public MetricRow(String metric, String fifoValue, String lruValue, String difference) {
            this.metric = new javafx.beans.property.SimpleStringProperty(metric);
            this.fifoValue = new javafx.beans.property.SimpleStringProperty(fifoValue);
            this.lruValue = new javafx.beans.property.SimpleStringProperty(lruValue);
            this.difference = new javafx.beans.property.SimpleStringProperty(difference);
        }
        
        public javafx.beans.property.SimpleStringProperty metricProperty() { return metric; }
        public javafx.beans.property.SimpleStringProperty fifoValueProperty() { return fifoValue; }
        public javafx.beans.property.SimpleStringProperty lruValueProperty() { return lruValue; }
        public javafx.beans.property.SimpleStringProperty differenceProperty() { return difference; }
    }
}
package co.edu.uptc.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.List;

import co.edu.uptc.controller.SimulacionController;
import co.edu.uptc.model.ResultadoAcceso;

/**
 * Panel de simulación para el algoritmo FIFO.
 */
public class PanelSimulacionFIFO extends VBox {

    private SimulacionController controller;

    // Componentes de la interfaz
    private Button btnExecute;
    private Button btnStepByStep;
    private Button btnReset;
    private Button btnExport;

    private ComponenteMarcoMemoria memoryDisplay;
    private TablaResultados resultsTable;
    private TextArea statsArea;

    private int currentStep;
    private boolean stepMode;

    /**
     * Constructor del panel FIFO
     */
    public PanelSimulacionFIFO(SimulacionController controller) {
        this.controller = controller;
        this.currentStep = 0;
        this.stepMode = false;

        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }

    /**
     * Inicializa los componentes de la interfaz
     */
    private void initializeComponents() {
        // Botones de control
        btnExecute = new Button("Ejecutar Simulación Completa");
        btnExecute.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");

        btnStepByStep = new Button("Ejecutar Paso a Paso");
        btnStepByStep.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");

        btnReset = new Button("Reiniciar");
        btnReset.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");

        btnExport = new Button("Exportar Resultados");
        btnExport.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-weight: bold;");
        btnExport.setDisable(true);

        // Componentes de visualización
        memoryDisplay = new ComponenteMarcoMemoria("FIFO");
        resultsTable = new TablaResultados("FIFO");

        // Área de estadísticas
        statsArea = new TextArea();
        statsArea.setEditable(false);
        statsArea.setPrefHeight(150);
        statsArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");
        statsArea.setText("Ejecute la simulación para ver las estadísticas...");
    }

    /**
     * Configura el layout del panel
     */
    private void setupLayout() {
        this.setPadding(new Insets(15));
        this.setSpacing(15);

        // Panel superior con título y botones
        HBox topPanel = createTopPanel();

        // Panel central con visualización de memoria
        VBox memoryPanel = createMemoryPanel();

        // Panel de tabla de resultados
        VBox tablePanel = createTablePanel();

        // Panel de estadísticas
        VBox statsPanel = createStatsPanel();

        // Agregar todos los paneles
        this.getChildren().addAll(topPanel, memoryPanel, tablePanel, statsPanel);
    }

    /**
     * Crea el panel superior con título y botones
     */
    private HBox createTopPanel() {
        HBox topPanel = new HBox(10);
        topPanel.setAlignment(Pos.CENTER_LEFT);
        topPanel.setPadding(new Insets(10));
        topPanel.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 5;");

        Label title = new Label("Algoritmo FIFO (First In First Out)");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.getChildren().addAll(btnExecute, btnStepByStep, btnReset, btnExport);

        topPanel.getChildren().addAll(title, spacer, buttonBox);

        return topPanel;
    }

    /**
     * Crea el panel de visualización de memoria
     */
    private VBox createMemoryPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));
        panel.setStyle(
                "-fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: white;");

        Label label = new Label("Estado de la Memoria Física (4 marcos):");
        label.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        panel.getChildren().addAll(label, memoryDisplay);

        return panel;
    }

    /**
     * Crea el panel de tabla de resultados
     */
    private VBox createTablePanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));
        panel.setStyle(
                "-fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: white;");

        Label label = new Label("Historial de Accesos a Páginas:");
        label.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        panel.getChildren().addAll(label, resultsTable);
        VBox.setVgrow(resultsTable, Priority.ALWAYS);

        return panel;
    }

    /**
     * Crea el panel de estadísticas
     */
    private VBox createStatsPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));
        panel.setStyle(
                "-fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: white;");

        Label label = new Label("Estadísticas de la Simulación:");
        label.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        panel.getChildren().addAll(label, statsArea);

        return panel;
    }

    /**
     * Configura los manejadores de eventos
     */
    private void setupEventHandlers() {
        // Ejecutar simulación completa
        btnExecute.setOnAction(e -> executeFullSimulation());

        // Ejecutar paso a paso
        btnStepByStep.setOnAction(e -> executeStepByStep());

        // Reiniciar
        btnReset.setOnAction(e -> resetSimulation());

        // Exportar
        btnExport.setOnAction(e -> exportResults());
    }

    /**
     * Ejecuta la simulación completa
     */
    private void executeFullSimulation() {
        stepMode = false;
        resultsTable.clear();

        List<ResultadoAcceso> results = controller.executeFIFOSimulation();

        // Mostrar todos los resultados
        for (int i = 0; i < results.size(); i++) {
            resultsTable.addResult(results.get(i), i + 1);
        }

        // Actualizar visualización de memoria
        memoryDisplay.updateState(controller.getFIFOCurrentState());

        // Mostrar estadísticas
        displayStatistics();

        // Habilitar exportación
        btnExport.setDisable(false);

        showAlert("Simulación Completa", "La simulación FIFO ha finalizado exitosamente.", Alert.AlertType.INFORMATION);
    }

    /**
     * Ejecuta la simulación paso a paso
     */
    private void executeStepByStep() {
        if (!stepMode) {
            // Iniciar modo paso a paso
            stepMode = true;
            currentStep = 0;
            resultsTable.clear();
            controller.resetFIFOSimulation();
            btnExecute.setDisable(true);
            btnStepByStep.setText("Siguiente Paso");
        }

        if (currentStep < 20) {
            // Ejecutar un paso
            ResultadoAcceso result = controller.executeFIFOStep(currentStep);
            resultsTable.addResult(result, currentStep + 1);
            memoryDisplay.updateState(controller.getFIFOCurrentState());
            memoryDisplay.highlightChange(result.getVictimFrame() != null ? result.getVictimFrame() : -1);

            currentStep++;

            // Actualizar estadísticas parciales
            displayPartialStatistics(currentStep);
        }

        if (currentStep >= 20) {
            // Finalizar modo paso a paso
            stepMode = false;
            btnStepByStep.setText("Ejecutar Paso a Paso");
            btnExecute.setDisable(false);
            btnExport.setDisable(false);
            displayStatistics();
            showAlert("Simulación Completada", "Se han ejecutado todos los pasos de la simulación.",
                    Alert.AlertType.INFORMATION);
        }
    }

    /**
     * Reinicia la simulación
     */
    private void resetSimulation() {
        controller.resetFIFOSimulation();
        resultsTable.clear();
        memoryDisplay.reset();
        statsArea.setText("Ejecute la simulación para ver las estadísticas...");

        currentStep = 0;
        stepMode = false;
        btnExecute.setDisable(false);
        btnStepByStep.setText("Ejecutar Paso a Paso");
        btnExport.setDisable(true);
    }

    /**
     * Exporta los resultados
     */
    private void exportResults() {
        resultsTable.exportToExcel("FIFO");
        showAlert("Exportación Exitosa", "Los resultados han sido exportados a Excel.", Alert.AlertType.INFORMATION);
    }

    /**
     * Muestra las estadísticas finales
     */
    private void displayStatistics() {
        if (controller.getFIFOStats() == null) {
            return;
        }

        StringBuilder stats = new StringBuilder();
        stats.append("═══════════════════════════════════════════════════\n");
        stats.append("           ESTADÍSTICAS FIFO\n");
        stats.append("═══════════════════════════════════════════════════\n\n");
        stats.append(String.format("Accesos totales:        %d\n", 20));
        stats.append(String.format("Fallos de página:       %d\n", controller.getFIFOStats().getTotalFaults()));
        stats.append(String.format("Tasa de fallos:         %s\n", controller.getFIFOStats().getFaultRateFormatted()));
        stats.append(String.format("Reemplazos realizados:  %d\n", controller.getFIFOStats().getTotalReplacements()));
        stats.append(String.format("Hits:                   %d\n", 20 - controller.getFIFOStats().getTotalFaults()));
        stats.append(String.format("Hit rate:               %.2f%%\n",
                ((20.0 - controller.getFIFOStats().getTotalFaults()) / 20.0) * 100));
        stats.append("\nPáginas más reemplazadas:\n");

        controller.getFIFOStats().getMostReplacedPagesSorted().forEach((page, count) -> {
            stats.append(String.format("  Página %d: %d veces\n", page, count));
        });

        statsArea.setText(stats.toString());
    }

    /**
     * Muestra estadísticas parciales durante ejecución paso a paso
     */
    private void displayPartialStatistics(int steps) {
        StringBuilder stats = new StringBuilder();
        stats.append("═══════════════════════════════════════════════════\n");
        stats.append("        ESTADÍSTICAS PARCIALES FIFO\n");
        stats.append("═══════════════════════════════════════════════════\n\n");
        stats.append(String.format("Pasos ejecutados:       %d / 20\n", steps));
        stats.append(String.format("Fallos hasta ahora:     %d\n",
                controller.getFifoAlgorithm() != null ? controller.getFifoAlgorithm().getPageFaults() : 0));
        stats.append(String.format("Reemplazos hasta ahora: %d\n",
                controller.getFifoAlgorithm() != null ? controller.getFifoAlgorithm().getReplacements() : 0));

        statsArea.setText(stats.toString());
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
}
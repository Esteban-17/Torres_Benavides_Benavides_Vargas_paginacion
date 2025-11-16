package co.edu.uptc.view;

import co.edu.uptc.model.MarcoMemoria;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;

/**
 * Componente visual personalizado para mostrar los marcos de memoria.
 * Muestra 4 marcos de página con animaciones.
 */
public class ComponenteMarcoMemoria extends HBox {
    
    private static final int NUM_FRAMES = 4;
    private StackPane[] framePanes;
    private Label[] frameLabels;
    private Label[] frameNumbers;
    private String algorithmName;
    
    /**
     * Constructor
     */
    public ComponenteMarcoMemoria(String algorithmName) {
        this.algorithmName = algorithmName;
        this.framePanes = new StackPane[NUM_FRAMES];
        this.frameLabels = new Label[NUM_FRAMES];
        this.frameNumbers = new Label[NUM_FRAMES];
        
        initializeComponents();
        setupLayout();
    }
    
    /**
     * Inicializa los componentes visuales
     */
    private void initializeComponents() {
        for (int i = 0; i < NUM_FRAMES; i++) {
            // Crear el pane para cada marco
            framePanes[i] = new StackPane();
            framePanes[i].setPrefSize(120, 120);
            framePanes[i].setStyle(
                "-fx-border-color: #333333; " +
                "-fx-border-width: 3; " +
                "-fx-border-radius: 10; " +
                "-fx-background-color: #f9f9f9; " +
                "-fx-background-radius: 10;"
            );
            
            // VBox para organizar contenido
            VBox content = new VBox(5);
            content.setAlignment(Pos.CENTER);
            
            // Número del marco
            frameNumbers[i] = new Label("Marco " + i);
            frameNumbers[i].setStyle("-fx-font-size: 10px; -fx-text-fill: #666666;");
            
            // Label para mostrar el número de página
            frameLabels[i] = new Label("_");
            frameLabels[i].setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: #333333;");
            
            content.getChildren().addAll(frameNumbers[i], frameLabels[i]);
            framePanes[i].getChildren().add(content);
        }
    }
    
    /**
     * Configura el layout
     */
    private void setupLayout() {
        this.setSpacing(15);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(10));
        this.getChildren().addAll(framePanes);
    }
    
    /**
     * Actualiza el estado de la memoria
     */
    public void updateState(MarcoMemoria[] memoryState) {
        if (memoryState == null || memoryState.length != NUM_FRAMES) {
            return;
        }
        
        for (int i = 0; i < NUM_FRAMES; i++) {
            if (memoryState[i].isOccupied()) {
                frameLabels[i].setText(String.valueOf(memoryState[i].getPage()));
                framePanes[i].setStyle(
                    "-fx-border-color: #4CAF50; " +
                    "-fx-border-width: 3; " +
                    "-fx-border-radius: 10; " +
                    "-fx-background-color: #E8F5E9; " +
                    "-fx-background-radius: 10;"
                );
            } else {
                frameLabels[i].setText("_");
                framePanes[i].setStyle(
                    "-fx-border-color: #333333; " +
                    "-fx-border-width: 3; " +
                    "-fx-border-radius: 10; " +
                    "-fx-background-color: #f9f9f9; " +
                    "-fx-background-radius: 10;"
                );
            }
        }
    }
    
    /**
     * Resalta un marco específico con animación
     */
    public void highlightChange(int frameIndex) {
        if (frameIndex < 0 || frameIndex >= NUM_FRAMES) {
            return;
        }
        
        // Crear animación de parpadeo
        Timeline timeline = new Timeline(
            new KeyFrame(Duration.ZERO, 
                e -> framePanes[frameIndex].setStyle(
                    "-fx-border-color: #FF5722; " +
                    "-fx-border-width: 4; " +
                    "-fx-border-radius: 10; " +
                    "-fx-background-color: #FFEBEE; " +
                    "-fx-background-radius: 10;"
                )
            ),
            new KeyFrame(Duration.millis(300), 
                e -> framePanes[frameIndex].setStyle(
                    "-fx-border-color: #4CAF50; " +
                    "-fx-border-width: 3; " +
                    "-fx-border-radius: 10; " +
                    "-fx-background-color: #E8F5E9; " +
                    "-fx-background-radius: 10;"
                )
            )
        );
        timeline.setCycleCount(2);
        timeline.play();
    }
    
    /**
     * Reinicia la visualización
     */
    public void reset() {
        for (int i = 0; i < NUM_FRAMES; i++) {
            frameLabels[i].setText("_");
            framePanes[i].setStyle(
                "-fx-border-color: #333333; " +
                "-fx-border-width: 3; " +
                "-fx-border-radius: 10; " +
                "-fx-background-color: #f9f9f9; " +
                "-fx-background-radius: 10;"
            );
        }
    }
}
package co.edu.uptc.view;

import co.edu.uptc.controller.ComparacionController;
import co.edu.uptc.controller.SimulacionController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * Clase principal de la interfaz gráfica de la aplicación JavaFX.
 * Contiene la ventana principal con pestañas para FIFO, LRU y Comparación.
 * 
 * NO CONTIENE EL MÉTODO MAIN - Solo extiende Application para JavaFX.
 */
public class MainView extends Application {
    
    private SimulacionController simulacionController;
    private ComparacionController comparacionController;
    
    private TabPane tabPane;
    private Tab fifoTab;
    private Tab lruTab;
    private Tab comparisonTab;
    
    private PanelSimulacionFIFO fifoPanel;
    private PanelSimulacionLRU lruPanel;
    private PanelComparacion comparisonPanel;
    
    /**
     * Método de inicio de JavaFX.
     * Se ejecuta automáticamente cuando Application.launch() es llamado desde Main.
     * 
     * @param primaryStage ventana principal de la aplicación
     */
    @Override
public void start(Stage primaryStage) {
    try {
        // Inicializar controladores
        simulacionController = new SimulacionController();
        comparacionController = new ComparacionController();
        
        // Configurar la ventana principal
        primaryStage.setTitle("Simulador de Paginación - FIFO vs LRU | UPTC");
        
        // Crear el TabPane principal
        tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        // Crear las pestañas
        createTabs();
        
        // Crear la escena
        Scene scene = new Scene(tabPane, 1400, 800);
        
        // ========== DIAGNÓSTICO DETALLADO DE CSS ==========
        System.out.println("\n========== DIAGNÓSTICO DE CARGA DE CSS ==========");
        
        // 1. Mostrar directorio de trabajo actual
        System.out.println("1. Directorio de trabajo actual:");
        System.out.println("   " + System.getProperty("user.dir"));
        
        // 2. Mostrar classpath
        System.out.println("\n2. Classpath:");
        System.out.println("   " + System.getProperty("java.class.path"));
        
        // 3. Intentar encontrar el CSS en diferentes ubicaciones
        System.out.println("\n3. Intentando cargar CSS desde diferentes rutas:");
        
        boolean cssLoaded = false;
        
        // Intento 1: Desde classpath (lo correcto después de mvn compile)
        System.out.println("\n   Intento 1: Desde classpath (/css/estilos.css)");
        try {
            java.net.URL cssUrl = getClass().getResource("/css/estilos.css");
            System.out.println("   URL encontrada: " + cssUrl);
            if (cssUrl != null) {
                String css = cssUrl.toExternalForm();
                scene.getStylesheets().add(css);
                System.out.println("   ✓ CSS cargado exitosamente desde: " + css);
                cssLoaded = true;
            } else {
                System.out.println("   ✗ getResource() devolvió null");
            }
        } catch (Exception e) {
            System.out.println("   ✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Intento 2: Buscar en src/resources/css/estilos.css
        if (!cssLoaded) {
            System.out.println("\n   Intento 2: Desde src/resources/css/estilos.css");
            try {
                java.io.File cssFile = new java.io.File("src/main/resources/css/estilos.css");
                System.out.println("   Ruta absoluta: " + cssFile.getAbsolutePath());
                System.out.println("   ¿Existe el archivo? " + cssFile.exists());
                System.out.println("   ¿Es archivo? " + cssFile.isFile());
                System.out.println("   ¿Se puede leer? " + cssFile.canRead());
                
                if (cssFile.exists()) {
                    String cssPath = cssFile.toURI().toString();
                    scene.getStylesheets().add(cssPath);
                    System.out.println("   ✓ CSS cargado desde: " + cssPath);
                    cssLoaded = true;
                } else {
                    System.out.println("   ✗ Archivo no encontrado");
                }
            } catch (Exception e) {
                System.out.println("   ✗ Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        // Intento 3: Buscar en target/classes/css/estilos.css
        if (!cssLoaded) {
            System.out.println("\n   Intento 3: Desde target/classes/css/estilos.css");
            try {
                java.io.File cssFile = new java.io.File("target/classes/css/estilos.css");
                System.out.println("   Ruta absoluta: " + cssFile.getAbsolutePath());
                System.out.println("   ¿Existe el archivo? " + cssFile.exists());
                
                if (cssFile.exists()) {
                    String cssPath = cssFile.toURI().toString();
                    scene.getStylesheets().add(cssPath);
                    System.out.println("   ✓ CSS cargado desde: " + cssPath);
                    cssLoaded = true;
                } else {
                    System.out.println("   ✗ Archivo no encontrado en target/classes");
                }
            } catch (Exception e) {
                System.out.println("   ✗ Error: " + e.getMessage());
            }
        }
        
        // Intento 4: Listar contenido de resources en classpath
        if (!cssLoaded) {
            System.out.println("\n   Intento 4: Explorando recursos en classpath");
            try {
                java.net.URL resourceRoot = getClass().getResource("/");
                System.out.println("   Root de recursos: " + resourceRoot);
                
                if (resourceRoot != null) {
                    java.io.File resourceDir = new java.io.File(resourceRoot.toURI());
                    System.out.println("   Contenido de la raíz de recursos:");
                    listFiles(resourceDir, "   ");
                }
            } catch (Exception e) {
                System.out.println("   ✗ Error explorando recursos: " + e.getMessage());
            }
        }
        
        // Resultado final
        System.out.println("\n========== RESULTADO ==========");
        if (!cssLoaded) {
            System.out.println("⚠ No se pudo cargar el CSS, usando estilos por defecto");
            System.out.println("\nSOLUCIÓN:");
            System.out.println("1. Ejecuta: mvn clean compile");
            System.out.println("2. Verifica que exista: target/classes/css/estilos.css");
            System.out.println("3. Si no existe, verifica la configuración de resources en pom.xml");
        } else {
            System.out.println("✓ CSS cargado correctamente");
        }
        System.out.println("===============================================\n");
        
        // Configurar y mostrar la ventana
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(1200);
        primaryStage.setMinHeight(700);
        primaryStage.centerOnScreen();
        primaryStage.show();
        
        System.out.println("✓ Interfaz gráfica inicializada correctamente");
        System.out.println("✓ Aplicación lista para usar");
        System.out.println();
        
    } catch (Exception e) {
        System.err.println("✗ Error al inicializar la interfaz gráfica:");
        e.printStackTrace();
        showErrorDialog("Error Fatal", "No se pudo inicializar la aplicación: " + e.getMessage());
    }
}

/**
 * Método auxiliar para listar archivos recursivamente
 */
private void listFiles(java.io.File dir, String indent) {
    if (dir.exists() && dir.isDirectory()) {
        java.io.File[] files = dir.listFiles();
        if (files != null) {
            for (java.io.File file : files) {
                if (file.isDirectory()) {
                    System.out.println(indent + "[DIR]  " + file.getName());
                    listFiles(file, indent + "  ");
                } else {
                    System.out.println(indent + "[FILE] " + file.getName());
                }
            }
        }
    }
}
    
    /**
     * Crea las pestañas de la interfaz
     */
    private void createTabs() {
        // Tab FIFO
        fifoPanel = new PanelSimulacionFIFO(simulacionController);
        fifoTab = new Tab("Simulación FIFO", fifoPanel);
        fifoTab.setClosable(false);
        
        // Tab LRU
        lruPanel = new PanelSimulacionLRU(simulacionController);
        lruTab = new Tab("Simulación LRU", lruPanel);
        lruTab.setClosable(false);
        
        // Tab Comparación
        comparisonPanel = new PanelComparacion(simulacionController, comparacionController);
        comparisonTab = new Tab("Comparación", comparisonPanel);
        comparisonTab.setClosable(false);
        
        // Agregar tabs al TabPane
        tabPane.getTabs().addAll(fifoTab, lruTab, comparisonTab);
        
        // Listener para actualizar la comparación cuando se cambia a esa pestaña
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            if (newTab == comparisonTab) {
                comparisonPanel.updateComparison();
            }
        });
    }
    
    /**
     * Método que se ejecuta al cerrar la aplicación
     */
    @Override
    public void stop() {
        System.out.println();
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("  Aplicación cerrada correctamente");
        System.out.println("  Gracias por usar el Simulador de Paginación");
        System.out.println("════════════════════════════════════════════════════════");
    }
    
    /**
     * Muestra un diálogo de error
     */
    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    // NO HAY MÉTODO MAIN AQUÍ - Se ejecuta desde Main.java
}
import javafx.application.Application;

/**
 * Clase principal para ejecutar la aplicación de Simulación de Paginación.
 * 
 * Esta clase sirve como punto de entrada del programa y delega la ejecución
 * a la clase MainView que contiene la interfaz gráfica JavaFX.
 * 
 * Universidad Pedagógica y Tecnológica de Colombia
 * Sistemas Operativos - Taller #2
 * Punto 4.2: Simulación de Paginación y Reemplazo (FIFO y LRU)
 */
public class Main {
    
    /**
     * Método principal que inicia la aplicación.
     * Único punto de entrada del programa.
     * 
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Configuraciones opcionales del sistema
        System.setProperty("prism.lcdtext", "false"); // Mejora rendering de texto
        System.setProperty("prism.text", "t2k");      // Mejora calidad de fuentes
        
        // Mensaje de inicio
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("  SIMULADOR DE PAGINACIÓN - ALGORITMOS FIFO Y LRU");
        System.out.println("  Universidad Pedagógica y Tecnológica de Colombia");
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println();
        
        // Lanzar la aplicación JavaFX
        Application.launch(co.edu.uptc.view.MainView.class, args);
    }
}
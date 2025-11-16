package co.edu.uptc.utilities;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Node;
import javafx.scene.image.WritableImage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utilidad para capturar pantallas de componentes JavaFX.
 */
public class CapturaPantalla {
    
    /**
     * Captura un nodo JavaFX y lo guarda como imagen PNG
     * @param node nodo a capturar
     * @param baseName nombre base del archivo
     * @return ruta del archivo generado
     */
    public static String capturar(Node node, String baseName) {
        try {
            // Crear directorio si no existe
            new File("resultados/screenshots").mkdirs();
            
            // Generar nombre de archivo con timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = "resultados/screenshots/" + baseName + "_" + timestamp + ".png";
            
            // Capturar el nodo
            WritableImage image = node.snapshot(null, null);
            BufferedImage bufferedImage = SwingFXUtils.fromFXImage(image, null);
            
            // Guardar imagen
            ImageIO.write(bufferedImage, "png", new File(filename));
            System.out.println("Screenshot guardado: " + filename);
            return filename;
            
        } catch (IOException e) {
            System.err.println("Error al capturar pantalla: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Captura un nodo en un momento específico de la simulación
     * @param node nodo a capturar
     * @param algorithmName nombre del algoritmo (FIFO/LRU)
     * @param accessNumber número de acceso
     * @return ruta del archivo generado
     */
    public static String capturarAcceso(Node node, String algorithmName, int accessNumber) {
        String baseName = algorithmName + "_acceso_" + accessNumber;
        return capturar(node, baseName);
    }
}
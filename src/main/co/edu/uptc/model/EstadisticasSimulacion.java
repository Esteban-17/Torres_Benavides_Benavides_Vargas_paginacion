package co.edu.uptc.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Almacena y calcula las estadísticas de una simulación de algoritmo de reemplazo.
 */
public class EstadisticasSimulacion {
    
    private String algorithmName;                      // Nombre del algoritmo (FIFO/LRU)
    private int totalAccesses;                        // Total de accesos realizados
    private int totalFaults;                          // Total de fallos de página
    private double faultRate;                         // Tasa de fallos (%)
    private int totalReplacements;                    // Total de reemplazos realizados
    private Map<Integer, Integer> mostReplacedPages;  // Páginas más reemplazadas y sus contadores
    
    /**
     * Constructor vacío
     */
    public EstadisticasSimulacion() {
        this.mostReplacedPages = new HashMap<>();
    }
    
    /**
     * Constructor con parámetros básicos
     */
    public EstadisticasSimulacion(String algorithmName, int totalAccesses, int totalFaults, int totalReplacements) {
        this.algorithmName = algorithmName;
        this.totalAccesses = totalAccesses;
        this.totalFaults = totalFaults;
        this.totalReplacements = totalReplacements;
        this.faultRate = calculateFaultRate();
        this.mostReplacedPages = new HashMap<>();
    }
    
    /**
     * Calcula la tasa de fallos de página
     * @return tasa de fallos en porcentaje
     */
    private double calculateFaultRate() {
        if (totalAccesses == 0) {
            return 0.0;
        }
        return ((double) totalFaults / totalAccesses) * 100.0;
    }
    
    /**
     * Actualiza la tasa de fallos
     */
    public void updateFaultRate() {
        this.faultRate = calculateFaultRate();
    }
    
    /**
     * Registra un reemplazo de página
     * @param page página que fue reemplazada
     */
    public void registerReplacement(int page) {
        mostReplacedPages.put(page, mostReplacedPages.getOrDefault(page, 0) + 1);
    }
    
    /**
     * Obtiene las páginas más reemplazadas ordenadas
     * @return mapa ordenado de páginas y sus contadores
     */
    public Map<Integer, Integer> getMostReplacedPagesSorted() {
        return mostReplacedPages.entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .collect(java.util.stream.Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1,
                java.util.LinkedHashMap::new
            ));
    }
    
    // Getters y Setters
    public String getAlgorithmName() {
        return algorithmName;
    }
    
    public void setAlgorithmName(String algorithmName) {
        this.algorithmName = algorithmName;
    }
    
    public int getTotalAccesses() {
        return totalAccesses;
    }
    
    public void setTotalAccesses(int totalAccesses) {
        this.totalAccesses = totalAccesses;
        updateFaultRate();
    }
    
    public int getTotalFaults() {
        return totalFaults;
    }
    
    public void setTotalFaults(int totalFaults) {
        this.totalFaults = totalFaults;
        updateFaultRate();
    }
    
    public double getFaultRate() {
        return faultRate;
    }
    
    public String getFaultRateFormatted() {
        return String.format("%.2f%%", faultRate);
    }
    
    public int getTotalReplacements() {
        return totalReplacements;
    }
    
    public void setTotalReplacements(int totalReplacements) {
        this.totalReplacements = totalReplacements;
    }
    
    public Map<Integer, Integer> getMostReplacedPages() {
        return mostReplacedPages;
    }
    
    public void setMostReplacedPages(Map<Integer, Integer> mostReplacedPages) {
        this.mostReplacedPages = mostReplacedPages;
    }
    
    /**
     * Retorna un resumen de las estadísticas
     */
    @Override
    public String toString() {
        return "Algoritmo: " + algorithmName + "\n" +
               "Accesos totales: " + totalAccesses + "\n" +
               "Fallos de página: " + totalFaults + "\n" +
               "Tasa de fallos: " + getFaultRateFormatted() + "\n" +
               "Reemplazos: " + totalReplacements;
    }
}
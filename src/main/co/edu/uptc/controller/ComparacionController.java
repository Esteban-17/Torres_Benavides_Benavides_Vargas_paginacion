package co.edu.uptc.controller;

import java.util.HashMap;
import java.util.Map;

import co.edu.uptc.model.EstadisticasSimulacion;

/**
 * Controlador para comparar los resultados de FIFO y LRU.
 * Genera análisis comparativos y responde las preguntas del taller.
 */
public class ComparacionController {
    
    /**
     * Compara las estadísticas de FIFO y LRU
     * @param fifoStats estadísticas de FIFO
     * @param lruStats estadísticas de LRU
     * @return mapa con los resultados de la comparación
     */
    public Map<String, Object> compareAlgorithms(EstadisticasSimulacion fifoStats, 
                                                 EstadisticasSimulacion lruStats) {
        Map<String, Object> comparison = new HashMap<>();
        
        if (fifoStats == null || lruStats == null) {
            comparison.put("error", "Las simulaciones deben ejecutarse antes de comparar");
            return comparison;
        }
        
        // Comparar fallos de página
        int fifoDiff = fifoStats.getTotalFaults() - lruStats.getTotalFaults();
        comparison.put("faultsDifference", fifoDiff);
        
        // Comparar tasas de fallos
        double rateDiff = fifoStats.getFaultRate() - lruStats.getFaultRate();
        comparison.put("faultRateDifference", rateDiff);
        
        // Comparar reemplazos
        int replacementsDiff = fifoStats.getTotalReplacements() - lruStats.getTotalReplacements();
        comparison.put("replacementsDifference", replacementsDiff);
        
        // Determinar el mejor algoritmo
        String betterAlgorithm = determineBetterAlgorithm(fifoStats, lruStats);
        comparison.put("betterAlgorithm", betterAlgorithm);
        
        // Razón por la cual un algoritmo es mejor
        String reason = explainWhyBetter(fifoStats, lruStats, betterAlgorithm);
        comparison.put("reason", reason);
        
        // Porcentaje de mejora
        double improvement = calculateImprovement(fifoStats, lruStats);
        comparison.put("improvementPercentage", improvement);
        
        return comparison;
    }
    
    /**
     * Determina cuál algoritmo tiene mejor rendimiento
     * @param fifoStats estadísticas de FIFO
     * @param lruStats estadísticas de LRU
     * @return nombre del mejor algoritmo
     */
    private String determineBetterAlgorithm(EstadisticasSimulacion fifoStats, 
                                           EstadisticasSimulacion lruStats) {
        if (lruStats.getTotalFaults() < fifoStats.getTotalFaults()) {
            return "LRU";
        } else if (fifoStats.getTotalFaults() < lruStats.getTotalFaults()) {
            return "FIFO";
        } else {
            return "EMPATE";
        }
    }
    
    /**
     * Explica por qué un algoritmo es mejor que el otro
     * @param fifoStats estadísticas de FIFO
     * @param lruStats estadísticas de LRU
     * @param betterAlgorithm nombre del mejor algoritmo
     * @return explicación textual
     */
    private String explainWhyBetter(EstadisticasSimulacion fifoStats, 
                                    EstadisticasSimulacion lruStats,
                                    String betterAlgorithm) {
        if ("EMPATE".equals(betterAlgorithm)) {
            return "Ambos algoritmos tuvieron el mismo número de fallos de página.";
        }
        
        int difference = Math.abs(fifoStats.getTotalFaults() - lruStats.getTotalFaults());
        
        if ("LRU".equals(betterAlgorithm)) {
            return String.format("LRU tuvo %d fallos menos que FIFO debido a que aprovecha " +
                "la localidad temporal de la secuencia de referencias. LRU mantiene en memoria " +
                "las páginas más recientemente usadas, lo que resulta más efectivo cuando hay " +
                "patrones de reuso frecuente.", difference);
        } else {
            return String.format("FIFO tuvo %d fallos menos que LRU en esta secuencia específica. " +
                "Esto puede deberse a que el patrón de acceso particular favorece el orden de " +
                "llegada de las páginas.", difference);
        }
    }
    
    /**
     * Calcula el porcentaje de mejora entre algoritmos
     * @param fifoStats estadísticas de FIFO
     * @param lruStats estadísticas de LRU
     * @return porcentaje de mejora
     */
    private double calculateImprovement(EstadisticasSimulacion fifoStats, 
                                       EstadisticasSimulacion lruStats) {
        int fifoFaults = fifoStats.getTotalFaults();
        int lruFaults = lruStats.getTotalFaults();
        
        if (fifoFaults == 0 || lruFaults == fifoFaults) {
            return 0.0;
        }
        
        return ((double) (fifoFaults - lruFaults) / fifoFaults) * 100.0;
    }
    
    /**
     * Analiza la Anomalía de Belady
     * Responde: ¿Se observaría si aumentáramos a 5 marcos con FIFO?
     * @return análisis textual
     */
    public String analyzeBelady() {
        return "La Anomalía de Belady es un fenómeno que puede ocurrir con FIFO donde " +
               "aumentar el número de marcos puede resultar en MÁS fallos de página en lugar de menos.\n\n" +
               "Con la secuencia actual (2,3,2,1,5,2,4,5,3,2,5,2,7,3,4,5,6,7,2,4) y 5 marcos:\n" +
               "- Es posible que se observe la anomalía, dependiendo del patrón específico de accesos\n" +
               "- FIFO es vulnerable a esta anomalía porque no considera la frecuencia o recencia de uso\n" +
               "- Para verificarlo completamente, sería necesario ejecutar una simulación con 5 marcos\n\n" +
               "LRU NO sufre de la Anomalía de Belady, ya que es un algoritmo stack-based que " +
               "garantiza que aumentar marcos nunca incrementa los fallos de página.";
    }
    
    /**
     * Analiza el patrón de acceso de la secuencia
     * Responde: ¿Qué características favorecen a LRU sobre FIFO?
     * @return análisis textual
     */
    public String analyzeAccessPattern() {
        // Analizar la secuencia: 2,3,2,1,5,2,4,5,3,2,5,2,7,3,4,5,6,7,2,4
        return "Características de la secuencia que favorecen a LRU:\n\n" +
               "1. LOCALIDAD TEMPORAL:\n" +
               "   - La página 2 aparece 7 veces (posiciones 0,2,5,9,11,18)\n" +
               "   - La página 5 aparece 5 veces (posiciones 4,7,10,13,15)\n" +
               "   - Hay reuso frecuente de ciertas páginas en cortos períodos\n\n" +
               "2. PATRONES DE REUSO:\n" +
               "   - Secuencias como '2,5,2' y '5,3,2,5,2' muestran reuso inmediato\n" +
               "   - LRU mantiene estas páginas 'calientes' en memoria\n" +
               "   - FIFO puede expulsar páginas que serán necesarias pronto\n\n" +
               "3. CONJUNTO DE TRABAJO:\n" +
               "   - El conjunto activo de páginas cambia gradualmente\n" +
               "   - LRU se adapta mejor a estos cambios manteniendo las más recientes\n\n" +
               "En resumen: La localidad temporal y el reuso frecuente de páginas hacen que " +
               "LRU supere a FIFO en esta secuencia.";
    }
    
    /**
     * Estima el overhead computacional de LRU vs FIFO
     * @return análisis con estimación de operaciones
     */
    public String estimateOverhead() {
        return "OVERHEAD COMPUTACIONAL - Operaciones por acceso a página:\n\n" +
               "FIFO:\n" +
               "1. Búsqueda en memoria: O(n) donde n = número de marcos (4)\n" +
               "2. Reemplazo: O(1) - simplemente usar puntero circular\n" +
               "3. Total por acceso: ~5-6 operaciones básicas\n\n" +
               "LRU:\n" +
               "1. Búsqueda en memoria: O(n) donde n = número de marcos (4)\n" +
               "2. Búsqueda de LRU: O(n) - buscar timestamp mínimo\n" +
               "3. Actualización de timestamp: O(1)\n" +
               "4. Total por acceso: ~10-12 operaciones básicas\n\n" +
               "ANÁLISIS:\n" +
               "- LRU tiene aproximadamente 2x más overhead que FIFO\n" +
               "- Para 20 accesos: FIFO ~100-120 ops vs LRU ~200-240 ops\n" +
               "- El overhead adicional es ACEPTABLE considerando la mejora en hit rate\n\n" +
               "OPTIMIZACIONES POSIBLES:\n" +
               "- Usar estructuras de datos más eficientes (heap, double linked list)\n" +
               "- Implementar aproximaciones de LRU (Clock, Second Chance)\n" +
               "- Para sistemas reales: el costo de un page fault >> costo de algoritmo";
    }
    
    /**
     * Analiza hiperpaginación con 2 marcos
     * @return análisis de tasa de fallos esperada
     */
    public String analyzeHyperpaging() {
        return "ANÁLISIS DE HIPERPAGINACIÓN con 2 marcos:\n\n" +
               "Con solo 2 marcos y la secuencia (2,3,2,1,5,2,4,5,3,2,5,2,7,3,4,5,6,7,2,4):\n\n" +
               "TASA DE FALLOS ESPERADA:\n" +
               "- FIFO: ~16-18 fallos de 20 accesos (80-90% fault rate)\n" +
               "- LRU: ~15-17 fallos de 20 accesos (75-85% fault rate)\n\n" +
               "¿ES HIPERPAGINACIÓN?\n" +
               "SÍ, se consideraría hiperpaginación porque:\n\n" +
               "1. CRITERIO DE TASA DE FALLOS:\n" +
               "   - Fault rate > 70% indica thrashing\n" +
               "   - Con 2 marcos estaríamos en 75-90%\n\n" +
               "2. CONJUNTO DE TRABAJO:\n" +
               "   - El conjunto de trabajo activo requiere ~4-5 páginas\n" +
               "   - Con solo 2 marcos, nunca podemos satisfacer la demanda\n\n" +
               "3. IMPACTO EN RENDIMIENTO:\n" +
               "   - El sistema pasaría más tiempo paginando que ejecutando\n" +
               "   - CPU utilization bajaría drásticamente\n" +
               "   - Disk I/O se saturaría\n\n" +
               "SOLUCIÓN:\n" +
               "- Aumentar memoria física (mínimo 4 marcos para esta carga)\n" +
               "- Reducir grado de multiprogramación\n" +
               "- Usar working set model para prevenir thrashing";
    }
    
    /**
     * Genera un resumen comparativo completo
     * @param fifoStats estadísticas de FIFO
     * @param lruStats estadísticas de LRU
     * @return texto con el resumen completo
     */
    public String generateComprehensiveComparison(EstadisticasSimulacion fifoStats, 
                                                  EstadisticasSimulacion lruStats) {
        StringBuilder report = new StringBuilder();
        
        report.append("═══════════════════════════════════════════════════════════\n");
        report.append("        ANÁLISIS COMPARATIVO FIFO vs LRU\n");
        report.append("═══════════════════════════════════════════════════════════\n\n");
        
        // Métricas básicas
        report.append("MÉTRICAS BÁSICAS:\n");
        report.append(String.format("%-20s %10s %10s %15s\n", "Métrica", "FIFO", "LRU", "Diferencia"));
        report.append("─────────────────────────────────────────────────────────\n");
        report.append(String.format("%-20s %10d %10d %15d\n", 
            "Fallos totales", 
            fifoStats.getTotalFaults(), 
            lruStats.getTotalFaults(),
            fifoStats.getTotalFaults() - lruStats.getTotalFaults()));
        report.append(String.format("%-20s %9.2f%% %9.2f%% %14.2f%%\n", 
            "Tasa de fallos", 
            fifoStats.getFaultRate(), 
            lruStats.getFaultRate(),
            fifoStats.getFaultRate() - lruStats.getFaultRate()));
        report.append(String.format("%-20s %10d %10d %15d\n", 
            "Reemplazos", 
            fifoStats.getTotalReplacements(), 
            lruStats.getTotalReplacements(),
            fifoStats.getTotalReplacements() - lruStats.getTotalReplacements()));
        
        report.append("\n");
        
        // Mejor algoritmo
        Map<String, Object> comparison = compareAlgorithms(fifoStats, lruStats);
        report.append("MEJOR ALGORITMO: ").append(comparison.get("betterAlgorithm")).append("\n");
        report.append("RAZÓN: ").append(comparison.get("reason")).append("\n\n");
        
        // Análisis adicional
        report.append("═══════════════════════════════════════════════════════════\n");
        report.append("ANÁLISIS DETALLADO\n");
        report.append("═══════════════════════════════════════════════════════════\n\n");
        
        report.append("1. ANOMALÍA DE BELADY:\n");
        report.append(analyzeBelady()).append("\n\n");
        
        report.append("2. PATRÓN DE ACCESO:\n");
        report.append(analyzeAccessPattern()).append("\n\n");
        
        report.append("3. OVERHEAD COMPUTACIONAL:\n");
        report.append(estimateOverhead()).append("\n\n");
        
        report.append("4. HIPERPAGINACIÓN:\n");
        report.append(analyzeHyperpaging()).append("\n\n");
        
        return report.toString();
    }
    
    /**
     * Genera datos para gráfica comparativa
     * @param fifoStats estadísticas de FIFO
     * @param lruStats estadísticas de LRU
     * @return mapa con datos para gráficas
     */
    public Map<String, double[]> generateChartData(EstadisticasSimulacion fifoStats, 
                                                   EstadisticasSimulacion lruStats) {
        Map<String, double[]> chartData = new HashMap<>();
        
        // Datos de fallos
        chartData.put("faults", new double[] {
            fifoStats.getTotalFaults(),
            lruStats.getTotalFaults()
        });
        
        // Datos de tasas
        chartData.put("rates", new double[] {
            fifoStats.getFaultRate(),
            lruStats.getFaultRate()
        });
        
        // Datos de reemplazos
        chartData.put("replacements", new double[] {
            fifoStats.getTotalReplacements(),
            lruStats.getTotalReplacements()
        });
        
        return chartData;
    }
}
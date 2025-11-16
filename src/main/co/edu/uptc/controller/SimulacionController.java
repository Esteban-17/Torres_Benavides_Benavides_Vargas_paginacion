package co.edu.uptc.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import co.edu.uptc.model.*;

/**
 * Controlador principal para las simulaciones de algoritmos de reemplazo.
 * Maneja la ejecución de FIFO y LRU con la secuencia obligatoria.
 */
public class SimulacionController {

    // Secuencia obligatoria de referencias de páginas (20 accesos)
    private static final int[] MANDATORY_SEQUENCE = { 2, 3, 2, 1, 5, 2, 4, 5, 3, 2, 5, 2, 7, 3, 4, 5, 6, 7, 2, 4 };

    private FIFO fifoAlgorithm; // Algoritmo FIFO
    private LRU lruAlgorithm; // Algoritmo LRU
    private List<ResultadoAcceso> fifoHistory; // Historial de accesos FIFO
    private List<ResultadoAcceso> lruHistory; // Historial de accesos LRU
    private EstadisticasSimulacion fifoStats; // Estadísticas FIFO
    private EstadisticasSimulacion lruStats; // Estadísticas LRU

    /**
     * Constructor del controlador
     */
    public SimulacionController() {
        this.fifoAlgorithm = new FIFO();
        this.lruAlgorithm = new LRU();
        this.fifoHistory = new ArrayList<>();
        this.lruHistory = new ArrayList<>();
    }

    /**
     * Ejecuta la simulación completa con el algoritmo FIFO
     * 
     * @return lista de resultados de cada acceso
     */
    public List<ResultadoAcceso> executeFIFOSimulation() {
        // Reiniciar el algoritmo y el historial
        fifoAlgorithm.reset();
        fifoHistory.clear();

        // Ejecutar la secuencia obligatoria
        for (int page : MANDATORY_SEQUENCE) {
            ResultadoAcceso result = fifoAlgorithm.accessPage(page);
            fifoHistory.add(result);
        }

        // Calcular estadísticas
        fifoStats = calculateStatistics("FIFO", fifoAlgorithm, fifoHistory);

        return new ArrayList<>(fifoHistory);
    }

    /**
     * Ejecuta la simulación completa con el algoritmo LRU
     * 
     * @return lista de resultados de cada acceso
     */
    public List<ResultadoAcceso> executeLRUSimulation() {
        // Reiniciar el algoritmo y el historial
        lruAlgorithm.reset();
        lruHistory.clear();

        // Ejecutar la secuencia obligatoria
        for (int page : MANDATORY_SEQUENCE) {
            ResultadoAcceso result = lruAlgorithm.accessPage(page);
            lruHistory.add(result);
        }

        // Calcular estadísticas
        lruStats = calculateStatistics("LRU", lruAlgorithm, lruHistory);

        return new ArrayList<>(lruHistory);
    }

    /**
     * Ejecuta ambas simulaciones (FIFO y LRU)
     */
    public void executeBothSimulations() {
        executeFIFOSimulation();
        executeLRUSimulation();
    }

    /**
     * Ejecuta un solo paso de la simulación FIFO
     * 
     * @param stepNumber número de paso (0-19)
     * @return resultado del acceso
     */
    public ResultadoAcceso executeFIFOStep(int stepNumber) {
        if (stepNumber < 0 || stepNumber >= MANDATORY_SEQUENCE.length) {
            return null;
        }

        // Si es el primer paso, reiniciar
        if (stepNumber == 0) {
            fifoAlgorithm.reset();
            fifoHistory.clear();
        }

        int page = MANDATORY_SEQUENCE[stepNumber];
        ResultadoAcceso result = fifoAlgorithm.accessPage(page);
        fifoHistory.add(result);

        return result;
    }

    /**
     * Ejecuta un solo paso de la simulación LRU
     * 
     * @param stepNumber número de paso (0-19)
     * @return resultado del acceso
     */
    public ResultadoAcceso executeLRUStep(int stepNumber) {
        if (stepNumber < 0 || stepNumber >= MANDATORY_SEQUENCE.length) {
            return null;
        }

        // Si es el primer paso, reiniciar
        if (stepNumber == 0) {
            lruAlgorithm.reset();
            lruHistory.clear();
        }

        int page = MANDATORY_SEQUENCE[stepNumber];
        ResultadoAcceso result = lruAlgorithm.accessPage(page);
        lruHistory.add(result);

        return result;
    }

    /**
     * Calcula las estadísticas de una simulación
     * 
     * @param algorithmName nombre del algoritmo
     * @param algorithm     instancia del algoritmo
     * @param history       historial de accesos
     * @return objeto con las estadísticas calculadas
     */
    private EstadisticasSimulacion calculateStatistics(String algorithmName,
            AlgoritmoReemplazo algorithm,
            List<ResultadoAcceso> history) {
        int totalAccesses = MANDATORY_SEQUENCE.length;
        int totalFaults = algorithm.getPageFaults();
        int totalReplacements = algorithm.getReplacements();

        EstadisticasSimulacion stats = new EstadisticasSimulacion(
                algorithmName,
                totalAccesses,
                totalFaults,
                totalReplacements);

        // Registrar páginas reemplazadas
        for (ResultadoAcceso result : history) {
            if (result.getVictimPage() != null) {
                stats.registerReplacement(result.getVictimPage());
            }
        }

        return stats;
    }

    /**
     * Obtiene el historial completo de FIFO
     * 
     * @return lista de resultados
     */
    public List<ResultadoAcceso> getFIFOHistory() {
        return new ArrayList<>(fifoHistory);
    }

    /**
     * Obtiene el historial completo de LRU
     * 
     * @return lista de resultados
     */
    public List<ResultadoAcceso> getLRUHistory() {
        return new ArrayList<>(lruHistory);
    }

    /**
     * Obtiene las estadísticas de FIFO
     * 
     * @return objeto con estadísticas
     */
    public EstadisticasSimulacion getFIFOStats() {
        return fifoStats;
    }

    /**
     * Obtiene las estadísticas de LRU
     * 
     * @return objeto con estadísticas
     */
    public EstadisticasSimulacion getLRUStats() {
        return lruStats;
    }

    /**
     * Obtiene la secuencia obligatoria
     * 
     * @return arreglo con la secuencia
     */
    public int[] getMandatorySequence() {
        return MANDATORY_SEQUENCE.clone();
    }

    /**
     * Obtiene el estado actual de la memoria FIFO
     * 
     * @return arreglo de marcos de memoria
     */
    public MarcoMemoria[] getFIFOCurrentState() {
        return fifoAlgorithm.getMemoryState();
    }

    /**
     * Obtiene el estado actual de la memoria LRU
     * 
     * @return arreglo de marcos de memoria
     */
    public MarcoMemoria[] getLRUCurrentState() {
        return lruAlgorithm.getMemoryState();
    }

    /**
     * Reinicia ambas simulaciones
     */
    public void resetBothSimulations() {
        fifoAlgorithm.reset();
        lruAlgorithm.reset();
        fifoHistory.clear();
        lruHistory.clear();
        fifoStats = null;
        lruStats = null;
    }

    /**
     * Reinicia solo la simulación FIFO
     */
    public void resetFIFOSimulation() {
        fifoAlgorithm.reset();
        fifoHistory.clear();
        fifoStats = null;
    }

    /**
     * Reinicia solo la simulación LRU
     */
    public void resetLRUSimulation() {
        lruAlgorithm.reset();
        lruHistory.clear();
        lruStats = null;
    }

    /**
     * Verifica si las simulaciones han sido ejecutadas
     * 
     * @return true si ambas fueron ejecutadas
     */
    public boolean areSimulationsComplete() {
        return fifoStats != null && lruStats != null;
    }

    /**
     * Obtiene un resultado específico del historial FIFO
     * 
     * @param index índice del resultado (0-19)
     * @return resultado del acceso
     */
    public ResultadoAcceso getFIFOResultAt(int index) {
        if (index >= 0 && index < fifoHistory.size()) {
            return fifoHistory.get(index);
        }
        return null;
    }

    /**
     * Obtiene un resultado específico del historial LRU
     * 
     * @param index índice del resultado (0-19)
     * @return resultado del acceso
     */
    public ResultadoAcceso getLRUResultAt(int index) {
        if (index >= 0 && index < lruHistory.size()) {
            return lruHistory.get(index);
        }
        return null;
    }

    /**
     * Obtiene la instancia del algoritmo FIFO
     * 
     * @return algoritmo FIFO
     */
    public FIFO getFifoAlgorithm() {
        return fifoAlgorithm;
    }

    /**
     * Obtiene la instancia del algoritmo LRU
     * 
     * @return algoritmo LRU
     */
    public LRU getLruAlgorithm() {
        return lruAlgorithm;
    }
}
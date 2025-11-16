package co.edu.uptc.model;

/**
 * Interface para los algoritmos de reemplazo de páginas.
 * Define los métodos que deben implementar FIFO y LRU.
 */
public interface AlgoritmoReemplazo {
    
    /**
     * Accede a una página, realizando reemplazo si es necesario
     * @param page número de página a acceder
     * @return resultado del acceso con toda la información
     */
    ResultadoAcceso accessPage(int page);
    
    /**
     * Obtiene el estado actual de la memoria física
     * @return arreglo de marcos de memoria
     */
    MarcoMemoria[] getMemoryState();
    
    /**
     * Reinicia el algoritmo al estado inicial
     */
    void reset();
    
    /**
     * Obtiene el número total de fallos de página
     * @return número de fallos
     */
    int getPageFaults();
    
    /**
     * Obtiene el número total de reemplazos realizados
     * @return número de reemplazos
     */
    int getReplacements();
    
    /**
     * Obtiene el nombre del algoritmo
     * @return nombre del algoritmo
     */
    String getAlgorithmName();
    
    /**
     * Verifica si una página está en memoria
     * @param page número de página
     * @return true si la página está en memoria
     */
    boolean isPageInMemory(int page);
}
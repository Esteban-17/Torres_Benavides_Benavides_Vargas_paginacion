package co.edu.uptc.model;

/**
 * Implementación del algoritmo LRU (Least Recently Used)
 * para reemplazo de páginas.
 */
public class LRU implements AlgoritmoReemplazo {
    
    private static final int NUM_FRAMES = 4;  // Número de marcos de página
    
    private MarcoMemoria[] physicalMemory;    // Memoria física
    private int pageFaults;                   // Contador de fallos de página
    private int replacements;                 // Contador de reemplazos
    private long currentTimestamp;            // Timestamp actual del sistema
    
    /**
     * Constructor del algoritmo LRU
     */
    public LRU() {
        this.physicalMemory = new MarcoMemoria[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++) {
            physicalMemory[i] = new MarcoMemoria();
        }
        this.pageFaults = 0;
        this.replacements = 0;
        this.currentTimestamp = 0;
    }
    
    @Override
    public ResultadoAcceso accessPage(int page) {
        currentTimestamp++;
        
        // Verificar si la página ya está en memoria
        int frameIndex = findPageInMemory(page);
        
        if (frameIndex != -1) {
            // Hit - actualizar timestamp de último acceso
            physicalMemory[frameIndex].updateAccess(currentTimestamp);
            Integer lruPage = findLRUPage();
            return createResult(page, false, null, null, lruPage);
        }
        
        // Miss - fallo de página
        pageFaults++;
        
        // Buscar marco vacío
        int emptyFrame = findEmptyFrame();
        
        if (emptyFrame != -1) {
            // Hay marco vacío disponible
            physicalMemory[emptyFrame].loadPage(page, currentTimestamp);
            Integer lruPage = findLRUPage();
            return createResult(page, true, null, emptyFrame, lruPage);
        }
        
        // No hay marco vacío - realizar reemplazo LRU
        int victimFrame = findLRUFrame();
        int victimPage = physicalMemory[victimFrame].getPage();
        
        physicalMemory[victimFrame].loadPage(page, currentTimestamp);
        
        replacements++;
        
        Integer lruPage = findLRUPage();
        return createResult(page, true, victimPage, victimFrame, lruPage);
    }
    
    /**
     * Busca una página en la memoria física
     * @param page número de página a buscar
     * @return índice del marco si se encuentra, -1 si no
     */
    private int findPageInMemory(int page) {
        for (int i = 0; i < NUM_FRAMES; i++) {
            if (physicalMemory[i].isOccupied() && physicalMemory[i].getPage() == page) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Busca un marco vacío en la memoria
     * @return índice del marco vacío, -1 si no hay
     */
    private int findEmptyFrame() {
        for (int i = 0; i < NUM_FRAMES; i++) {
            if (!physicalMemory[i].isOccupied()) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Encuentra el marco con la página menos recientemente usada
     * @return índice del marco LRU
     */
    private int findLRUFrame() {
        int lruFrame = 0;
        long minTimestamp = Long.MAX_VALUE;
        
        for (int i = 0; i < NUM_FRAMES; i++) {
            if (physicalMemory[i].isOccupied()) {
                if (physicalMemory[i].getLastAccessTimestamp() < minTimestamp) {
                    minTimestamp = physicalMemory[i].getLastAccessTimestamp();
                    lruFrame = i;
                }
            }
        }
        
        return lruFrame;
    }
    
    /**
     * Encuentra la página menos recientemente usada (para mostrar en la tabla)
     * @return número de la página LRU, null si no hay páginas
     */
    private Integer findLRUPage() {
        int lruFrame = -1;
        long minTimestamp = Long.MAX_VALUE;
        
        for (int i = 0; i < NUM_FRAMES; i++) {
            if (physicalMemory[i].isOccupied()) {
                if (physicalMemory[i].getLastAccessTimestamp() < minTimestamp) {
                    minTimestamp = physicalMemory[i].getLastAccessTimestamp();
                    lruFrame = i;
                }
            }
        }
        
        return (lruFrame != -1) ? physicalMemory[lruFrame].getPage() : null;
    }
    
    /**
     * Crea un objeto ResultadoAcceso con el estado actual
     */
    private ResultadoAcceso createResult(int page, boolean isFault, Integer victimPage, 
                                        Integer victimFrame, Integer lruPage) {
        MarcoMemoria[] memorySnapshot = new MarcoMemoria[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++) {
            memorySnapshot[i] = physicalMemory[i].copy();
        }
        
        return new ResultadoAcceso(page, memorySnapshot, isFault, victimPage, victimFrame, lruPage);
    }
    
    @Override
    public MarcoMemoria[] getMemoryState() {
        MarcoMemoria[] state = new MarcoMemoria[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++) {
            state[i] = physicalMemory[i].copy();
        }
        return state;
    }
    
    @Override
    public void reset() {
        for (int i = 0; i < NUM_FRAMES; i++) {
            physicalMemory[i].free();
        }
        this.pageFaults = 0;
        this.replacements = 0;
        this.currentTimestamp = 0;
    }
    
    @Override
    public int getPageFaults() {
        return pageFaults;
    }
    
    @Override
    public int getReplacements() {
        return replacements;
    }
    
    @Override
    public String getAlgorithmName() {
        return "LRU";
    }
    
    @Override
    public boolean isPageInMemory(int page) {
        return findPageInMemory(page) != -1;
    }
}
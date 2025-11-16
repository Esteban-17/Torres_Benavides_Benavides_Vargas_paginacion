package co.edu.uptc.model;

/**
 * Implementación del algoritmo FIFO (First In First Out)
 * para reemplazo de páginas.
 */
public class FIFO implements AlgoritmoReemplazo {
    
    private static final int NUM_FRAMES = 4;  // Número de marcos de página
    
    private MarcoMemoria[] physicalMemory;    // Memoria física
    private int fifoPointer;                  // Puntero circular para FIFO
    private int pageFaults;                   // Contador de fallos de página
    private int replacements;                 // Contador de reemplazos
    private long currentTimestamp;            // Timestamp actual del sistema
    
    /**
     * Constructor del algoritmo FIFO
     */
    public FIFO() {
        this.physicalMemory = new MarcoMemoria[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++) {
            physicalMemory[i] = new MarcoMemoria();
        }
        this.fifoPointer = 0;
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
            // Hit - la página ya está en memoria
            return createResult(page, false, null, null);
        }
        
        // Miss - fallo de página
        pageFaults++;
        
        // Buscar marco vacío
        int emptyFrame = findEmptyFrame();
        
        if (emptyFrame != -1) {
            // Hay marco vacío disponible
            physicalMemory[emptyFrame].loadPage(page, currentTimestamp);
            return createResult(page, true, null, emptyFrame);
        }
        
        // No hay marco vacío - realizar reemplazo FIFO
        int victimFrame = fifoPointer;
        int victimPage = physicalMemory[victimFrame].getPage();
        
        physicalMemory[victimFrame].loadPage(page, currentTimestamp);
        
        // Avanzar el puntero FIFO de forma circular
        fifoPointer = (fifoPointer + 1) % NUM_FRAMES;
        
        replacements++;
        
        return createResult(page, true, victimPage, victimFrame);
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
     * Crea un objeto ResultadoAcceso con el estado actual
     */
    private ResultadoAcceso createResult(int page, boolean isFault, Integer victimPage, Integer victimFrame) {
        MarcoMemoria[] memorySnapshot = new MarcoMemoria[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++) {
            memorySnapshot[i] = physicalMemory[i].copy();
        }
        
        return new ResultadoAcceso(page, memorySnapshot, isFault, victimPage, victimFrame, null);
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
        this.fifoPointer = 0;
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
        return "FIFO";
    }
    
    @Override
    public boolean isPageInMemory(int page) {
        return findPageInMemory(page) != -1;
    }
    
    /**
     * Obtiene el puntero FIFO actual
     * @return índice del puntero FIFO
     */
    public int getFifoPointer() {
        return fifoPointer;
    }
}
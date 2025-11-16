package co.edu.uptc.model;

/**
 * Representa un marco de página en la memoria física.
 * Contiene información sobre la página cargada y timestamps para los algoritmos.
 */
public class MarcoMemoria {
    private int page;                    // -1 si el marco está vacío
    private long loadTimestamp;          // Timestamp de carga (para FIFO)
    private long lastAccessTimestamp;    // Timestamp del último acceso (para LRU)
    private boolean occupied;            // Indica si el marco está ocupado
    
    /**
     * Constructor por defecto - marco vacío
     */
    public MarcoMemoria() {
        this.page = -1;
        this.loadTimestamp = 0;
        this.lastAccessTimestamp = 0;
        this.occupied = false;
    }
    
    /**
     * Constructor con página inicial
     * @param page número de página a cargar
     * @param timestamp timestamp de carga
     */
    public MarcoMemoria(int page, long timestamp) {
        this.page = page;
        this.loadTimestamp = timestamp;
        this.lastAccessTimestamp = timestamp;
        this.occupied = true;
    }
    
    // Getters y Setters
    public int getPage() {
        return page;
    }
    
    public void setPage(int page) {
        this.page = page;
        this.occupied = (page != -1);
    }
    
    public long getLoadTimestamp() {
        return loadTimestamp;
    }
    
    public void setLoadTimestamp(long loadTimestamp) {
        this.loadTimestamp = loadTimestamp;
    }
    
    public long getLastAccessTimestamp() {
        return lastAccessTimestamp;
    }
    
    public void setLastAccessTimestamp(long lastAccessTimestamp) {
        this.lastAccessTimestamp = lastAccessTimestamp;
    }
    
    public boolean isOccupied() {
        return occupied;
    }
    
    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
    
    /**
     * Libera el marco (lo marca como vacío)
     */
    public void free() {
        this.page = -1;
        this.occupied = false;
        this.loadTimestamp = 0;
        this.lastAccessTimestamp = 0;
    }
    
    /**
     * Carga una página en el marco
     * @param page número de página
     * @param timestamp timestamp actual
     */
    public void loadPage(int page, long timestamp) {
        this.page = page;
        this.loadTimestamp = timestamp;
        this.lastAccessTimestamp = timestamp;
        this.occupied = true;
    }
    
    /**
     * Actualiza el timestamp de último acceso (para LRU)
     * @param timestamp timestamp actual
     */
    public void updateAccess(long timestamp) {
        this.lastAccessTimestamp = timestamp;
    }
    
    /**
     * Crea una copia profunda del marco
     * @return copia del marco
     */
    public MarcoMemoria copy() {
        MarcoMemoria copy = new MarcoMemoria();
        copy.page = this.page;
        copy.loadTimestamp = this.loadTimestamp;
        copy.lastAccessTimestamp = this.lastAccessTimestamp;
        copy.occupied = this.occupied;
        return copy;
    }
    
    @Override
    public String toString() {
        return occupied ? String.valueOf(page) : "_";
    }
}
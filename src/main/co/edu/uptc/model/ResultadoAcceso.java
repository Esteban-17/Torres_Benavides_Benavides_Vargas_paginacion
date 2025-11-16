package co.edu.uptc.model;

/**
 * Representa el resultado de un acceso a página.
 * Contiene toda la información necesaria para mostrar en la tabla de resultados.
 */
public class ResultadoAcceso {
    
    private int pageNumber;                  // Número de página accedida
    private MarcoMemoria[] memoryState;      // Estado de la memoria después del acceso
    private boolean pageFault;               // true si hubo fallo de página
    private Integer victimPage;              // Página víctima reemplazada (null si no hubo reemplazo)
    private Integer victimFrame;             // Marco donde ocurrió el reemplazo
    private Integer lruPage;                 // Página menos recientemente usada (solo para LRU)
    
    /**
     * Constructor completo
     */
    public ResultadoAcceso(int pageNumber, MarcoMemoria[] memoryState, boolean pageFault,
                          Integer victimPage, Integer victimFrame, Integer lruPage) {
        this.pageNumber = pageNumber;
        this.memoryState = memoryState;
        this.pageFault = pageFault;
        this.victimPage = victimPage;
        this.victimFrame = victimFrame;
        this.lruPage = lruPage;
    }
    
    // Getters y Setters
    public int getPageNumber() {
        return pageNumber;
    }
    
    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }
    
    public MarcoMemoria[] getMemoryState() {
        return memoryState;
    }
    
    public void setMemoryState(MarcoMemoria[] memoryState) {
        this.memoryState = memoryState;
    }
    
    public boolean isPageFault() {
        return pageFault;
    }
    
    public void setPageFault(boolean pageFault) {
        this.pageFault = pageFault;
    }
    
    public Integer getVictimPage() {
        return victimPage;
    }
    
    public void setVictimPage(Integer victimPage) {
        this.victimPage = victimPage;
    }
    
    public Integer getVictimFrame() {
        return victimFrame;
    }
    
    public void setVictimFrame(Integer victimFrame) {
        this.victimFrame = victimFrame;
    }
    
    public Integer getLruPage() {
        return lruPage;
    }
    
    public void setLruPage(Integer lruPage) {
        this.lruPage = lruPage;
    }
    
    /**
     * Retorna el estado de memoria como string formateado
     * Ejemplo: [2,3,_,_]
     */
    public String getMemoryStateAsString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < memoryState.length; i++) {
            sb.append(memoryState[i].toString());
            if (i < memoryState.length - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * Retorna el símbolo de fallo (✓ o ✗)
     */
    public String getFaultSymbol() {
        return pageFault ? "✓" : "✗";
    }
    
    /**
     * Retorna información de la víctima formateada
     */
    public String getVictimInfo() {
        if (victimPage == null) {
            return "-";
        }
        return "Pág " + victimPage + " (marco " + victimFrame + ")";
    }
    
    @Override
    public String toString() {
        return "Página: " + pageNumber + ", Estado: " + getMemoryStateAsString() + 
               ", Fallo: " + pageFault + ", Víctima: " + getVictimInfo();
    }
}
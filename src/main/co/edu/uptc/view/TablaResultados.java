package co.edu.uptc.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import co.edu.uptc.model.ResultadoAcceso;
import co.edu.uptc.utilities.ExportadorExcel;

/**
 * Tabla para mostrar los resultados de la simulación.
 */
public class TablaResultados extends VBox {
    
    private TableView<FilaResultado> table;
    private ObservableList<FilaResultado> data;
    private String algorithmName;
    
    /**
     * Constructor
     */
    public TablaResultados(String algorithmName) {
        this.algorithmName = algorithmName;
        this.data = FXCollections.observableArrayList();
        
        initializeTable();
        setupLayout();
    }
    
    /**
     * Inicializa la tabla
     */
    @SuppressWarnings("unchecked")
    private void initializeTable() {
        table = new TableView<>();
        table.setItems(data);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        // Columna de acceso
        TableColumn<FilaResultado, Integer> colAccess = new TableColumn<>("Acceso");
        colAccess.setCellValueFactory(new PropertyValueFactory<>("accessNumber"));
        colAccess.setMinWidth(60);
        colAccess.setStyle("-fx-alignment: CENTER;");
        
        // Columna de página
        TableColumn<FilaResultado, Integer> colPage = new TableColumn<>("Página");
        colPage.setCellValueFactory(new PropertyValueFactory<>("page"));
        colPage.setMinWidth(60);
        colPage.setStyle("-fx-alignment: CENTER;");
        
        // Columna de estado de memoria
        TableColumn<FilaResultado, String> colMemory = new TableColumn<>("Estado Memoria");
        colMemory.setCellValueFactory(new PropertyValueFactory<>("memoryState"));
        colMemory.setMinWidth(150);
        colMemory.setStyle("-fx-alignment: CENTER;");
        
        // Columna de fallo
        TableColumn<FilaResultado, String> colFault = new TableColumn<>("¿Fallo?");
        colFault.setCellValueFactory(new PropertyValueFactory<>("faultSymbol"));
        colFault.setMinWidth(60);
        colFault.setStyle("-fx-alignment: CENTER;");
        
        // Columna de víctima
        TableColumn<FilaResultado, String> colVictim = new TableColumn<>("Víctima");
        colVictim.setCellValueFactory(new PropertyValueFactory<>("victimInfo"));
        colVictim.setMinWidth(150);
        colVictim.setStyle("-fx-alignment: CENTER;");
        
        // Si es LRU, agregar columna de página LRU
        if ("LRU".equals(algorithmName)) {
            TableColumn<FilaResultado, String> colLRU = new TableColumn<>("LRU (menos reciente)");
            colLRU.setCellValueFactory(new PropertyValueFactory<>("lruPage"));
            colLRU.setMinWidth(120);
            colLRU.setStyle("-fx-alignment: CENTER;");
            table.getColumns().addAll(colAccess, colPage, colMemory, colFault, colVictim, colLRU);
        } else {
            table.getColumns().addAll(colAccess, colPage, colMemory, colFault, colVictim);
        }
        
        // Aplicar estilos a las filas
        table.setRowFactory(tv -> new TableRow<FilaResultado>() {
            @Override
            protected void updateItem(FilaResultado item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else if (item.isFault()) {
                    setStyle("-fx-background-color: #FFEBEE;");
                } else {
                    setStyle("-fx-background-color: #E8F5E9;");
                }
            }
        });
    }
    
    /**
     * Configura el layout
     */
    private void setupLayout() {
        this.getChildren().add(table);
        VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);
    }
    
    /**
     * Agrega un resultado a la tabla
     */
    public void addResult(ResultadoAcceso result, int accessNumber) {
        FilaResultado row = new FilaResultado(accessNumber, result);
        data.add(row);
        
        // Hacer scroll al último elemento
        table.scrollTo(row);
    }
    
    /**
     * Limpia la tabla
     */
    public void clear() {
        data.clear();
    }
    
    /**
     * Exporta los resultados a Excel
     */
    public void exportToExcel(String algorithmName) {
        ExportadorExcel.exportarResultados(data, algorithmName);
    }
    
    /**
     * Clase interna para representar una fila de resultados
     */
    public static class FilaResultado {
        private int accessNumber;
        private int page;
        private String memoryState;
        private boolean fault;
        private String faultSymbol;
        private String victimInfo;
        private String lruPage;
        
        public FilaResultado(int accessNumber, ResultadoAcceso result) {
            this.accessNumber = accessNumber;
            this.page = result.getPageNumber();
            this.memoryState = result.getMemoryStateAsString();
            this.fault = result.isPageFault();
            this.faultSymbol = result.getFaultSymbol();
            this.victimInfo = result.getVictimInfo();
            this.lruPage = result.getLruPage() != null ? "Pág " + result.getLruPage() : "-";
        }
        
        // Getters para JavaFX PropertyValueFactory
        public int getAccessNumber() { return accessNumber; }
        public int getPage() { return page; }
        public String getMemoryState() { return memoryState; }
        public boolean isFault() { return fault; }
        public String getFaultSymbol() { return faultSymbol; }
        public String getVictimInfo() { return victimInfo; }
        public String getLruPage() { return lruPage; }
    }
}
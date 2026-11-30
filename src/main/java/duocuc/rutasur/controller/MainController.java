package duocuc.rutasur.controller;

import Model.Vehiculo;
import duocuc.rutasur.repository.VehiculosRepository;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {
    private final VehiculosRepository repo = new VehiculosRepository();

    @FXML private TextField txtRut;
    @FXML private TextField txtDV;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtTel;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtPatente;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtPuertas;
    @FXML private CheckBox chkRemolque;
    @FXML private TextField txtEjes;
    @FXML private ComboBox<String> cbRubro;
    @FXML private TextField txtCC;
    @FXML private CheckBox chkEquipaje;
    @FXML private CheckBox chkTag;

    @FXML private TableView<Vehiculo> tabla;
    @FXML private TableColumn<Vehiculo,Integer> colId;
    @FXML private TableColumn<Vehiculo,String> colTipo;
    @FXML private TableColumn<Vehiculo,String> colPatente;
    @FXML private TableColumn<Vehiculo,String> colMarca;
    @FXML private TableColumn<Vehiculo,String> colModelo;
    @FXML private TableColumn<Vehiculo,Integer> colAnio;
    @FXML private TableColumn<Vehiculo,Integer> colCostoBase;
    @FXML private TableColumn<Vehiculo,Double> colCostoTotal;
    @FXML private TableColumn<Vehiculo,String> colTag;

    @FXML private Label lblMensaje;

    @FXML private void initialize(){
        cbTipo.setItems(FXCollections.observableArrayList("Moto", "Auto", "Camión"));
        cbRubro.setItems(FXCollections.observableArrayList("Agrícola","Construcción"));

        colId.setCellValueFactory(v -> new SimpleObjectProperty<>(v.getValue().getId()));
        colTipo.setCellValueFactory(v -> new SimpleStringProperty(v.getValue().getTipo()));
        colPatente.setCellValueFactory(v -> new SimpleStringProperty(v.getValue().getPatente()));
        colMarca.setCellValueFactory(v -> new SimpleStringProperty(v.getValue().getMarca()));
        colModelo.setCellValueFactory(v -> new SimpleStringProperty(v.getValue().getModelo()));
        colAnio.setCellValueFactory(v -> new SimpleObjectProperty<>(v.getValue().getAnio()));
        colCostoBase.setCellValueFactory(v -> new SimpleObjectProperty<>(v.getValue().getCostoBase()));
        colCostoTotal.setCellValueFactory(v -> new SimpleObjectProperty<>(v.getValue().calcularPeaje()));
        colTag.setCellValueFactory(v -> new SimpleStringProperty(v.getValue().tieneTag() ? "Si":"No"));

        limpiar();
        //cargarTabla();

    }

    @FXML private void limpiar(){
        cbTipo.setDisable(false);
        cbTipo.setValue(null);

        cbRubro.setDisable(false);
        cbRubro.setValue(null);

        txtRut.clear();
        txtDV.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTel.clear();
        txtPatente.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtPuertas.clear();
        txtEjes.clear();
        txtCC.clear();

        chkEquipaje.setSelected(false);
        chkRemolque.setSelected(false);
        chkTag.setSelected(false);

        tabla.getSelectionModel().clearSelection();
    }

}

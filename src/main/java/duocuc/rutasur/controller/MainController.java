package duocuc.rutasur.controller;

import Model.Vehiculo;
import duocuc.rutasur.repository.VehiculosRepository;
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

    @FXML private TableView<Vehiculo> Tabla;
    @FXML private TableColumn<Vehiculo,Integer> colId;
    @FXML private TableColumn<Vehiculo,String> colTipo;
    
}

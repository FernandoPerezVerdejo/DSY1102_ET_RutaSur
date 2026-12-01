package duocuc.rutasur.controller;

import Model.*;
import duocuc.rutasur.repository.VehiculosRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.sql.SQLException;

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

    @FXML private GridPane gridConductor;
    @FXML private GridPane gridAuto;
    @FXML private GridPane gridCamion;
    @FXML private GridPane gridMoto;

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

    private Vehiculo enEdicion;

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

        tabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                cargarFormulario(seleccionado);
            }
        });


        limpiar();
        cargarTabla(); //aqui va el metodo para cargar la tabla

    }

    @FXML private void cargarTabla(){
        try {
            tabla.setItems(FXCollections.observableArrayList(repo.obtenerDatos()));
        } catch (SQLException e){
            mostrarMensaje("Error al cargar vehículos: "+e.getMessage(),true);
        }
    }

    @FXML private void cargarFormulario(Vehiculo vehiculo) {
        enEdicion = vehiculo;

        cbTipo.setValue(vehiculo.getTipo());
        cbTipo.setDisable(true);
        actualizarCmbTipo();

        // Bloquea los datos del conductor porque el SELECT de la tabla no los trae
        gridConductor.setDisable(true);

        txtPatente.setText(vehiculo.getPatente());
        txtMarca.setText(vehiculo.getMarca());
        txtModelo.setText(vehiculo.getModelo());
        txtAnio.setText(String.valueOf(vehiculo.getAnio()));
        chkTag.setSelected(vehiculo.tieneTag());

        if (vehiculo instanceof Auto auto) {
            txtPuertas.setText(String.valueOf(auto.getCantidad_Puertas()));
            chkRemolque.setSelected(auto.isTiene_Remolque());
        } else if (vehiculo instanceof Moto moto) {
            txtCC.setText(String.valueOf(moto.getCilindros()));
            chkEquipaje.setSelected(moto.isTiene_Equpaje());
        } else if (vehiculo instanceof Camion camion) {
            txtEjes.setText(String.valueOf(camion.getCantidad_Ejes()));
            cbRubro.setValue(camion.getRubro());
        }
    }


    @FXML private void editar(){
        if (enEdicion == null) {
            mostrarMensaje("Seleccione primero un vehículo de la tabla para editar.", true);
            return;
        }

        try {
            String tipo = cbTipo.getValue();
            int id = enEdicion.getId();

            // Lee los datos de vehículo
            String marca = txtMarca.getText();
            String modelo = txtModelo.getText();
            int anio = Integer.parseInt(txtAnio.getText().trim());

            // Selecciona la clase
            Vehiculo vehiculo;
            if (tipo.equals("Auto")) {
                String patente = txtPatente.getText().trim();
                if (String.valueOf(patente).length() != 6){
                    throw new IllegalArgumentException("La patente debe de ser de largo 6 caracteres");
                } else if (patente.matches("^[a-zA-Z]{4}\\d{2}$")) {
                }else{
                    throw new IllegalArgumentException("Patente no válida, debe contener 4 Letras y 2 Dígitos");
                }
                int puertas = Integer.parseInt(txtPuertas.getText().trim());
                vehiculo = new Auto(id, marca, modelo, anio, patente, puertas, chkRemolque.isSelected());
            } else if (tipo.equals("Moto")) {
                String patente = txtPatente.getText().trim();
                if (String.valueOf(patente).length() != 5){
                    throw new IllegalArgumentException("La patente debe de ser de largo 5 caracteres");
                } else if (patente.matches("^[a-zA-Z]{3}\\d{2}$")) {
                }else{
                    throw new IllegalArgumentException("Patente no válida,debe contener 3 Letras y 2 Dígitos");
                }
                int cc = Integer.parseInt(txtCC.getText().trim());
                vehiculo = new Moto(id, marca, modelo, anio, patente, chkEquipaje.isSelected(), cc);
            } else if (tipo.equals("Camión")) {
                String patente = txtPatente.getText().trim();
                if (String.valueOf(patente).length() != 6){
                    throw new IllegalArgumentException("La patente debe de ser de largo 6 caracteres");
                } else if (patente.matches("^[a-zA-Z]{2}\\d{4}$")) {
                }else{
                    throw new IllegalArgumentException("Patente no válida, debe contener 2 Letras y 4 Dígitos");
                }
                int ejes = Integer.parseInt(txtEjes.getText().trim());
                vehiculo = new Camion(id, marca, modelo, anio, patente, ejes, cbRubro.getValue());
            } else {
                throw new IllegalArgumentException("Tipo de vehículo no válido.");
            }

            vehiculo.activarTag(chkTag.isSelected());

            // Actualizar a la bd
            //repo.actualizar(vehiculo);
            limpiar();
            cargarTabla();
            mostrarMensaje("Vehículo actualizado correctamente.", false);

        } catch (NumberFormatException e) {
            mostrarMensaje("Año, Puertas, Ejes y CC deben ser números enteros.", true);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        //} catch (SQLException e) {
            mostrarMensaje("Error al actualizar en la base de datos: " + e.getMessage(), true);
        }
    }


    @FXML private void cancelar(){
        limpiar();
        mostrarMensaje("Edición cancelada.",false);
    }

    @FXML private void eliminar(){
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null){
            mostrarMensaje("Selecciona un vehículo de la tabla para eliminar",true);
            return;
        }
        try {
            repo.eliminar(seleccionado.getId());
            cargarTabla();
            mostrarMensaje("Registro de "+seleccionado.getMarca()+
                    " "+seleccionado.getModelo()+" "+seleccionado.getPatente()+" Eliminado corretamente.",false);
        }catch (SQLException e){
            mostrarMensaje(e.getMessage(),true);
        }
        limpiar();
        cargarTabla();
    }


    @FXML private void registrar(){
        try{
            String tipo = cbTipo.getValue();
            if (tipo == null){
                mostrarMensaje("Debe elegir un tipo de vehículo",true);
                return; //evitar error
            }

            //crear el conductor desde el formulario
            int rut = Integer.parseInt(txtRut.getText().trim());
            int telefono = Integer.parseInt(txtTel.getText().trim());
            Conductor conductor = new Conductor(
                    rut,
                    txtDV.getText().trim(),
                    txtNombre.getText().trim(),
                    txtApellido.getText().trim(),
                    telefono
            );
            //System.out.println(conductor);

            //crear el vehiculo desde el formulario
            String marca = txtMarca.getText();
            String modelo = txtModelo.getText();
            int anio = Integer.parseInt(txtAnio.getText().trim());

            if (tipo.equals("Auto")){
                String patente = txtPatente.getText().trim();
                if (String.valueOf(patente).length() != 6){
                    throw new IllegalArgumentException("La patente debe de ser de largo 6 caracteres");
                } else if (patente.matches("^[a-zA-Z]{4}\\d{2}$")) {
                }else{
                    throw new IllegalArgumentException("Patente no válida, debe contener 4 Letras y 2 Dígitos");
                }
                int puertas = Integer.parseInt(txtPuertas.getText().trim());
                boolean remolque = chkRemolque.isSelected();
                Vehiculo vehiculo = new Auto(marca,modelo,anio,patente,conductor,puertas,remolque);
                vehiculo.activarTag(chkTag.isSelected());
                System.out.println(vehiculo);
                repo.guardar(conductor,vehiculo);

            } else if (tipo.equals("Moto")) {
                String patente = txtPatente.getText().trim();
                if (String.valueOf(patente).length() != 5){
                    throw new IllegalArgumentException("La patente debe de ser de largo 5 caracteres");
                } else if (patente.matches("^[a-zA-Z]{3}\\d{2}$")) {
                }else{
                    throw new IllegalArgumentException("Patente no válida,debe contener 3 Letras y 2 Dígitos");
                }
                boolean equipaje = chkEquipaje.isSelected();
                int cc = Integer.parseInt(txtCC.getText().trim());
                Vehiculo vehiculo = new Moto(marca,modelo,anio,patente,conductor,equipaje,cc);
                vehiculo.activarTag(chkTag.isSelected());
                System.out.println(vehiculo);
                repo.guardar(conductor,vehiculo);

            }else if (tipo.equals("Camión")){
                String patente = txtPatente.getText().trim();
                if (String.valueOf(patente).length() != 6){
                    throw new IllegalArgumentException("La patente debe de ser de largo 6 caracteres");
                } else if (patente.matches("^[a-zA-Z]{2}\\d{4}$")) {
                }else{
                    throw new IllegalArgumentException("Patente no válida, debe contener 2 Letras y 4 Dígitos");
                }
                int ejes = Integer.parseInt(txtEjes.getText().trim());
                String rubro = cbRubro.getValue();
                Vehiculo vehiculo = new Camion(marca,modelo,anio,patente,conductor,ejes,rubro);
                vehiculo.activarTag(chkTag.isSelected());
                System.out.println(vehiculo);
                repo.guardar(conductor,vehiculo);

            }else {
                throw new IllegalArgumentException("Tipo de vehículo no válido");
            }

            limpiar(); //limpiar el formulario
            cargarTabla();
            mostrarMensaje("Vehículo registrado correctamente.",false);


        } catch (NumberFormatException e){ // Primer catch por si falla los parseos
            mostrarMensaje("Rut, Télefono, Año Fabricación, Puertas, Ejes y CAC deben ser números enteros.",true);
        } catch (IllegalArgumentException e){ //Segundo catch para las validaciones de los textfields
            mostrarMensaje(e.getMessage(),true);
        } catch (SQLException e){
            mostrarMensaje("Error de la base de datos: "+e.getMessage(),true);
        }
    }

    @FXML private void mostrarMensaje(String mensaje,boolean esError){
        if (lblMensaje != null){
            lblMensaje.setText(mensaje);
            lblMensaje.setStyle(esError ? "-fx-text-fill:red":"-fx-text-fill:green");
        }
    }

    @FXML private void limpiar(){
        //limpiar los combobox
        cbTipo.setDisable(false);
        cbTipo.setValue(null);

        cbRubro.setDisable(false);
        cbRubro.setValue(null);

        gridConductor.setDisable(false);
        enEdicion = null;

        //limpiar los textfield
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

        //limpiar los checkbox
        chkEquipaje.setSelected(false);
        chkRemolque.setSelected(false);
        chkTag.setSelected(false);

        //limpiar la selección de la tabla
        tabla.getSelectionModel().clearSelection();

        //aquí va el metodo para actualizar el ComboBox principal
        actualizarCmbTipo();
    }

    @FXML private void actualizarCmbTipo(){
        String tipo = cbTipo.getValue();

        //bloquear todos los grid
        gridAuto.setDisable(true);
        gridMoto.setDisable(true);
        gridCamion.setDisable(true);

        if (tipo == null){
            return; //evitar error
        }

        if (tipo.equals("Auto")){
            gridAuto.setDisable(false);
        } else if (tipo.equals("Moto")) {
            gridMoto.setDisable(false);
        }else if (tipo.equals("Camión")){
            gridCamion.setDisable(false);
        }

    }

}

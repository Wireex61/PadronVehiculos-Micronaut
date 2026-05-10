package pe.edu.upeu.controller;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import pe.edu.upeu.enums.EstadoCaso;
import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.service.VehiculoService;

@Singleton
public class VehiculoController {

    @FXML private Button btnGuardar, btnActualizar, btnLimpiar, btnEliminar;
    @FXML private TextField txtPlaca, txtMarca, txtModelo, txtDenuncia;
    @FXML private ComboBox<EstadoCaso> cbEstado;
    @FXML private TableView<Vehiculo> tablaVehiculos;

    // Columnas de la tabla
    private TableColumn<Vehiculo, String> colPlaca, colMarca, colModelo, colDenuncia;
    private TableColumn<Vehiculo, EstadoCaso> colEstado;

    @Inject
    private VehiculoService vs;

    // Usaremos este objeto para saber qué vehículo estamos editando
    private Vehiculo vehiculoSeleccionado;

    @FXML
    public void initialize() {
        // Llenar ComboBox
        cbEstado.setItems(FXCollections.observableArrayList(EstadoCaso.values()));

        // Configurar tabla y listar datos
        definirColumnas();
        listar();

        // Eventos de botones
        btnGuardar.setOnAction(e -> {
            operacionGuardar();
            listar();
        });

        btnActualizar.setOnAction(e -> {
            operacionActualizar();
            listar();
        });

        btnEliminar.setOnAction(e -> {
            if (vehiculoSeleccionado != null) {
                vs.delete(vehiculoSeleccionado.getPlaca());
                listar();
                limpiarForm();
            }
        });

        btnLimpiar.setOnAction(e -> limpiarForm());

        // Evento de selección en la tabla
        agregarEventoSeleccion();
    }

    private void operacionGuardar() {
        Vehiculo v = extraerDatosFormulario();
        try {
            vs.save(v);
            limpiarForm();
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo guardar: La placa ya existe.");
        }
    }

    private void operacionActualizar() {
        if (vehiculoSeleccionado != null) {
            Vehiculo v = extraerDatosFormulario();
            vs.update(v); // Micronaut usa la placa (ID) para saber cuál actualizar
            limpiarForm();
        }
    }

    private Vehiculo extraerDatosFormulario() {
        return new Vehiculo(
                txtPlaca.getText(),
                txtMarca.getText(),
                txtModelo.getText(),
                txtDenuncia.getText(),
                cbEstado.getValue()
        );
    }

    private void listar() {
        ObservableList<Vehiculo> data = FXCollections.observableArrayList(vs.finAll());
        tablaVehiculos.setItems(data);
    }

    private void agregarEventoSeleccion() {
        tablaVehiculos.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                vehiculoSeleccionado = newSelection;
                txtPlaca.setText(newSelection.getPlaca());
                txtMarca.setText(newSelection.getMarca());
                txtModelo.setText(newSelection.getModelo());
                txtDenuncia.setText(newSelection.getDenuncia());
                cbEstado.setValue(newSelection.getEstado());

                // Bloqueamos placa porque es el ID y no debe cambiarse al editar
                txtPlaca.setDisable(true);
                btnGuardar.setDisable(true);
                btnActualizar.setDisable(false);
                btnEliminar.setDisable(false);
            }
        });
    }

    private void definirColumnas() {
        colPlaca = new TableColumn<>("Placa");
        colPlaca.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getPlaca()));

        colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getMarca()));

        colModelo = new TableColumn<>("Modelo");
        colModelo.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getModelo()));

        colDenuncia = new TableColumn<>("Denuncia");
        colDenuncia.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getDenuncia()));

        colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(cd -> new SimpleObjectProperty<>(cd.getValue().getEstado()));

        tablaVehiculos.getColumns().setAll(colPlaca, colMarca, colModelo, colDenuncia, colEstado);
    }

    private void limpiarForm() {
        txtPlaca.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtDenuncia.clear();
        cbEstado.getSelectionModel().clearSelection();

        txtPlaca.setDisable(false);
        btnGuardar.setDisable(false);
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
        vehiculoSeleccionado = null;
        tablaVehiculos.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
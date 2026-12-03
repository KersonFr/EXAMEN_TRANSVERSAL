package com.example.examen_transversal.Controlador;

import com.example.examen_transversal.Modelos.Aeronave;
import com.example.examen_transversal.Modelos.Avioneta;
import com.example.examen_transversal.Modelos.Dron;
import com.example.examen_transversal.Modelos.Helicoptero;
import com.example.examen_transversal.Repositorio.RepositorioNaves;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.Year;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class Controller {
    private final RepositorioNaves repositorio = new RepositorioNaves();
    private final ObservableList<Aeronave> datos = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Aeronave, Integer> colCosto;
    @FXML
    private TableColumn<Aeronave, String> colDueno;
    @FXML
    private TableColumn<Aeronave, String> colEstado;
    @FXML
    private TableColumn<Aeronave, String> colMatricula;
    @FXML
    private TableColumn<Aeronave, String> colModelo;
    @FXML
    private TableColumn<Aeronave, String> colTipo;
    @FXML
    private ComboBox<String> comboAereo;
    @FXML
    private ComboBox<String> comboCategoria;
    @FXML
    private ComboBox<String> comboEstado;
    @FXML
    private ComboBox<String> comboMotor;
    @FXML
    private ComboBox<String> comboTren;
    @FXML
    private TextField txtAnoFabricacion;
    @FXML
    private TextField txtAspas;
    @FXML
    private TextField txtBusqueda;
    @FXML
    private TextField txtFabricante;
    @FXML
    private TextField txtFono;
    @FXML
    private TextField txtHorasVuelo;
    @FXML
    private TextField txtMatricula;
    @FXML
    private TextField txtModelo;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtPlazas;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtTiempoVuelo;
    @FXML
    private TableView<Aeronave> tablaAeronaves;

    @FXML
    public void initialize() {
        comboAereo.getItems().addAll("Avioneta", "Helicóptero", "Dron");
        comboEstado.getItems().addAll("Operativo", "En Mantenimiento", "Fuera de Servicio");
        comboMotor.getItems().addAll("Pistón", "Turbohélice", "Eléctrico");
        comboTren.getItems().addAll("Patines", "Ruedas Fijas", "Retráctil");
        comboCategoria.getItems().addAll("Recreativo", "Comercial", "Agrícola", "Inspección");
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));
        tablaAeronaves.setItems(datos);
        cargarTabla();
        desabilitarTodo();
        comboAereo.setOnAction(e -> desabilitarTodo());
    }

    private void desabilitarTodo() {
        String tipo = comboAereo.getValue();

        txtMatricula.setDisable(true);
        txtFabricante.setDisable(true);
        txtModelo.setDisable(true);
        txtAnoFabricacion.setDisable(true);
        txtHorasVuelo.setDisable(true);
        comboEstado.setDisable(true);
        txtPlazas.setDisable(true);
        comboMotor.setDisable(true);
        txtAspas.setDisable(true);
        comboTren.setDisable(true);
        txtTiempoVuelo.setDisable(true);
        comboCategoria.setDisable(true);

        if ("Avioneta".equals(tipo)) {
            txtMatricula.setDisable(false);
            txtFabricante.setDisable(false);
            txtModelo.setDisable(false);
            txtAnoFabricacion.setDisable(false);
            txtHorasVuelo.setDisable(false);
            comboEstado.setDisable(false);
            txtPlazas.setDisable(false);
            comboMotor.setDisable(false);
        }
        if ("Helicóptero".equals(tipo)) {
            txtMatricula.setDisable(false);
            txtFabricante.setDisable(false);
            txtModelo.setDisable(false);
            txtAnoFabricacion.setDisable(false);
            txtHorasVuelo.setDisable(false);
            comboEstado.setDisable(false);
            txtAspas.setDisable(false);
            comboTren.setDisable(false);
        }
        if ("Dron".equals(tipo)) {
            txtMatricula.setDisable(false);
            txtFabricante.setDisable(false);
            txtModelo.setDisable(false);
            txtAnoFabricacion.setDisable(false);
            txtHorasVuelo.setDisable(false);
            comboEstado.setDisable(false);
            txtTiempoVuelo.setDisable(false);
            comboCategoria.setDisable(false);
        }
    }
    private void limpiarCeldas() {
        txtNombre.clear();
        txtRut.clear();
        txtFono.clear();

        txtMatricula.clear();
        txtFabricante.clear();
        txtModelo.clear();
        txtAnoFabricacion.clear();
        txtHorasVuelo.clear();
        comboEstado.setValue(null);

        txtPlazas.clear();
        comboMotor.setValue(null);
        txtAspas.clear();
        comboTren.setValue(null);
        txtTiempoVuelo.clear();
        comboCategoria.setValue(null);

        comboAereo.setValue(null);
        desabilitarTodo();
    }

    @FXML
    void editar() {

    }

    @FXML
    void eliminar() {
        Aeronave seleccionada = tablaAeronaves.getSelectionModel().getSelectedItem();
        if (seleccionada == null){
            mostrarAlerta(AlertType.WARNING, "Selecciones una aeronave en la tabla para eliminar.");
            return;
        }
        if (!confirmar("¿Eliminar la aeronave "+ seleccionada.getMatricula() +"?")){
            return;
        }
        try {
            repositorio.eliminarNave(seleccionada);
            tablaAeronaves.getSelectionModel().clearSelection();
            cargarTabla();
        } catch (SQLException e) {
            mostrarErrorSQL("No se pudo eliminar la aeronave.", e);
        }

    }

    @FXML
    void registrar() {

    }


    private void mostrarAlerta(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).showAndWait();
    }

    private void mostrarErrorSQL(String mensaje, SQLException e) {
        mostrarAlerta(AlertType.ERROR, mensaje + "\n" + e.getMessage());
    }

    private boolean confirmar(String mensaje) {
        return new Alert(AlertType.CONFIRMATION, mensaje, ButtonType.OK, ButtonType.CANCEL)
                .showAndWait()
                .filter(b -> b == ButtonType.OK)
                .isPresent();
    }

    private void cargarTabla() {
        try {
            datos.setAll(repositorio.listarNaves());
        } catch (SQLException e) {
            mostrarErrorSQL("No se pudieron cargar las aeronaves.", e);
        }
    }
}

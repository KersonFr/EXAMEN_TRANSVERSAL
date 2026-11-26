package com.example.examen_transversal.Controlador;

import com.example.examen_transversal.Modelos.Aeronave;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Controller {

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
    private void initialize(){

    }

    @FXML
    void editar() {

    }

    @FXML
    void eliminar() {

    }

    @FXML
    void registrar() {

    }

}

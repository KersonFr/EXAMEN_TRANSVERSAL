package com.example.examen_transversal.Controlador;

import com.example.examen_transversal.Modelos.Aeronave;
import com.example.examen_transversal.Modelos.Avioneta;
import com.example.examen_transversal.Modelos.Dron;
import com.example.examen_transversal.Modelos.Helicoptero;
import com.example.examen_transversal.Repositorio.RepositorioNaves;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
    private static final String ESTADO_HANGAR = "En hangar";
    private static final List<String> ESTADOS =
            List.of(ESTADO_HANGAR, "En inspección técnica", "Certificado", "Entregado");

    private static final int ANO_MINIMO = 1990;
    private static final int MIN_PLAZAS = 1, MAX_PLAZAS = 10;
    private static final int MIN_ASPAS = 2, MAX_ASPAS = 6;
    private static final int MIN_AUTONOMIA = 15, MAX_AUTONOMIA = 300;
    private static final int MAX_NAVES_ACTIVAS_POR_OPERADOR = 3;

    private static final Map<String, Integer> CAPACIDAD_HANGAR = Map.of(
            "Avioneta", 4, "Helicóptero", 3, "Dron", 8);
    private static final Map<String, String> TABLA_POR_TIPO = Map.of(
            "Avioneta", "avioneta", "Helicóptero", "helicoptero", "Dron", "dron");

    private static final Pattern MATRICULA_AVION_HELI = Pattern.compile("CC-[A-Z]{3}");
    private static final Pattern MATRICULA_DRON = Pattern.compile("UAV-[A-Z]{2}\\d{3}");
    private static final Pattern RUT = Pattern.compile("\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]");
    private static final Pattern FONO = Pattern.compile("\\d{9}");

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
        Aeronave original = tablaAeronaves.getSelectionModel().getSelectedItem();
        if (original == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione una aeronave en la tabla para editarla.");
            return;
        }
        try {
            String nuevoEstado = opcion(comboEstado, "Estado");
            validarAvance(original.getEstado(), nuevoEstado);

            Aeronave actualizada = construirAeronave(nuevoEstado);
            actualizada.setNombreDueno(original.getNombreDueno());

            repositorio.editarNave(actualizada);

            tablaAeronaves.getSelectionModel().clearSelection();
            cargarTabla();
            mostrarAlerta(AlertType.INFORMATION, "Aeronave " + actualizada.getMatricula() + " actualizada.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarAlerta(AlertType.WARNING, e.getMessage());
        } catch (SQLException e) {
            mostrarErrorSQL("No se pudo actualizar la aeronave.", e);
        }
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
        if (tablaAeronaves.getSelectionModel().getSelectedItem() != null) {
            mostrarAlerta(AlertType.WARNING,
                    "Hay una aeronave seleccionada. Use EDITAR, o deseleccione la fila para registrar una nueva.");
            return;
        }
        try {
            String nombre = texto(txtNombre, "Nombre/Empresa");
            String rut = texto(txtRut, "Rut");
            if (!RUT.matcher(rut).matches()) {
                throw new IllegalArgumentException("El RUT debe tener el formato 12.345.678-9.");
            }
            int fono = fonoValido();
            Aeronave nave = construirAeronave(ESTADO_HANGAR);

            validarReglasDeNegocio(nave, rut);
            repositorio.agregarOperadorMASnave(nombre, rut, fono, nave);

            limpiarCeldas();
            cargarTabla();
            mostrarAlerta(AlertType.INFORMATION,
                    "Aeronave " + nave.getMatricula() + " registrada en el hangar.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarAlerta(AlertType.WARNING, e.getMessage());
        } catch (SQLException e) {
            mostrarErrorSQL("No se pudo registrar la aeronave en la base de datos.", e);
        }
    }

    private void validarReglasDeNegocio(Aeronave nave, String rut) throws SQLException {
        String tipo = nave.getTipo();

        if (repositorio.existeMatricula(nave.getMatricula())) {
            throw new IllegalStateException("Ya existe una aeronave con la matrícula " + nave.getMatricula() + ".");
        }

        int capacidad = CAPACIDAD_HANGAR.get(tipo);
        if (repositorio.contarEnHangar(TABLA_POR_TIPO.get(tipo)) >= capacidad) {
            throw new IllegalStateException("No hay cupo en el hangar para " + tipo + "s: "
                    + "capacidad máxima de " + capacidad + " no entregadas.");
        }

        if (repositorio.contarNavesActivas(rut) >= MAX_NAVES_ACTIVAS_POR_OPERADOR) {
            throw new IllegalStateException("El operador ya tiene " + MAX_NAVES_ACTIVAS_POR_OPERADOR
                    + " aeronaves activas (máximo permitido).");
        }
    }

    private Aeronave construirAeronave(String estado) {
        String tipo = opcion(comboAereo, "Tipo de aeronave");
        String matricula = texto(txtMatricula, "Matrícula").toUpperCase();
        validarMatricula(tipo, matricula);
        String fabricante = texto(txtFabricante, "Fabricante");
        String modelo = texto(txtModelo, "Modelo");
        int ano = entero(txtAnoFabricacion, "Año de fabricación", ANO_MINIMO, Year.now().getValue());
        double horas = decimal(txtHorasVuelo, "Horas de vuelo");

        return switch (tipo) {
            case "Avioneta" -> new Avioneta(matricula, fabricante, modelo, ano, horas, estado,
                    entero(txtPlazas, "Plazas", MIN_PLAZAS, MAX_PLAZAS), opcion(comboMotor, "Tipo de motor"));
            case "Helicóptero" -> new Helicoptero(matricula, fabricante, modelo, ano, horas, estado,
                    entero(txtAspas, "Cantidad de aspas", MIN_ASPAS, MAX_ASPAS), opcion(comboTren, "Tren de aterrizaje"));
            case "Dron" -> new Dron(matricula, fabricante, modelo, ano, horas, estado,
                    entero(txtTiempoVuelo, "Autonomía (min)", MIN_AUTONOMIA, MAX_AUTONOMIA), opcion(comboCategoria, "Categoría"));
            default -> throw new IllegalArgumentException("Tipo de aeronave no soportado.");
        };
    }

    private static void validarMatricula(String tipo, String matricula) {
        boolean esDron = "Dron".equals(tipo);
        Pattern formato = esDron ? MATRICULA_DRON : MATRICULA_AVION_HELI;
        if (!formato.matcher(matricula).matches()) {
            throw new IllegalArgumentException(esDron
                    ? "Matrícula de dron inválida. Formato: UAV-AG402 (UAV-, 2 letras y 3 dígitos)." : "Matrícula inválida. Formato: CC-ABC (CC- y 3 letras).");
        }
    }

    private static void validarAvance(String actual, String nuevo) {
        int i = ESTADOS.indexOf(actual);
        int j = ESTADOS.indexOf(nuevo);
        if (j < i) {
            throw new IllegalStateException("El estado no puede retroceder a \"" + nuevo + "\".");
        }
        if (j > i + 1) {
            throw new IllegalStateException("Debe avanzar paso a paso. El siguiente estado es \"" + ESTADOS.get(i + 1) + "\".");
        }
    }

    private int fonoValido() {
        String fono = texto(txtFono, "Teléfono");
        if (!FONO.matcher(fono).matches()) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos.");
        }
        return Integer.parseInt(fono);
    }

    private static String texto(TextField campo, String etiqueta) {
        String valor = campo.getText() == null ? "" : campo.getText().trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("Falta completar: " + etiqueta);
        }
        return valor;
    }

    private static int entero(TextField campo, String etiqueta, int min, int max) {
        int valor;
        try {
            valor = Integer.parseInt(texto(campo, etiqueta));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(etiqueta + " debe ser un número entero.");
        }
        if (valor < min || valor > max) {
            throw new IllegalArgumentException(etiqueta + " debe estar entre " + min + " y " + max);
        }
        return valor;
    }

    private static double decimal(TextField campo, String etiqueta) {
        double valor;
        try {
            valor = Double.parseDouble(texto(campo, etiqueta).replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(etiqueta + " debe ser un número.");
        }
        if (valor < 0) {
            throw new IllegalArgumentException(etiqueta + " no puede ser negativa.");
        }
        return valor;
    }

    private static String opcion(ComboBox<String> combo, String etiqueta) {
        if (combo.getValue() == null) {
            throw new IllegalArgumentException("Seleccione: " + etiqueta);
        }
        return combo.getValue();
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

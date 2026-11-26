module com.example.examen_transversal {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.examen_transversal to javafx.fxml;
    exports com.example.examen_transversal;
    exports com.example.examen_transversal.Controlador;
    opens com.example.examen_transversal.Controlador to javafx.fxml;
}
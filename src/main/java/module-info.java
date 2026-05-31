module com.tareas.gestormascotas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.tareas.gestormascotas to javafx.fxml;
    exports com.tareas.gestormascotas;

    opens com.tareas.gestormascotas.controlador to javafx.fxml;
    exports com.tareas.gestormascotas.controlador;
}
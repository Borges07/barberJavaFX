module org.example.projectbarber {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires jdk.jshell;

    opens org.example.projectbarber.model to javafx.base;
    opens org.example.projectbarber.controllers to javafx.fxml;
    exports org.example.projectbarber;
}
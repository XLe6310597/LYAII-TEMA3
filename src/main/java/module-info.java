module aldrichsystems {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires jdk.compiler;
    requires java.desktop;

    opens aldrichsystems.menu3 to javafx.fxml;
    opens aldrichsystems.proyecto1 to javafx.fxml;
    opens aldrichsystems.proyecto2 to javafx.fxml;
    opens aldrichsystems.proyecto3 to javafx.fxml;
    opens aldrichsystems.proyecto4 to javafx.fxml;
    opens aldrichsystems.proyecto5 to javafx.fxml;
    opens aldrichsystems.proyecto6 to javafx.fxml;
    opens aldrichsystems.proyecto7 to javafx.fxml;
    opens aldrichsystems.proyecto8 to javafx.fxml, javafx.base;

    exports aldrichsystems.menu3;
    exports aldrichsystems.proyecto8;
}

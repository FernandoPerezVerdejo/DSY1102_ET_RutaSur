module duocuc.rutasur {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;

    opens duocuc.rutasur.controller to javafx.fxml;

    opens duocuc.rutasur to javafx.graphics, javafx.fxml;
    exports duocuc.rutasur;
}
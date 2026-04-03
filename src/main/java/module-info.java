module com.example.javafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires java.desktop;

    opens com.example.javafx to javafx.fxml;
    exports com.example.javafx;
    exports com.example.javafx.CharacterRemover;
    opens com.example.javafx.CharacterRemover to javafx.fxml;
    exports com.example.javafx.FoodOrderingSystem;
    opens com.example.javafx.FoodOrderingSystem to javafx.fxml;
    exports com.example.javafx.PasswordValidator;
    opens com.example.javafx.PasswordValidator to javafx.fxml;
}
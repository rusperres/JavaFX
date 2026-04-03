package com.example.javafx.PasswordValidator;

import javafx.fxml.FXML;

import java.awt.*;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
public class PasswordValidatorController {
    @FXML
    private PasswordField passwordTextField;

    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        passwordTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue.length()<8){
                statusLabel.setText("Password must be 8 characters long");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
            else if(!newValue.matches(".*[0-9].*")){
                statusLabel.setText("Password must contain at least one digit");
                statusLabel.setStyle("-fx-text-fill: red;");
            }else if(!newValue.matches(".*[^a-zA-Z0-9].*")){
                statusLabel.setText("Password must contain at least one special character");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
            else
            {
                statusLabel.setText("Password is valid");
                statusLabel.setStyle("-fx-text-fill: green;");
            }

        });
    }
}

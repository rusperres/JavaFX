package com.example.javafx.FoodOrderingSystem;

import com.example.javafx.CharacterRemover.CharacterRemover;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class FoodOrderingSystemController {
    @FXML
    private CheckBox cPizza;

    @FXML
    private CheckBox cBurger;

    @FXML
    private CheckBox cFries;

    @FXML
    private CheckBox cSoftdrinks;

    @FXML
    private CheckBox cTea;

    @FXML
    private CheckBox cSundae;

    @FXML
    private RadioButton rbNone;

    @FXML
    private RadioButton rb5;

    @FXML
    private RadioButton rb10;

    @FXML
    private RadioButton rb15;


    @FXML
    public void handleOrder() throws IOException {
        double total = 0;
        if(cPizza.isSelected()){
            total += 100;
        }
        if(cBurger.isSelected()){
            total += 80;
        }
        if(cFries.isSelected()){
            total += 65;
        }
        if(cSoftdrinks.isSelected()){
            total += 55;
        }
        if(cTea.isSelected()){
            total += 50;
        }
        if(cSundae.isSelected()){
            total += 40;
        }
        if(rb15.isSelected()){
            total *= 0.85;
        }else if(rb10.isSelected()){
            total *= 0.90;
        }else if(rb5.isSelected()){
            total *= 0.95;
        }

        String message = String.format("The total price is Php %.2f", total);
        JOptionPane.showMessageDialog(null, message);
    }
}

package com.example.javafx.CharacterRemover;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class CharacterRemoverController {
    @FXML
    private CheckBox vowelCheckBox;

    @FXML
    private CheckBox consonantCheckBox;

    @FXML
    private CheckBox numberCheckBox;

    @FXML
    private Button removeButton;

    @FXML
    private Button restoreButton;

    @FXML
    private Label textLabel;

    @FXML
    public void handleRemove(){
        String text = textLabel.getText();
        if(vowelCheckBox.isSelected()){
            text = text.replaceAll("[AEIOU]", "");
        }
        if(consonantCheckBox.isSelected()){
            text = text.replaceAll("[BCDFGHJKLMNPQRSTVWXYZ]","");
        }
        if(numberCheckBox.isSelected()){
            text = text.replaceAll("[0-9]","");
        }
        textLabel.setText(text);
        System.out.println("Changed text to: " + text);
    }

    @FXML
    public void handleRestore(){
        textLabel.setText("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
    }
}

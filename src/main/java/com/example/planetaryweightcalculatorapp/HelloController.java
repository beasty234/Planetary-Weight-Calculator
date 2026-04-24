package com.example.planetaryweightcalculatorapp;

import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.HashMap;
//import java.util.Scanner;
public class HelloController {
    @FXML
    private TextField massInput;

    @FXML
    private ComboBox<String> planetPicker;

    @FXML
    private Label resultLabel;

    static HashMap<String, Double> gravityMap = new HashMap<>();

    static {
        gravityMap.put("Sun", 28.02);
        gravityMap.put("Mercury", 0.38);
        gravityMap.put("Venus", 0.91);
        gravityMap.put("Earth", 1.0);
        gravityMap.put("Moon", 0.17);
        gravityMap.put("Mars", 0.38);
        gravityMap.put("Jupiter", 2.53);
        gravityMap.put("Saturn", 1.07);
        gravityMap.put("Uranus", 0.89);
        gravityMap.put("Neptune", 1.14);
        gravityMap.put("Pluto", 0.06);
    }

    static double E_Gravity = 9.8;

    public void initialize() {
        planetPicker.getItems().addAll(gravityMap.keySet());
    }
    @FXML
    public void onCalculateClick() {
        System.out.println("What is the mass of the object?");
        double inputmass = 0;
        try {
            inputmass = Double.parseDouble(massInput.getText());
        } catch (NumberFormatException e){
            resultLabel.setText("❌ Error: Please enter a valid number!");
        }

        String cBody = planetPicker.getValue();
        double cBodyM = gravityMap.get(cBody);
        resultLabel.setText("The weight of the object on " + cBody + " is\n " + inputmass * cBodyM * E_Gravity + " N");
    }
}

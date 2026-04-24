module com.example.planetaryweightcalculatorapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.planetaryweightcalculatorapp to javafx.fxml;
    exports com.example.planetaryweightcalculatorapp;
}
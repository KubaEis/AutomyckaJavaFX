package com.example.demo;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private Fronta fronta = new Fronta();
    private int trzba = 0;
    private int umyto = 0;
    private Automobil posledni = null;

    @FXML private TextField spzField;
    @FXML private ComboBox<String> programBox;
    @FXML private CheckBox voskBox;
    @FXML private Label cenaLabel;
    @FXML private Label prvniLabel;
    @FXML private Label cekaLabel;
    @FXML private Label umytoLabel;
    @FXML private Label trzbaLabel;
    @FXML private Label posledniLabel;
    @FXML private Label zpravaLabel;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("aplikace.fxml"));
        stage.setTitle("Simulátor automyčky");
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }

    @FXML
    private void initialize() {
        programBox.getItems().addAll("Základní", "Standard", "Premium");
    }

    @FXML
    private void aktualizujCenu() {
        int cena = Automobil.cenaProgramu(programBox.getValue()) + (voskBox.isSelected() ? 50 : 0);
        cenaLabel.setText("Cena: " + cena + " Kč");
    }

    @FXML
    private void zarad() {
        String spz = spzField.getText().trim();
        if (spz.isEmpty()) {
            zpravaLabel.setText("Zadejte SPZ!");
            return;
        }
        if (programBox.getValue() == null) {
            zpravaLabel.setText("Vyberte program!");
            return;
        }
        Automobil a = new Automobil(spz, programBox.getValue(), voskBox.isSelected());
        try {
            fronta.vloz(a);
            zpravaLabel.setText("Zařazeno: " + a);
            spzField.clear();
            voskBox.setSelected(false);
            aktualizujCenu();
        } catch (FrontaSizeException ex) {
            zpravaLabel.setText(ex.getMessage() + "!");
        }
        aktualizujStatistiky();
    }

    @FXML
    private void obsluz() {
        try {
            Automobil a = fronta.odeber();
            trzba += a.getCelkovaCena();
            umyto++;
            posledni = a;
            zpravaLabel.setText("Umyto: " + a);
        } catch (FrontaSizeException ex) {
            zpravaLabel.setText("Fronta je prázdná, není koho obsloužit.");
        }
        aktualizujStatistiky();
    }

    @FXML
    private void vyprazdnit() {
        fronta.vymaz();
        zpravaLabel.setText("Fronta vyprázdněna.");
        aktualizujStatistiky();
    }

    @FXML
    private void reset() {
        fronta.vymaz();
        trzba = 0;
        umyto = 0;
        posledni = null;
        zpravaLabel.setText("Reset proveden.");
        aktualizujStatistiky();
    }

    @FXML
    private void info() {
        new Alert(Alert.AlertType.INFORMATION,
                "Simulátor automyčky\nAuta jsou obsluhována v pořadí, v jakém přijela (FIFO).").showAndWait();
    }

    @FXML
    private void konec() {
        Platform.exit();
    }

    private void aktualizujStatistiky() {
        prvniLabel.setText(fronta.jePrazdna() ? "-" : fronta.prvni().toString());
        cekaLabel.setText(String.valueOf(fronta.velikost()));
        umytoLabel.setText(String.valueOf(umyto));
        trzbaLabel.setText(trzba + " Kč");
        posledniLabel.setText(posledni == null ? "-" : posledni.toString());
    }

    public static void main(String[] args) {
        launch();
    }
}

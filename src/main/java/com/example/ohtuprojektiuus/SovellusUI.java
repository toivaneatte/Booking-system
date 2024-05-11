package com.example.ohtuprojektiuus;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;


public class SovellusUI extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SovellusUI.class.getResource("Ohjain.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 720);
        primaryStage.setTitle("Vuokratoimistot Oy");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

        FXMLLoader uusiKayttajaLoader = new FXMLLoader(SovellusUI.class.getResource("Uusikayttaja.fxml"));
        Parent ukScene = uusiKayttajaLoader.load();
        Stage ukStage = new Stage();
        ukStage.setScene(new Scene(ukScene, 1280, 720));
        ukStage.setTitle("Uusikäyttäjä");
        ukStage.setResizable(false);
        ukStage.show();

        FXMLLoader varausLoader = new FXMLLoader(SovellusUI.class.getResource("Varaus.fxml"));
        Parent vScene = varausLoader.load();
        Stage vStage = new Stage();
        vStage.setScene(new Scene(vScene, 1280, 720));
        vStage.setTitle("Varaus");
        vStage.setResizable(false);
        vStage.show();


        FXMLLoader palveluLoader = new FXMLLoader(SovellusUI.class.getResource("Palvelut.fxml"));
        Parent pScene = palveluLoader.load();
        Stage pStage = new Stage();
        pStage.setScene(new Scene(pScene, 1280, 720));
        pStage.setTitle("Palvelut");
        pStage.setResizable(false);
        pStage.show();

        FXMLLoader laskuLoader = new FXMLLoader(SovellusUI.class.getResource("Lasku.fxml"));
        Parent lScene = laskuLoader.load();
        Stage lStage = new Stage();
        lStage.setScene(new Scene(lScene, 1280, 720));
        lStage.setTitle("Lasku");
        lStage.setResizable(false);
        lStage.show();
    }


    // Alkunäytön toiminnallisuus

//     @FXML
//
//    private TextField kayttajaNimiKentta;
//
//    String kayttaja = kayttajaNimiKentta.getText();
//
//    private PasswordField salasanaKentta;
//
//    String salasana = salasanaKentta.getText();


// Luo kayttaja painike

    @FXML
private Button poistumisPainike;

    private void toiminta(ActionEvent event1) {
    poistumisPainike.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            Platform.exit();
        }








            // Määrittää minkä toimistotilan käyttäjä on valinnut
// Muutetaan toimistotila ID:ksi??
            @FXML
            private ChoiceBox<String> toimistoValinta;

            public void valittuToimisto() {
                String valittu = toimistoValinta.getValue();
                System.out.println(valittu);


            }
        })
    ;}

}

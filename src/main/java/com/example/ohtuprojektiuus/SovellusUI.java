package com.example.ohtuprojektiuus;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Popup;
import javafx.stage.Stage;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;


//import static com.example.ohtuprojektiuus.Tietokanta.lataaToimipisteet;


public class SovellusUI extends Application {
    @FXML
    private ListView<String> asiakasTiedot;


    private int kirjautunutID = -1;


    @FXML
    private Button uusiKayttajaPainike;
    @FXML
    private ChoiceBox<String> choiceBox;

    @FXML
    private TextArea laskunTiedot;

    @FXML
    private CheckBox siivous;
    @FXML
    private CheckBox kokoustila;
    @FXML
    private CheckBox taukotila;
    @FXML
    private CheckBox suihkutilat;
    @FXML
    private CheckBox esteeton;
    @FXML
    private CheckBox pysakointi;
    @FXML
    private CheckBox catering;
    @FXML
    private Button poistaAsiakas;
    @FXML
    private ListView lwPvm;
    @FXML
    private ListView lwToimitila;



    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        int tokeni = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());
        System.out.println("Tuleeko tiedot tänne" + Tietokanta.haeAsiakkaat(tokeni) );



        FXMLLoader fxmlLoader = new FXMLLoader(SovellusUI.class.getResource("Ohjain.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 720);
        primaryStage.setTitle("Vuokratoimistot Oy");
        primaryStage.getIcons().add(new Image("file:src/main/resources/com/example/ohtuprojektiuus/Kuvat/icon.png"));


        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

//        FXMLLoader uusiKayttajaLoader = new FXMLLoader(SovellusUI.class.getResource("Uusikayttaja.fxml"));
//        Parent ukScene = uusiKayttajaLoader.load();
//        Stage ukStage = new Stage();
//        ukStage.setScene(new Scene(ukScene, 1280, 720));
//        ukStage.setTitle("Uusikäyttäjä");
//        ukStage.setResizable(false);
//        ukStage.show();

//        FXMLLoader varausLoader = new FXMLLoader(SovellusUI.class.getResource("Varaus.fxml"));
//        Parent vScene = varausLoader.load();
//        Stage vStage = new Stage();
//        vStage.setScene(new Scene(vScene, 1280, 720));
//        vStage.setTitle("Varaus");
//        vStage.setResizable(false);
//        vStage.show();
//
//
//        FXMLLoader palveluLoader = new FXMLLoader(SovellusUI.class.getResource("Palvelut.fxml"));
//        Parent pScene = palveluLoader.load();
//        Stage pStage = new Stage();
//        pStage.setScene(new Scene(pScene, 1280, 720));
//        pStage.setTitle("Palvelut");
//        pStage.setResizable(false);
//        pStage.show();
//
//        FXMLLoader laskuLoader = new FXMLLoader(SovellusUI.class.getResource("Lasku.fxml"));
//        Parent lScene = laskuLoader.load();
//        Stage lStage = new Stage();
//        lStage.setScene(new Scene(lScene, 1280, 720));
//        lStage.setTitle("Lasku");
//        lStage.setResizable(false);
//        lStage.show();

    }
    public void initializeListView() {
        int tokeni = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());
        ObservableList<String> asiakkaanTiedot = Tietokanta.haeAsiakkaat(tokeni);
        asiakasTiedot.setItems(asiakkaanTiedot);
        // asiakasTiedot.setItems(asiakkaat);
    }
    public void initializepvmListView() {
         int PVMtoken = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());
            ObservableList<String> varauspvm = Tietokanta.haeVarausPvm(PVMtoken);
            lwPvm.setItems(varauspvm);
        System.out.println(varauspvm + "varauspvm");
        }

        public void initializevarausListView() {
        int varausToken = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());
            ObservableList<String> tuotuLista = Tietokanta.haeVarausToimitila(varausToken);
            System.out.println(tuotuLista + "tuotulista");
            ObservableList<String> varatutToimistot = FXCollections.observableArrayList();

            for (String item : tuotuLista) {
                try {
                    int number = Integer.parseInt(item);


                    String oikeaTila ="";

                    if (number == 1) {
                        oikeaTila = "Tiedepuisto 1 A 3";
                    } else if (number == 2) {
                        oikeaTila = "Tiedepuisto 1 A 4";
                    } else if (number == 3) {
                        oikeaTila = "Tiedepuisto 2 A 6";
                    } else if (number == 4) {
                        oikeaTila = "Tiedepuisto 2 A 8";
                    } else if (number == 5) {
                        oikeaTila = "Merimiehenkatu 6";
                    } else if (number == 6) {
                        oikeaTila = "Sepänkatu 4";
                    } else {
                    }

                    varatutToimistot.add(oikeaTila);
                } catch (NumberFormatException e) {
                }
                System.out.println(varatutToimistot + "toimistot");
        }

            lwToimitila.setItems(varatutToimistot);

        }

//        ObservableList<Asiakas> asiakkaat = Tietokanta.haeAsiakkaat();
//
//        ObservableList<String> asiakasInfoList = FXCollections.observableArrayList();
//
//            for (Asiakas asiakas : asiakkaat) {
//                String asiakasInfo = "Nimi: " + asiakas.getNimi() + ", Email: " + asiakas.getEmail();
//                asiakasInfoList.add(asiakasInfo);
//            }
//
//            asiakasTiedot.setItems(asiakasInfoList);


    public void initializeChoiceBox() {
        Tietokanta.lataaToimitilat(choiceBox);
        System.out.println("Haetaan tietokannasta toimitiloja...");
    }


    public void tiedotLaskuun() {
//        laskunTiedot.appendText("Lasku: \n \n");

        System.out.println("moi");
        for (String item : TiedostoonKirjoitus.tuoListaTiedostosta()) {
            laskunTiedot.appendText(item  + "\n");
        }
        Double alvi = ((Integer.valueOf(TiedostoonKirjoitus.palveluidenHinnatTiedostosta()) * 0.24));
        DecimalFormat df = new DecimalFormat("#.00");
        String alvFormatoitu = df.format(alvi);
        laskunTiedot.appendText("Alv (24%): " +alvFormatoitu + "€");
        laskunTiedot.appendText("\n \n \n \n");
        Double loppusumma = (Integer.valueOf(TiedostoonKirjoitus.palveluidenHinnatTiedostosta()) * 1.24);
        String summaFormatoitu = df.format(loppusumma);
        laskunTiedot.appendText("Yhteensä: " + summaFormatoitu + "€");
    }

        public void initializeTextArea () {
            tiedotLaskuun();
        }
        @FXML
        public void initialize () {
            initializeChoiceBox();
            initializeTextArea();
            initializeListView();
            initializepvmListView();
            initializevarausListView();
            System.out.println("toimisko");
        }

// Luo kayttaja painike

    @FXML
    private AnchorPane alkuNakyma;


    @FXML
    private void sceneVaihto(ActionEvent event1) throws IOException {

        /**
         * Tarkistaa mikä luokka käytössä
         */
        Stage stage = (Stage) ((Node) event1.getSource()).getScene().getWindow();

        /**
         * Näkymä, johon vaihdetaan ja asetetaan näkymän koko
         */
        Scene uusiKayttajaScene = new Scene(FXMLLoader.load(getClass().getResource("UusiKayttaja.fxml")), 1280, 720);

        /**
         * Asetetaan scene
         */
        stage.setScene(uusiKayttajaScene);

        /**
         *  Asetetaan otsikko ja muita scenen toiminnallisuuksia
         */
        stage.setTitle("Uusikäyttäjä");
        stage.setResizable(false);
        stage.show();
    }


    /**
     * Ohjaimen poistumispainikkeen toiminnallisuus
     */
    @FXML
    private Button poistumisPainike;

    public void poistuminen(ActionEvent event1) {
        Platform.exit();
    }

    //virhe ikkuna
    public static void virheIkkuna(String otsikko, String viesti) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Virhe: " + otsikko);
        alert.setHeaderText(null);
        alert.setContentText(viesti);
        alert.showAndWait();
    }

    // Kirjautumispainike kesken
    @FXML
    private Button kirjautumisPainike;

    @FXML
    public PasswordField pfSalasana;

    @FXML
    public TextField tfKayttaja;


    public void kirjautuminen(ActionEvent event2) throws IOException {
        String kayttaja = tfKayttaja.getText();
        String salasana = pfSalasana.getText();


        // Tarkista kirjautumistulos
        boolean kirjautuminenOnnistui = Tietokanta.kirjauduSisaan(kayttaja, salasana);

        if (kirjautuminenOnnistui) {

            int KirjautunutID = Tietokanta.haeAsiakkaanID(kayttaja);
            setKirjautunutID(kirjautunutID);

            int updatedID = Tietokanta.haeAsiakkaanID(kayttaja);
            setKirjautunutID(updatedID);

            TiedostoonKirjoitus.tiedostoonKirjoitus(String.valueOf(updatedID));


            System.out.println("Kirjautunut ID: " + updatedID);

            // Siirry varausnäkymään
            Stage stageVaraus = (Stage) ((Node) event2.getSource()).getScene().getWindow();
            Scene varausNakyma = new Scene(FXMLLoader.load(getClass().getResource("Varaus.fxml")), 1280, 720);

            stageVaraus.setScene(varausNakyma);
            stageVaraus.setTitle("Varaus");
            stageVaraus.setResizable(false);
            stageVaraus.show();
        } else {
            // Ilmoita käyttäjälle epäonnistuneesta kirjautumisesta esimerkiksi tekstikentän kautta
            SovellusUI.virheIkkuna("Virhe", "Kirjautuminen epäonnistui. Tarkista käyttäjänimi ja salasana.");
        }
    }


//        stage = (Stage) alkuNakyma.getScene().getWindow();
//        System.out.println("sovellus meni kiinni");
//


    // Määrittää minkä toimistotilan käyttäjä on valinnut
/* Muutetaan toimistotila ID:ksi??
            @FXML
            private ChoiceBox<String> toimistoValinta;

            public void valittuToimisto() {
                String valittu = toimistoValinta.getValue();
                System.out.println(valittu);


            }


*/
    //luokayttaja painike ja sen toiminnallisuus
    @FXML
    public TextField tfNimi;
    @FXML
    public TextField tfOsoite;
    @FXML
    public TextField tfEmail;
    @FXML
    public TextField tfPuhelin;
    @FXML
    public TextField tfPostiNro;
    @FXML
    public TextField tfPostitoimipaikka;
    @FXML
    public PasswordField pfPassword;


    @FXML
    public void luoKayttajaButton(ActionEvent eventJoo) throws IOException {
        String nimi = tfNimi.getText();
        String osoite = tfOsoite.getText();
        String email = tfEmail.getText();
        String puhelin_nro = tfPuhelin.getText();
        String postinro = tfPostiNro.getText();
        String postitoimipaikka = tfPostitoimipaikka.getText();
        String password = pfPassword.getText();
        // kutsutaan tietokannan metodia asiakkaan lisäämiseksi
        Tietokanta.lisaaAsiakas(nimi, osoite, email, puhelin_nro, postinro, postitoimipaikka, password);
        Stage stage = (Stage) ((Node) eventJoo.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);

        stage.setScene(ohjainNakyma);

        stage.setTitle("Vuokratoimistot Oy");
        stage.setResizable(false);
        stage.show();

    }


    // Peruuttaminen uusikayttaja ikkunassa
    /**
     * Uusi-käyttäjä ikkunassa olevan peruuta napin toiminnallisuus, joka johtaa ohjain näkymään
     */
    @FXML
    private Button peruuta;

    public void peruuttaminen(ActionEvent event4) throws IOException {


        Stage stage1 = (Stage) ((Node) event4.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        /**
         * Asetetaan scene
         */
        stage1.setScene(ohjainNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage1.setTitle("Vuokratoimistot Oy");
        stage1.setResizable(false);
        stage1.show();
    }


    //varaus nappi
    @FXML
    public DatePicker kalenteri;

    @FXML
    public Button varaa;


    private void setKirjautunutID(int kirjautunutID) {
        this.kirjautunutID = kirjautunutID;
        System.out.println("testi" + kirjautunutID);
    }

    public int getKirjautunutID() {
        return kirjautunutID;
    }

    public void varaaToimitilaNappi(ActionEvent eventVaraa) throws IOException {


        Integer toimipisteenId = Tietokanta.haeToimipisteet(String.valueOf(choiceBox.getValue()));
        Tietokanta.haeToimipisteet(choiceBox.getValue());

        int haku = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());

        System.out.println("Varaajan id:" + kirjautunutID);
        //Alla on komento millä lisää laskutukseen, mutta kirjautunutID ei päivity oikeaksi vielä eli korjaa se ensimmäisenä kts. rivi 172
        //UPDATE: tohon kirjautunutID tilalle tarvii saada ilmeisesti se foreign key tai jotain emt oon aika väsyny atm, mutta suorita ja koita tehä varaus ja kato toi mitä tietokantavirhe sanoo konsolissa.
        Tietokanta.lisaaVaraus(Date.valueOf(kalenteri.getValue()), haku, toimipisteenId);


        Stage stage4 = (Stage) ((Node) eventVaraa.getSource()).getScene().getWindow();
        Scene toimiTilaNakyma = new Scene(FXMLLoader.load(getClass().getResource("Palvelut.fxml")), 1280, 720);


        stage4.setScene(toimiTilaNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage4.setTitle("Vuokratoimistot Oy");
        stage4.setResizable(false);
        stage4.show();

    }



    /**
     * Varaus näkymän kirjaudu-ulos nappi, joka johtaa ohjain näkymään
     */
    @FXML
    private Button varausUlos;

    public void varauksenUlos(ActionEvent event5) throws IOException {
        Stage stage1 = (Stage) ((Node) event5.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        /**
         * Asetetaan scene
         */
        stage1.setScene(ohjainNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage1.setTitle("Vuokratoimistot Oy");
        stage1.setResizable(false);
        stage1.show();


        /**
         * Lasku näkymän napit:
         */


    }

    /**
     * lasku näkymän Luo uusi varaus napin toiminnallisuudet, joka johtaa takaisin varaus näkymään
     */
    @FXML
    private Button laskuUusiVaraus;

    public void laskuUusiVaraus(ActionEvent event6) throws IOException {
        Stage stage2 = (Stage) ((Node) event6.getSource()).getScene().getWindow();
        Scene varausNakyma = new Scene(FXMLLoader.load(getClass().getResource("Varaus.fxml")), 1280, 720);
        /**
         * Asetetaan scene
         */

        stage2.setScene(varausNakyma);

        /**
         * Asetetaan otsikko ja muita scenen toiminnallisuuksia
         */

        stage2.setTitle("Varaus");
        stage2.setResizable(false);
        stage2.show();

    }

    /**
     * Lasku näkymän palaa palveluihin napin toiminnallisuudet, joka johtaa palvelut näkymään
     */
    @FXML
    private Button palveluihinPalaaminen;

    public void palveluihinPalaaminen(ActionEvent event7) throws IOException {
        Stage stage3 = (Stage) ((Node) event7.getSource()).getScene().getWindow();
        Scene palvelutNakyma = new Scene(FXMLLoader.load(getClass().getResource("Palvelut.fxml")), 1280, 720);
        /**
         * Asetetaan scene
         */
        stage3.setScene(palvelutNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage3.setTitle("Palvelut");
        stage3.setResizable(false);
        stage3.show();
    }

    /**
     * Lasku näkymän kirjaudu ulos nappula, joka johtaa takaisin Ohjain näkymään
     */
    @FXML
    private Button ulosLasku;

    public void ulosLasku(ActionEvent event8) throws IOException {
        Stage stage1 = (Stage) ((Node) event8.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        /**
         * Asetetaan secene
         */
        stage1.setScene(ohjainNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage1.setTitle("Vuokratoimistot Oy");
        stage1.setResizable(false);
        stage1.show();
    }

    /**
     * Palveluiden nappi toiminnot
     */

    /**
     * Palvelut näkymän nappi siirry, joka johtaa lasku näkymään
     */
    @FXML
    private Button siirry;



    public void siirryLaskuun(ActionEvent event9) throws IOException {

        int lisahinta = 0;
        ArrayList<String> palveluLista = new ArrayList<String>();

        if (siivous.isSelected()) {
            lisahinta += 45;
            palveluLista.add("Siivous: 45,00€");
        } else {

        }

        if (kokoustila.isSelected()) {
            lisahinta += 100;
            palveluLista.add("Kokoustila: 100,00€");
        } else {

        }

        if (taukotila.isSelected()) {
            lisahinta += 30;
            palveluLista.add("Taukotila: 30,00€");
        } else {

        }

        if (suihkutilat.isSelected()) {
            lisahinta += 20;
            palveluLista.add("Suihkutilat: 20,00€");
        } else {

        }

        if (esteeton.isSelected()) {
            lisahinta += 5;
            palveluLista.add("Esteetön: 5,00€");
        } else {

        }

        if (pysakointi.isSelected()) {
            lisahinta += 10;
            palveluLista.add("Pysäköinti: 10,00€");
        } else {

        }

        if (catering.isSelected()) {
            lisahinta += 150;
            palveluLista.add("Catering: 150,00€");
        } else {

        }
        System.out.println(palveluLista);

        TiedostoonKirjoitus.PalveluidenHinnatTiedostoon(String.valueOf(lisahinta));

        TiedostoonKirjoitus.PalvelutTiedostoon(palveluLista);



        Stage stage4 = (Stage) ((Node) event9.getSource()).getScene().getWindow();
        Scene laskuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Lasku.fxml")), 1280, 720);
        /**
         * Scenen asetus
         */
        stage4.setScene(laskuNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage4.setTitle("Lasku");
        stage4.setResizable(false);
        stage4.show();



    }


@FXML
    private Button siirryAsiakasTietoihin;
    public void siirryAsiakas(ActionEvent event9) throws IOException {

        Stage stage5 = (Stage) ((Node) event9.getSource()).getScene().getWindow();
        Scene tietoNakyma = new Scene(FXMLLoader.load(getClass().getResource("Asiakastiedot.fxml")), 1280, 720);
        /**
         * Scenen asetus
         */
        stage5.setScene(tietoNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage5.setTitle("Lasku");
        stage5.setResizable(false);
        stage5.show();
    }
@FXML
    private Button palaaAlkuNayttoon;

    public void palaAlkuun(ActionEvent event9) throws IOException {

            Stage stage5 = (Stage) ((Node) event9.getSource()).getScene().getWindow();
            Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
            /**
             * Scenen asetus
             */
            stage5.setScene(alkuNakyma);

            /**
             * Otsikon asetus ja muita scenen toiminnallisuuksia
             */
            stage5.setTitle("Lasku");
            stage5.setResizable(false);
            stage5.show();
        }
        @FXML
        private Button paperiLasku;
        @FXML
        private Button sahkoPostiLasku;
        public void sahkoPostiLasku(ActionEvent event9) throws IOException {


            Stage popupStage = new Stage();
            popupStage.setTitle("Sähköpostilasku");

            Label laskuSahkoPostiin = new Label("Lasku lähetetty sähköpostiin");
            laskuSahkoPostiin.setStyle("-fx-font-size: 14;");




            VBox spPopup = new VBox(10);
            Scene scene = new Scene(spPopup,400,200);
            popupStage.setScene(scene);


            Button suljePopup = new Button("Sulje");
            spPopup.getChildren().addAll(laskuSahkoPostiin, suljePopup);
            spPopup.setAlignment(Pos.CENTER);

            suljePopup.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    popupStage.close();
                }
            });


            // Show the popup
            popupStage.showAndWait();


//            final Popup SahkoLaskuPopup = new Popup();
//            SahkoLaskuPopup.setX(300);
//            SahkoLaskuPopup.setY(200);
//            SahkoLaskuPopup.getContent().add(laskuSahkoPostiin);
//            SahkoLaskuPopup.setAutoHide(true);
//
//            Stage currentStage = (Stage) ((Node) event9.getSource()).getScene().getWindow();
//
//
//            SahkoLaskuPopup.show(currentStage);
        }


        public void paperLasku(ActionEvent event10) throws IOException {
            Stage popupStage = new Stage();
            popupStage.setTitle("Paperilasku");

            Label laskuSahkoPostiin = new Label("Lasku lähetetty postissa");
            laskuSahkoPostiin.setStyle("-fx-font-size: 14;");




            VBox spPopup = new VBox(10);
            Scene scene = new Scene(spPopup,400,200);
            popupStage.setScene(scene);


            Button suljePopup = new Button("Sulje");
            spPopup.getChildren().addAll(laskuSahkoPostiin, suljePopup);
            spPopup.setAlignment(Pos.CENTER);

            suljePopup.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    popupStage.close();
                }
            });


            // Show the popup
            popupStage.showAndWait();


        }

public void asiakkaanPoisto(ActionEvent event11) throws IOException {

            int poistettavaID = Integer.valueOf(TiedostoonKirjoitus.tiedostostaLukeminen());
    Tietokanta.poistaKayttaja(poistettavaID);
    Stage stage7 = (Stage) ((Node) event11.getSource()).getScene().getWindow();
    Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
    /**
     * Scenen asetus
     */
    stage7.setScene(alkuNakyma);

    /**
     * Otsikon asetus ja muita scenen toiminnallisuuksia
     */
    stage7.setTitle("Lasku");
    stage7.setResizable(false);
    stage7.show();

}
@FXML
private Button paluuVaraukseen;
    public void paluuVaraus(ActionEvent event11) throws IOException {

        int poistettavaID = Integer.valueOf(TiedostoonKirjoitus.tiedostostaLukeminen());
        Stage stage7 = (Stage) ((Node) event11.getSource()).getScene().getWindow();
        Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        /**
         * Scenen asetus
         */
        stage7.setScene(alkuNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage7.setTitle("Vuokratoimistot Oy");
        stage7.setResizable(false);
        stage7.show();

    }
@FXML
    private Button varauksenTarkistus;

    public void varaustenTarkistus(ActionEvent event11) throws IOException {

        int poistettavaID = Integer.valueOf(TiedostoonKirjoitus.tiedostostaLukeminen());
        Stage stage7 = (Stage) ((Node) event11.getSource()).getScene().getWindow();
        Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("AsiakkaanVaraukset.fxml")), 1280, 720);
        /**
         * Scenen asetus
         */
        stage7.setScene(alkuNakyma);

        /**
         * Otsikon asetus ja muita scenen toiminnallisuuksia
         */
        stage7.setTitle("Asiakkaan varaukset");
        stage7.setResizable(false);
        stage7.show();

    }

}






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
    /**
     *Listview, jossa näkyy asiakkaan tiedot
     */
    @FXML
    private ListView<String> asiakasTiedot;

    /**
     * ID, jolla käyttäjä on kirjautunut sisään
     */
    private int kirjautunutID = -1;

    /**
     * Painike uuden käyttäjän luontia varten
     */
    @FXML
    private Button uusiKayttajaPainike;
    /**
     * ChoiceBox, jossa näkyy valittavat toimitilat
     */
    @FXML
    private ChoiceBox<String> choiceBox;
    /**
     * TextArea, jossa näkyy laskun tiedot
     */
    @FXML
    private TextArea laskunTiedot;
    /**
     * Checkbox, jolla valitaan ottaako siivouksen palveluksi
     */
    @FXML
    private CheckBox siivous;
    /**
     * Checkbox, jolla valitaan ottaako kokoustilan palveluksi
     */
    @FXML
    private CheckBox kokoustila;
    /**
     * Checkbox, jolla valitaan ottaako taukotilan palveluksi
     */
    @FXML
    private CheckBox taukotila;
    /**
     * Checkbox, jolla valitaan ottaako suihkutilat palveluksi
     */
    @FXML
    private CheckBox suihkutilat;
    /**
     * Checkbox, jolla valitaan ottaako esteettömän kulkemisen
     */
    @FXML
    private CheckBox esteeton;
    /**
     * Checkbox, jolla valitaan ottaako pysäköinnin palveluksi
     */
    @FXML
    private CheckBox pysakointi;
    /**
     * Checkbox, jolla valitaan ottaako cateringin palveluksi
     */
    @FXML
    private CheckBox catering;
    /**
     * Painike, jolla poistetaan kayttäjä, sekä mennään seuraavaan näkymään
     */
    @FXML
    private Button poistaAsiakas;
    /**
     * ListView, jossa näkyy käyttäjän tekemien varauksien päivämäärät
     */
    @FXML
    private ListView lwPvm;
    /**
     * Listview, jossa näkyy käyttäjän varaamat toimitilat
     */
    @FXML
    private ListView lwToimitila;
    /**
     * AnchorPane,joka on käyttöliittymän pohjapaneeli
     */
    @FXML
    private AnchorPane alkuNakyma;
    /**
     * Ohjaimen poistumispainike, jonka avulla poistutaan ohjelmasta
     */
    @FXML
    private Button poistumisPainike;
    /**
     * Painnike, jolla voidaan kirjautua sisään
     */
    @FXML
    private Button kirjautumisPainike;
    /**
     * Passwordfield salasanalle
     */
    @FXML
    public PasswordField pfSalasana;
    /**
     * TextField käyttäjälle
     */
    @FXML
    public TextField tfKayttaja;

    /**
     * Textfield, johon syötetään uuden käyttäjän nimi
     */
    @FXML
    public TextField tfNimi;
    /**
     * Textfield, johon syötetään uuden käyttäjän osoite
     */
    @FXML
    public TextField tfOsoite;
    /**
     * Textfield, johon syötetään uuden käyttäjän sähköposti
     */
    @FXML
    public TextField tfEmail;
    /**
     * Textfield, johon syötetään uuden käyttäjän puhelinnumero
     */
    @FXML
    public TextField tfPuhelin;
    /**
     * Textfield, johon syötetään uuden käyttäjän postinumero
     */
    @FXML
    public TextField tfPostiNro;
    /**
     * Textfield, johon syötetään uuden käyttäjän postitoimipaikka
     */
    @FXML
    public TextField tfPostitoimipaikka;
    /**
     * Textfield, johon syötetään uuden käyttäjän salasana
     */
    @FXML
    public PasswordField pfPassword;

    /**
     * Uusi-käyttäjä ikkunassa olevan peruuta napin toiminnallisuus, joka johtaa ohjain näkymään
     */
    @FXML
    private Button peruuta;

    /**
     * Valitaan päivämäärä, jolloin varataan toimitila
     */
    @FXML
    public DatePicker kalenteri;
    /**
     * Painike, jolla varataan tila
     */
    @FXML
    public Button varaa;

    /**
     * Varaus näkymän kirjaudu-ulos nappi, joka johtaa ohjain näkymään
     */
    @FXML
    private Button varausUlos;

    /**
     * Palvelut näkymän nappi siirry, joka johtaa lasku näkymään
     */
    @FXML
    private Button siirry;
    /**
     * Lasku näkymän kirjaudu ulos nappula, joka johtaa takaisin Ohjain näkymään
     */
    @FXML
    private Button ulosLasku;
    /**
     * lasku näkymän Luo uusi varaus napin toiminnallisuudet, joka johtaa takaisin varaus näkymään
     */
    @FXML
    private Button laskuUusiVaraus;
    /**
     * Painike, jolla siirrytään asiakastieto-näkymään
     */
    @FXML
    private Button siirryAsiakasTietoihin;

    /**
     * Lasku näkymän – palaa palveluihin napin toiminnallisuudet, joka johtaa palvelut näkymään
     */
    @FXML
    private Button palveluihinPalaaminen;
    /**
     * Paperilaskulle painike
     */
    @FXML
    private Button paperiLasku;
    /**
     * Painike, joka palauttaa alkynäkymään
     */
    @FXML
    private Button palaaAlkuNayttoon;
    /**
     * Painike sähköpostilaskulle
     */
    @FXML
    private Button sahkoPostiLasku;
    /**
     * Painike, joka palauttaa takaisin varaukseen
     */
    @FXML
    private Button paluuVaraukseen;
    /**
     * Painike, jolla päästään tarkistelemaan varauksia
     */
    @FXML
    private Button varauksenTarkistus;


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
    }

    /**
     * Alustaa asiakkaan tiedot ListViewiin
     */
    public void initializeListView() {
        int tokeni = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());
        ObservableList<String> asiakkaanTiedot = Tietokanta.haeAsiakkaat(tokeni);
        asiakasTiedot.setItems(asiakkaanTiedot);
        // asiakasTiedot.setItems(asiakkaat);
    }

    /**
     * Alustaa asiakkaan tilanvarauspäivämäärän ListViewiin
     */
    public void initializepvmListView() {
         int PVMtoken = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());
            ObservableList<String> varauspvm = Tietokanta.haeVarausPvm(PVMtoken);
            lwPvm.setItems(varauspvm);
        System.out.println(varauspvm + "varauspvm");
        }

    /**
     * Alustaa asiaakkaan varatut tilat ListViewiin
     */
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



    /**
     * Alustaa valittavat toimitilat ChoiceBoxiin
     */
    public void initializeChoiceBox() {
        Tietokanta.lataaToimitilat(choiceBox);
        System.out.println("Haetaan tietokannasta toimitiloja...");
    }

    /**
     * Tulostaa laskun tiedot lasku-näymään
     */
    public void tiedotLaskuun() {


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

    /**
     * Alustaa laskun tiedot TextAreaan
     */
    public void initializeTextArea () {
            tiedotLaskuun();
        }

    /**
     * Metodi, joka alustaa käyttöliittymän komponentteja
     */
    @FXML
        public void initialize () {
            initializeChoiceBox();
            initializeTextArea();
            initializeListView();
            initializepvmListView();
            initializevarausListView();
        }



    /**
     *
     * @param event1 event, joka käynnistää näkymän vaihdon nappia painaessa.
     * @throws IOException jos FXML-tiedostoa ei voi ladata
     */
    @FXML
    private void sceneVaihto(ActionEvent event1) throws IOException {

        Stage stage = (Stage) ((Node) event1.getSource()).getScene().getWindow();


        Scene uusiKayttajaScene = new Scene(FXMLLoader.load(getClass().getResource("UusiKayttaja.fxml")), 1280, 720);

        stage.setScene(uusiKayttajaScene);


        stage.setTitle("Uusikäyttäjä");
        stage.setResizable(false);
        stage.show();
    }


    /**
     *
     * @param event1 event, joka sulkee ohjelman
     */
    public void poistuminen(ActionEvent event1) {
        Platform.exit();
    }

    /**
     * Näyttää virheilmoituksen käyttäjälle
     * @param otsikko Virheilmoituksen otsikko
     * @param viesti Virheilmoituksen viesti
     */
    public static void virheIkkuna(String otsikko, String viesti) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Virhe: " + otsikko);
        alert.setHeaderText(null);
        alert.setContentText(viesti);
        alert.showAndWait();
    }


    /**
     *
     * @param event2 event, jolla kirjaudutaan sisään, sekä vaihtaa näkymän varaus-näkymään
     * @throws IOException jos FXML-tiedostoa ei voi ladata
     */
    public void kirjautuminen(ActionEvent event2) throws IOException {
        String kayttaja = tfKayttaja.getText();
        String salasana = pfSalasana.getText();



        boolean kirjautuminenOnnistui = Tietokanta.kirjauduSisaan(kayttaja, salasana);

        if (kirjautuminenOnnistui) {

            int KirjautunutID = Tietokanta.haeAsiakkaanID(kayttaja);
            setKirjautunutID(kirjautunutID);

            int updatedID = Tietokanta.haeAsiakkaanID(kayttaja);
            setKirjautunutID(updatedID);

            TiedostoonKirjoitus.tiedostoonKirjoitus(String.valueOf(updatedID));


            System.out.println("Kirjautunut ID: " + updatedID);


            Stage stageVaraus = (Stage) ((Node) event2.getSource()).getScene().getWindow();
            Scene varausNakyma = new Scene(FXMLLoader.load(getClass().getResource("Varaus.fxml")), 1280, 720);

            stageVaraus.setScene(varausNakyma);
            stageVaraus.setTitle("Varaus");
            stageVaraus.setResizable(false);
            stageVaraus.show();
        } else {

            SovellusUI.virheIkkuna("Virhe", "Kirjautuminen epäonnistui. Tarkista käyttäjänimi ja salasana.");
        }
    }


    /**
     * Luokäyttäjä-painikkeen toiminta
     * @param eventJoo event, jolla luodaan käyttäjä, sekä vaihtaa näkymän alkunäkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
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

    /**
     * Peruuta-painikkeen toiminta
     * @param event4 event, jolla mennään takaisin ohjainnääkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void peruuttaminen(ActionEvent event4) throws IOException {


        Stage stage1 = (Stage) ((Node) event4.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);

        stage1.setScene(ohjainNakyma);


        stage1.setTitle("Vuokratoimistot Oy");
        stage1.setResizable(false);
        stage1.show();
    }


    /**
     * Asetetaan kirjautunutID käyttäjälle
     * @param kirjautunutID
     */
    private void setKirjautunutID(int kirjautunutID) {
        this.kirjautunutID = kirjautunutID;
        System.out.println("testi" + kirjautunutID);
    }


    /**
     * Varaatoimitila-napin toiminta
     * @param eventVaraa event, jolla varataan toimitila, sekä tallennetaan varaus tietokantaan
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void varaaToimitilaNappi(ActionEvent eventVaraa) throws IOException {


        Integer toimipisteenId = Tietokanta.haeToimipisteet(String.valueOf(choiceBox.getValue()));
        Tietokanta.haeToimipisteet(choiceBox.getValue());

        int haku = Integer.parseInt(TiedostoonKirjoitus.tiedostostaLukeminen());

        System.out.println("Varaajan id:" + kirjautunutID);

        Tietokanta.lisaaVaraus(Date.valueOf(kalenteri.getValue()), haku, toimipisteenId);

        Stage stage4 = (Stage) ((Node) eventVaraa.getSource()).getScene().getWindow();
        Scene toimiTilaNakyma = new Scene(FXMLLoader.load(getClass().getResource("Palvelut.fxml")), 1280, 720);

        stage4.setScene(toimiTilaNakyma);

        stage4.setTitle("Vuokratoimistot Oy");
        stage4.setResizable(false);
        stage4.show();

    }

    /**
     * Varaus-näkymän-uloskirjautumisnapin toiminta
     * @param event5 event, joka vaihtaa näkymää alkunäkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void varauksenUlos(ActionEvent event5) throws IOException {
        Stage stage1 = (Stage) ((Node) event5.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        stage1.setScene(ohjainNakyma);

        stage1.setTitle("Vuokratoimistot Oy");
        stage1.setResizable(false);
        stage1.show();
    }

    public void laskuUusiVaraus(ActionEvent event6) throws IOException {
        Stage stage2 = (Stage) ((Node) event6.getSource()).getScene().getWindow();
        Scene varausNakyma = new Scene(FXMLLoader.load(getClass().getResource("Varaus.fxml")), 1280, 720);

        stage2.setScene(varausNakyma);

        stage2.setTitle("Varaus");
        stage2.setResizable(false);
        stage2.show();

    }

    /**
     * Palveuilin palaus-napin toiminta
     * @param event7 event, joka alauttaa näkymän takaisin palveluihin Lasku-näkymästä
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void palveluihinPalaaminen(ActionEvent event7) throws IOException {
        Stage stage3 = (Stage) ((Node) event7.getSource()).getScene().getWindow();
        Scene palvelutNakyma = new Scene(FXMLLoader.load(getClass().getResource("Palvelut.fxml")), 1280, 720);
        stage3.setScene(palvelutNakyma);

        stage3.setTitle("Palvelut");
        stage3.setResizable(false);
        stage3.show();
    }

    /**
     * Lasku-näkymän kirjaudu-ulos-painikkeen toiminta
     * @param event8 event, joka vaihtaa näkymän
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void ulosLasku(ActionEvent event8) throws IOException {
        Stage stage1 = (Stage) ((Node) event8.getSource()).getScene().getWindow();
        Scene ohjainNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);

        stage1.setScene(ohjainNakyma);

        stage1.setTitle("Vuokratoimistot Oy");
        stage1.setResizable(false);
        stage1.show();
    }

    /**
     * Siirry-laskuun napin toiminta
     * Kirjaa valitut palvelut ylös
     * @param event9 event, joka vaihtaa palvelunäkymästä laskunäkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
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
        stage4.setScene(laskuNakyma);

        stage4.setTitle("Lasku");
        stage4.setResizable(false);
        stage4.show();
    }

    /**
     * Asiakastiedot-painikkeen toiminta
     * @param event9 event, joka vaihtaa näkymän varausnäkymästä asiakastieto-näkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void siirryAsiakas(ActionEvent event9) throws IOException {

        Stage stage5 = (Stage) ((Node) event9.getSource()).getScene().getWindow();
        Scene tietoNakyma = new Scene(FXMLLoader.load(getClass().getResource("Asiakastiedot.fxml")), 1280, 720);
        stage5.setScene(tietoNakyma);

        stage5.setTitle("Lasku");
        stage5.setResizable(false);
        stage5.show();
    }

    /**
     *
     * @param event9 event, joka vaihtaa takaisin alkunäkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void palaAlkuun(ActionEvent event9) throws IOException {

            Stage stage5 = (Stage) ((Node) event9.getSource()).getScene().getWindow();
            Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);

            stage5.setScene(alkuNakyma);

            stage5.setTitle("Lasku");
            stage5.setResizable(false);
            stage5.show();
        }
    /**
     *
     * @param event9 event, joka tekee pop-up-ilmoituksen
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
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
            popupStage.showAndWait();
        }

    /**
     *
     * @param event10 event, joka tekee popup-ilmoituksen
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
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
            popupStage.showAndWait();
        }

    /**
     * Poista asiakas-painikkeen toiminta
     * @param event11 event, joka palauttaa näkymän alkunäkymään, sekä poistaa asiakkaan tietokannasta
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void asiakkaanPoisto(ActionEvent event11) throws IOException {

            int poistettavaID = Integer.valueOf(TiedostoonKirjoitus.tiedostostaLukeminen());
    Tietokanta.poistaKayttaja(poistettavaID);
    Stage stage7 = (Stage) ((Node) event11.getSource()).getScene().getWindow();
    Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        stage7.setScene(alkuNakyma);

        stage7.setTitle("Lasku");
    stage7.setResizable(false);
    stage7.show();
}
    /**
     *
     * @param event11 event, joka vaihtaa näkymää takaisin Varaus-näkymään
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void paluuVaraus(ActionEvent event11) throws IOException {

        int poistettavaID = Integer.valueOf(TiedostoonKirjoitus.tiedostostaLukeminen());
        Stage stage7 = (Stage) ((Node) event11.getSource()).getScene().getWindow();
        Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("Ohjain.fxml")), 1280, 720);
        stage7.setScene(alkuNakyma);

        stage7.setTitle("Vuokratoimistot Oy");
        stage7.setResizable(false);
        stage7.show();

    }

    /**
     *
     * @param event11 event, joka vaihtaa varausnäkymän näkymään, jossa on käyttäjän tekemät varaukset
     * @throws IOException Exception, jos tapahtuu virhe FXML:ää ladatessa
     */
    public void varaustenTarkistus(ActionEvent event11) throws IOException {

        int poistettavaID = Integer.valueOf(TiedostoonKirjoitus.tiedostostaLukeminen());
        Stage stage7 = (Stage) ((Node) event11.getSource()).getScene().getWindow();
        Scene alkuNakyma = new Scene(FXMLLoader.load(getClass().getResource("AsiakkaanVaraukset.fxml")), 1280, 720);
        stage7.setScene(alkuNakyma);

        stage7.setTitle("Asiakkaan varaukset");
        stage7.setResizable(false);
        stage7.show();

    }

}






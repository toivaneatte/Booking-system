package com.example.ohtuprojektiuus;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ChoiceBox;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Tietokanta extends Asiakas {
    public Tietokanta(int asiakasID, String nimi, String osoite, String email, String puhelinNro, String postinro, String postitoimipaikka, String password) {
        super();
    }

    /**
     * Asiakkaan tietoja.
     *
     * @param nimi             asiakkaan nimi
     * @param osoite           asiakkaan osoite
     * @param email            asiakkaan sähköposti
     * @param puhelin_nro      asiakkaan puhelinnro
     * @param postinro         asiakkaan postinro
     * @param postitoimipaikka asiakkaan posti toimipaikka.
     * @param password         Asiakkaan salasana
     */
    public static void lisaaAsiakas(String nimi, String osoite, String email, String puhelin_nro,
                                    String postinro, String postitoimipaikka, String password) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely asiakkaan lisäämiseksi
        String sql = "INSERT INTO asiakas (nimi, osoite, email, puhelin_nro, postinro, postitoimipaikka, password)" +
                " VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setString(1, nimi);
            valmisteltuLause.setString(2, osoite);
            valmisteltuLause.setString(3, email);
            valmisteltuLause.setString(4, puhelin_nro);
            valmisteltuLause.setString(5, postinro);
            valmisteltuLause.setString(6, postitoimipaikka);
            valmisteltuLause.setString(7, password);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("asiakas lisätty onnistuneesti.");

        } catch (SQLException e) {
            // Voit täällä lisätä enemmän tietoa virheistä
            System.out.println("Tietokantavirhe: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Tällä pystytään katsomaan tietokantaan lisätyt asiakkaat, niin ettei tarvitse pomppia
     * MYSQL ja intellij välillä.
     *
     * @return
     */

    public static ObservableList<String> haeAsiakkaat(int tokeni) {
        ArrayList<String> asiakasTiedot = new ArrayList<>();

        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely asiakkaan tietojen hakemiseksi asiakas_ID:n perusteella
        String sql = "SELECT * FROM asiakas WHERE asiakas_ID = ?";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametri kyselyyn
            valmisteltuLause.setInt(1, tokeni);

            // Suoritetaan kysely ja käsitellään tulokset
            try (ResultSet tulos = valmisteltuLause.executeQuery()) {
                if (tulos.next()) {
                    asiakasTiedot.add(tulos.getString("nimi"));
                    asiakasTiedot.add(tulos.getString("osoite"));
                    asiakasTiedot.add(tulos.getString("email"));
                    asiakasTiedot.add(tulos.getString("puhelin_nro"));
                    asiakasTiedot.add(tulos.getString("postinro"));
                    asiakasTiedot.add(tulos.getString("postitoimipaikka"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        // Muutetaan ArrayList ObservableList-tyyppiseksi ja palautetaan se
        ObservableList<String> observableAsiakasTiedot = FXCollections.observableArrayList(asiakasTiedot);
        return observableAsiakasTiedot; // Palautetaan asiakastiedot observable-listana
    }





//    public static List<String> haeAsiakkaat(int asiakasID) {
//        List<String> asiakasTiedot = new ArrayList<>();
//
//        // Tietokannan tiedot
//        String url = "jdbc:mysql://localhost:3306/ohtu";
//        String käyttäjä = "root";
//        String salasana = "nukahelmi";
//
//        // SQL-kysely asiakkaan tietojen hakemiseksi asiakas_ID:n perusteella
//        String sql = "SELECT * FROM asiakas WHERE asiakas_ID = ?";
//
//        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
//             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {
//
//            // Asetetaan parametri kyselyyn
//            valmisteltuLause.setInt(1, asiakasID);
//
//            // Suoritetaan kysely ja käsitellään tulokset
//            try (ResultSet tulos = valmisteltuLause.executeQuery()) {
//                if (tulos.next()) {
//                    asiakasTiedot.add(tulos.getString("nimi"));
//                    asiakasTiedot.add(tulos.getString("osoite"));
//                    asiakasTiedot.add(tulos.getString("email"));
//                    asiakasTiedot.add(tulos.getString("puhelin_nro"));
//                    asiakasTiedot.add(tulos.getString("postinro"));
//                    asiakasTiedot.add(tulos.getString("postitoimipaikka"));
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println("Tietokantavirhe: " + e.getMessage());
//        }
//        ObservableList<Asiakas> observableAsiakkaat = FXCollections.observableArrayList(asiakasTiedot);
//        return asiakasTiedot; // Palautetaan asiakastiedot listana
//    }



//    public static ObservableList<Asiakas> haeAsiakkaat(String token) {
//        ObservableList<Asiakas> asiakkaat = FXCollections.observableArrayList();
//
//        // Tietokannan tiedot
//        String url = "jdbc:mysql://localhost:3306/ohtu";
//        String käyttäjä = "root";
//        String salasana = "nukahelmi";
//
//        // SQL-kysely asiakkaiden hakemiseksi
//        String sql = "SELECT * FROM asiakas where asiakas_id = ?";
//
//        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
//             Statement lause = yhteys.createStatement();
//             ResultSet tulos = lause.executeQuery(sql)) {
//
//            // Käydään läpi jokainen asiakas ja lisätään tiedot listaan
//            while (tulos.next()) {
//                int asiakasID = tulos.getInt("asiakas_ID");
//                String nimi = tulos.getString("nimi");
//                String osoite = tulos.getString("osoite");
//                String email = tulos.getString("email");
//                String puhelin_nro = tulos.getString("puhelin_nro");
//                String postinro = tulos.getString("postinro");
//                String postitoimipaikka = tulos.getString("postitoimipaikka");
//                String password = tulos.getString("password");
//
//                // Luodaan uusi Asiakas-olio ja lisätään se listaan
//                Tietokanta asiakas = new Tietokanta(asiakasID, nimi, osoite, email, puhelin_nro, postinro, postitoimipaikka, password);
//                asiakkaat.add(asiakas);
//            }
//
//        } catch (SQLException e) {
//            System.out.println("Tietokantavirhe: " + e.getMessage());
//        }
//        return asiakkaat; // Palautetaan asiakaslista
//    }


    //Poistetaan kayttaja

    public static Integer poistaKayttaja(Integer tunnus) {
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";
        String sql1 = "DELETE FROM varaus WHERE asiakas_ID = ?;";
        String sql2 = "DELETE FROM asiakas WHERE asiakas_ID = ?";
        int a = 0;
        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement pst = yhteys.prepareStatement(sql1)) {

            pst.setInt(1,(tunnus));
            a = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement pst = yhteys.prepareStatement(sql2)) {

            pst.setInt(1,(tunnus));
            a = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
        return a;
    }



    //hae asiakkaan ID
    public static int haeAsiakkaanID(String nimi) {
        int asiakasID = 0;

        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely asiakkaan ID:n hakemiseksi käyttäjänimen perusteella
        String sql = "SELECT asiakas_ID FROM Asiakas WHERE nimi = ?";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametri kyselyyn
            valmisteltuLause.setString(1, nimi);

            // Suoritetaan kysely ja käsitellään tulokset
            try (ResultSet tulos = valmisteltuLause.executeQuery()) {
                if (tulos.next()) {
                    asiakasID = tulos.getInt("asiakas_ID");
                }
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        return asiakasID;
    }

    //kirjaudu sisäänmetodi

    public static boolean kirjauduSisaan(String nimi, String password) {
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";


        String sql = "SELECT * FROM asiakas WHERE nimi = ? AND password = ?";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement lause = yhteys.prepareStatement(sql)) {

            lause.setString(1, nimi);
            lause.setString(2, password);

            ResultSet result = lause.executeQuery();

            // Jos tulosjoukossa ei ole rivejä, käyttäjää ei löytynyt
            if (!result.next()) {
                return false;
            }

            // Tarkistetaan salasana vastaavalle käyttäjänimelle
            String dbPassword = result.getString("password");
            if (!dbPassword.equals(password)) {
                return false;
            }

            // Kirjautuminen onnistui
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Kirjautuminen epäonnistui virheen vuoksi
        }
    }


    /**
     * Varauksen tiedot
     *
     * @param varattu_pvm       Varauksen pvm
     * @param asiakas_ID        Asiakkaan ID joka teki varauksen
     * @param toimipiste_ID     Toimipiste joka varataan.
     */
    public static void lisaaVaraus(Date varattu_pvm, int asiakas_ID, int toimipiste_ID) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";


        // SQL-kysely varauksen lisäämiseksi
        String sql = "INSERT INTO Varaus (varattu_pvm, asiakas_ID, toimipiste_ID) VALUES (?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setDate(1, varattu_pvm);
            valmisteltuLause.setInt(2, asiakas_ID);
            valmisteltuLause.setInt(3, toimipiste_ID);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("Varaus lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    // Metodi varauksen hakemiseksi tietokannasta
    public static void haeVaraus(int varaus_ID) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely varauksen hakemiseksi
        String sql = "SELECT * FROM Varaus WHERE varaus_ID = ?";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametri kyselyyn
            valmisteltuLause.setInt(1, varaus_ID);

            // Suoritetaan kysely ja saadaan tulosjoukko
            ResultSet tulosjoukko = valmisteltuLause.executeQuery();

            // Käsitellään tulosjoukko
            if (tulosjoukko.next()) {
                int asiakas_ID = tulosjoukko.getInt("asiakas_ID");
                int lasku_ID = tulosjoukko.getInt("lasku_ID");
                int toimipiste_ID = tulosjoukko.getInt("toimipiste_ID");
                Date varattu_pvm = tulosjoukko.getDate("varattu_pvm");
                Date varattu_loppu_pvm = tulosjoukko.getDate("varattu_loppu_pvm");

                // Tulostetaan varauksen tiedot
                System.out.println("Varauksen ID: " + varaus_ID);
                System.out.println("Asiakas ID: " + asiakas_ID);
                System.out.println("Lasku ID: " + lasku_ID);
                System.out.println("Toimipiste ID: " + toimipiste_ID);
                System.out.println("Varattu päivämäärä: " + varattu_pvm);
                System.out.println("Varauksen loppupäivämäärä: " + varattu_loppu_pvm);
            } else {
                System.out.println("Varausta ei löytynyt annetulla ID:llä.");
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }
    // Metodi toimipisteen lisäämiseksi
    public static void lisaaToimipiste(String[] nimet, String[] osoitteet, String[] postinrot, String[] postitoimipaikat, String[] puhelinNumerot) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely toimipisteen lisäämiseksi
        String sql = "INSERT INTO Toimipiste (nimi, osoite, postinro, postitoimipaikka, puhelin) VALUES (?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Käydään läpi jokainen annettu toimipiste
            for (int i = 0; i < nimet.length; i++) {
                // Asetetaan parametrit kyselyyn
                valmisteltuLause.setString(1, nimet[i]);
                valmisteltuLause.setString(2, osoitteet[i]);
                valmisteltuLause.setString(3, postinrot[i]);
                valmisteltuLause.setString(4, postitoimipaikat[i]);
                valmisteltuLause.setString(5, puhelinNumerot[i]);

                // Suoritetaan kysely
                valmisteltuLause.executeUpdate();
            }

            System.out.println("Toimipisteet lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    // Metodi toimipisteiden hakemiseksi
    public static Integer haeToimipisteet(String nimi) {
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        String sql = "SELECT toimipiste_ID FROM toimipiste WHERE nimi = ?";
        Integer toimipisteenId = null;

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement pst = yhteys.prepareStatement(sql)) {

            pst.setString(1, nimi);

            try (ResultSet tulokset = pst.executeQuery()) {
                if (tulokset.next()) {
                    toimipisteenId = tulokset.getInt("toimipiste_ID");
                }
            }
        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        return toimipisteenId;
    }


    // Lataa toimitilat tietokannasta choice boxiin
    public static void lataaToimitilat(ChoiceBox<String> choiceBox) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // Tehdään SQL-kysely toimitilojen hakemiseksi
        String sql = "SELECT nimi FROM toimipiste";

        try (Connection connection = DriverManager.getConnection(url, käyttäjä, salasana);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                String option = resultSet.getString("nimi");
                choiceBox.getItems().add(option);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

     // Metodi lataa kaikki toimipisteet tietokannasta ja lisää ne ListView:iin
//    public static void lataaToimipisteet(ListView<String> listView) {
//        // Tietokannan tiedot
//        String url = "jdbc:mysql://localhost:3306/ohtu";
//        String käyttäjä = "root";
//        String salasana = "nukahelmi";
//
//        // Tehdään SQL-kysely toimitilojen hakemiseksi
//        String sql = "SELECT nimi FROM Toimipiste";
//
//        try (Connection connection = DriverManager.getConnection(url, käyttäjä, salasana);
//             Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery(sql)) {
//
//            // Lisätään toimipisteet ListView:iin
//            while (resultSet.next()) {
//                String toimipisteNimi = resultSet.getString("nimi");
//                listView.getItems().add(toimipisteNimi);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
        // Metodi palvelun lisäämiseksi tietokantaan
    public static void lisaaPalvelu(String nimi, String tyyppi, String kuvaus, double hinta, double alv, int toimipiste_ID) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely palvelun lisäämiseksi
        String sql = "INSERT INTO Palvelu (nimi, tyyppi, kuvaus, hinta, alv, toimipiste_ID) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setString(1, nimi);
            valmisteltuLause.setString(2, tyyppi);
            valmisteltuLause.setString(3, kuvaus);
            valmisteltuLause.setDouble(4, hinta);
            valmisteltuLause.setDouble(5, alv);
            valmisteltuLause.setInt(6, toimipiste_ID);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("Palvelu lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    // Metodi kaikkien palveluiden hakemiseksi tietokannasta
    public static List<List<String>> haeKaikkiPalvelut() {
        List<List<String>> kaikkiPalvelut = new ArrayList<>();

        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely kaikkien palveluiden hakemiseksi
        String sql = "SELECT * FROM Palvelu";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             Statement lause = yhteys.createStatement();
             ResultSet tulos = lause.executeQuery(sql)) {

            // Käydään läpi kaikki palvelut ja lisätään ne listaan
            while (tulos.next()) {
                List<String> palvelunTiedot = new ArrayList<>();
                palvelunTiedot.add("Palvelu ID: " + tulos.getInt("palvelu_ID"));
                palvelunTiedot.add("Nimi: " + tulos.getString("nimi"));
                palvelunTiedot.add("Tyyppi: " + tulos.getString("tyyppi"));
                palvelunTiedot.add("Kuvaus: " + tulos.getString("kuvaus"));
                palvelunTiedot.add("Hinta: " + tulos.getDouble("hinta"));
                palvelunTiedot.add("ALV: " + tulos.getDouble("alv"));
                palvelunTiedot.add("Toimipiste ID: " + tulos.getInt("toimipiste_ID"));
                kaikkiPalvelut.add(palvelunTiedot);
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        return kaikkiPalvelut;
    }

    /**
     * Laskun lisäys tietokantaan
     *
     * @param alv              arvolisävero
     * @param nimi             asiakkaan/laskun nimi
     * @param osoite           minne lasku on osoitettu
     * @param postinro         asiakkaan postinro
     * @param postitoimipaikka asiakkaan postitoimipaikka
     * @param summa            laskun lopullinen summa
     */
    public static void lisaaLasku(int alv, int asiakas_ID, String nimi, String osoite, String postinro, String postitoimipaikka, double summa) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely laskun lisäämiseksi
        String sql = "INSERT INTO Lasku (alv, asiakas_ID, nimi, osoite, postinro, postitoimipaikka, summa)" +
                " VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setInt(1, alv);
            valmisteltuLause.setInt(2, asiakas_ID);
            valmisteltuLause.setString(3, nimi);
            valmisteltuLause.setString(4, osoite);
            valmisteltuLause.setString(5, postinro);
            valmisteltuLause.setString(6, postitoimipaikka);
            valmisteltuLause.setDouble(7, summa);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();

            // Haetaan generoitu ID
            ResultSet generatedKeys = valmisteltuLause.getGeneratedKeys();
            if (generatedKeys.next()) {
                int laskuID = generatedKeys.getInt(1);
                System.out.println("Lasku lisätty onnistuneesti. Laskun ID: " + laskuID);
            } else {
                System.out.println("Laskun lisäys epäonnistui, ei palautettu ID:tä.");
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    /**
     * @param laskuID
     */
    // Metodi laskujen hakemiseksi tietystä asiakkaasta
    public static List<String> haeLasku(int laskuID) {
        List<String> laskunTiedot = new ArrayList<>();

        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelminukahelmi";

        // SQL-kysely laskun hakemiseksi
        String sql = "SELECT * FROM Lasku WHERE lasku_ID = ?";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametri kyselyyn
            valmisteltuLause.setInt(1, laskuID);

            // Suoritetaan kysely ja käsitellään tulokset
            ResultSet tulos = valmisteltuLause.executeQuery();
            if (tulos.next()) {
                laskunTiedot.add("Lasku ID: " + tulos.getInt("lasku_ID"));
                laskunTiedot.add("ALV: " + tulos.getInt("alv"));
                laskunTiedot.add("Asiakas ID: " + tulos.getInt("asiakas_ID"));
                laskunTiedot.add("Nimi: " + tulos.getString("nimi"));
                laskunTiedot.add("Osoite: " + tulos.getString("osoite"));
                laskunTiedot.add("Postinumero: " + tulos.getString("postinro"));
                laskunTiedot.add("Postitoimipaikka: " + tulos.getString("postitoimipaikka"));
                laskunTiedot.add("Summa: " + tulos.getDouble("summa"));
                System.out.println("lasku löytyi!" + laskunTiedot);
            } else {
                System.out.println("Laskua ei löytynyt annetulla ID:llä.");
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        return laskunTiedot;
    }

    // Haetaan asiakasID käyttäjätunnuksen ja salasanan perusteella

    public static ObservableList<String> haeVarausPvm(int tokeni) {
        ArrayList<String> varausPaivat = new ArrayList<>();

        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "nukahelmi";

        // SQL-kysely asiakkaan tietojen hakemiseksi asiakas_ID:n perusteella
        String sql = "SELECT * FROM varaus WHERE asiakas_id = ?;";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            valmisteltuLause.setInt(1, tokeni);

            try (ResultSet tulos = valmisteltuLause.executeQuery()) {
                while (tulos.next()) {
                    varausPaivat.add(tulos.getString("varattu_pvm"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }

        ObservableList<String> observableVarausPaivat = FXCollections.observableArrayList(varausPaivat);
        return observableVarausPaivat;
    }



public static ObservableList<String> haeVarausToimitila(int tokeni) {
    ArrayList<String> varausTilat = new ArrayList<>();

    // Tietokannan tiedot
    String url = "jdbc:mysql://localhost:3306/ohtu";
    String käyttäjä = "root";
    String salasana = "nukahelmi";

    // SQL-kysely asiakkaan tietojen hakemiseksi asiakas_ID:n perusteella
    String sql = "SELECT * FROM varaus WHERE asiakas_id = ?;";

    try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
         PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

        valmisteltuLause.setInt(1, tokeni);

        try (ResultSet tulos = valmisteltuLause.executeQuery()) {
            while (tulos.next()) {
                varausTilat.add(tulos.getString("toimipiste_ID"));
            }
        }

    } catch (SQLException e) {
        System.out.println("Tietokantavirhe: " + e.getMessage());
    }

    ObservableList<String> observableVarausTilat = FXCollections.observableArrayList(varausTilat);
    return observableVarausTilat;
}



    public static void main(String[] args) {
//        Tietokanta asiakasLisays = new Tietokanta();
//        Tietokanta asiakasHaku = new Tietokanta();
//        Tietokanta.lisaaAsiakas("Janne", "Hämeenkatu 20", "janne@gmail.fi",
//                "404135336", "33100", "Tampere", "jeejeee");
//        haeAsiakkaat();


//        String[] nimet = {"Tiedepuisto 1A3", "Tiedepuisto 1A4", "Tiedepuisto 2A6", "Tiedepuisto 2A8", "Merimiehenkatu A6", "Sepänkatu B4"};
//        String[] osoitteet = {"Länsikatu 15", "Länsikatu 15", "Länsikatu 15", "Länsikatu 15", "Merimiehenkatu 6", "Sepänkatu 4"};
//        String[] postinrot = {"80110", "80110", "80110", "80110", "80110", "80110"};
//        String[] postitoimipaikat = {"Joensuu", "Joensuu", "Joensuu", "Joensuu", "Joensuu", "Joensuu"};
//        String[] puhelinNumerot = {"123456789", "987654321", "456123789", "321654987", "159753246", "654987321"};
//        lisaaToimipiste(nimet, osoitteet, postinrot, postitoimipaikat, puhelinNumerot);
//        haeToimipisteet();


//        lisaaPalvelu("Siivous", "Siivouspalvelu", "Toimistotilojen siivous", 45.0, 24.0, 6);
//        lisaaPalvelu("Kokoustila", "Tilavuokraus", "Kokoustila", 100.0, 24.0, 6);
//        lisaaPalvelu("Taukotila", "Tilavuokraus", "Taukotila", 30.0, 24.0, 6);
//        lisaaPalvelu("Suihkutila", "Tilavuokraus", "Suihku mahdollisuus", 20.0, 24.0, 6);
//        lisaaPalvelu("Esteetön kulku", "Palvelu", "Esteetön kulku", 0.0, 0.0, 6);
//        lisaaPalvelu("Pysäköinti", "Palvelu", "Pysäköinti mahdollisuus", 10.0, 24.0, 6);
//        lisaaPalvelu("Catering", "Ruokapalvelu", "Catering", 5 * 20, 24.0, 6);
//        List<List<String>> palvelut = haeKaikkiPalvelut();
//        for (List<String> palvelu : palvelut) {
//            for (String tieto : palvelu) {
//                System.out.println(tieto);
//            }
//            System.out.println();
//        }


//        int asiakas_ID = 1;
//        int alv = 24;
//        String nimi = "Toimitilavaraus lasku";
//        String osoite = "Länsikatu 15";
//        String postinro = "80110";
//        String postitoimipaikka = "Joensuu";
//        double summa = 150.50;
//        lisaaLasku(alv,asiakas_ID, nimi, osoite, postinro, postitoimipaikka, summa);
//        haeLasku(1);


//        Date varattu_pvm = new Date(System.currentTimeMillis());
//        Date varattu_loppu_pvm = new Date(System.currentTimeMillis());
//        int asiakas_ID = 1; // Asiakkaan ID
//        int lasku_ID = 1; // Laskun ID
//        int toimipiste_ID = 1; // Toimipisteen ID
//        lisaaVaraus(varattu_pvm, varattu_loppu_pvm, asiakas_ID, lasku_ID, toimipiste_ID);
//        haeVaraus(1);




    }
}

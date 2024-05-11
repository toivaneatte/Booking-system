package com.example.ohtuprojektiuus;

import java.sql.*;
import java.time.LocalDate;

public class Tietokanta {
    /**
     * Asiakkaan tietoja.
     *
     * @param asiakas_ID       asiakkaan ID
     * @param nimi             asiakkaan nimi
     * @param osoite           asiakkaan osoite
     * @param email            asiakkaan sähköposti
     * @param puhelin_nro      asiakkaan puhelinnro
     * @param postinro         asiakkaan postinro
     * @param postitoimipaikka asiakkaan posti toimipaikka.
     * @param password         Asiakkaan salasana
     */
    public static void lisaaAsiakas(int asiakas_ID, String nimi, String osoite, String email, int puhelin_nro,
                                    int postinro, String postitoimipaikka, String password) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "Moimoi1212";

        // SQL-kysely asiakkaan lisäämiseksi
        String sql = "INSERT INTO asiakas (asiakas_ID, nimi, osoite, email, puhelin_nro, postinro, postitoimipaikka, password)" +
                " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setInt(1, asiakas_ID);
            valmisteltuLause.setString(2, nimi);
            valmisteltuLause.setString(3, osoite);
            valmisteltuLause.setString(4, email);
            valmisteltuLause.setInt(5, puhelin_nro);
            valmisteltuLause.setInt(6, postinro);
            valmisteltuLause.setString(7, postitoimipaikka);
            valmisteltuLause.setString(8, password);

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
     * Laskun lisäys tietokantaan
     *
     * @param lasku_ID         laskun id
     * @param alv              arvolisävero
     * @param asiakas_ID       asiakkaan id
     * @param nimi             asiakkaan/laskun nimi
     * @param osoite           minne lasku on osoitettu
     * @param postinro         asiakkaan postinro
     * @param postitoimipaikka asiakkaan postitoimipaikka
     * @param summa            laskun lopullinen summa
     */
    public static void lisaaLasku(int lasku_ID, int alv, int asiakas_ID, String nimi, String osoite, int postinro, String postitoimipaikka, double summa) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "Moimoi1212";

        // SQL-kysely laskun lisäämiseksi
        String sql = "INSERT INTO Lasku (lasku_ID, alv, asiakas_ID, nimi, osoite, postinro, postitoimipaikka, summa)" +
                " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setInt(1, lasku_ID);
            valmisteltuLause.setInt(2, alv);
            valmisteltuLause.setInt(3, asiakas_ID);
            valmisteltuLause.setString(4, nimi);
            valmisteltuLause.setString(5, osoite);
            valmisteltuLause.setInt(6, postinro);
            valmisteltuLause.setString(7, postitoimipaikka);
            valmisteltuLause.setDouble(8, summa);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("Lasku lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    /**
     * Toimipisteen tiedot.
     *
     * @param nimi             Tomipisteen nimi.
     * @param osoite           Toimipisteen osoite.
     * @param postinro         Toimipisteen postinro
     * @param postitoimipaikka Toimipisteen Postitoimipaikka
     * @param puhelin          Toimipisteen puhelinnro
     */
    public static void lisaaToimipiste(int toimipiste_ID, String nimi, String osoite, int postinro, String postitoimipaikka, int puhelin) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "Moimoi1212";

        // SQL-kysely toimipisteen lisäämiseksi
        String sql = "INSERT INTO Toimipiste (toimipiste_ID, nimi, osoite, postinro, postitoimipaikka, puhelin)" +
                " VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setInt(1, toimipiste_ID);
            valmisteltuLause.setString(2, nimi);
            valmisteltuLause.setString(3, osoite);
            valmisteltuLause.setInt(4, postinro);
            valmisteltuLause.setString(5, postitoimipaikka);
            valmisteltuLause.setInt(6, puhelin);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("Toimipiste lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }


    /**
     * Palvelun lisäys
     *
     * @param nimi          palvelun nimi
     * @param tyyppi        palvelun tyyppi
     * @param kuvaus        palvelun kuvaus
     * @param hinta         palvelun hinta
     * @param alv           palvelun alv
     * @param toimipiste_ID toimipisteen id jossa palvelu
     */
    public static void lisaaPalvelu(int palvelu_ID, String nimi, String tyyppi, String kuvaus, double hinta, double alv, int toimipiste_ID) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "Moimoi1212";

        // SQL-kysely palvelun lisäämiseksi
        String sql = "INSERT INTO Palvelu (palvelu_ID, nimi, tyyppi, kuvaus, hinta, alv, toimipiste_ID) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setInt(1, palvelu_ID);
            valmisteltuLause.setString(2, nimi);
            valmisteltuLause.setString(3, tyyppi);
            valmisteltuLause.setString(4, kuvaus);
            valmisteltuLause.setDouble(5, hinta);
            valmisteltuLause.setDouble(6, alv);
            valmisteltuLause.setInt(7, toimipiste_ID);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("Palvelu lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    /**
     * Varauksen tiedot
     *
     * @param varaus_ID         Varauksen ID
     * @param varattu_pvm       Varauksen pvm
     * @param varattu_loppu_pvm Milloin varaus loppuu.
     * @param asiakas_ID        Asiakkaan ID joka teki varauksen
     * @param lasku_ID          Varauksesta tuleva lasku
     * @param toimipiste_ID     Toimipiste joka varataan.
     */
    public static void lisaaVaraus(int varaus_ID, Date varattu_pvm, Date varattu_loppu_pvm, int asiakas_ID,
                                   int lasku_ID, int toimipiste_ID) {
        // Tietokannan tiedot
        String url = "jdbc:mysql://localhost:3306/ohtu";
        String käyttäjä = "root";
        String salasana = "Moimoi1212";

        // SQL-kysely palvelun lisäämiseksi
        String sql = "INSERT INTO Varaus (varaus_ID, varattu_pvm, varattu_loppu_pvm, asiakas_ID, lasku_ID, toimipiste_ID) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {

            // Asetetaan parametrit kyselyyn
            valmisteltuLause.setInt(1, varaus_ID);
            valmisteltuLause.setDate(2, varattu_pvm);
            valmisteltuLause.setDate(3, varattu_loppu_pvm);
            valmisteltuLause.setInt(4, asiakas_ID);
            valmisteltuLause.setInt(5, lasku_ID);
            valmisteltuLause.setInt(6, toimipiste_ID);

            // Suoritetaan kysely
            valmisteltuLause.executeUpdate();
            System.out.println("Varaus lisätty onnistuneesti.");

        } catch (SQLException e) {
            System.out.println("Tietokantavirhe: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
//        Tietokanta asiakasLisays = new Tietokanta();
//        Tietokanta.lisaaAsiakas(1, "Janne", "Hämeenkatu 20", "janne@gmail.fi",
//                404135336, 33100, "Tampere", "jeejeee");
//
//        Tietokanta laskuLisays = new Tietokanta();
//        Tietokanta.lisaaLasku(1, 24, 1, "Janne", "Hämeenkatu 20",
//                33100, "Tampere", 69696);

//        Tietokanta.lisaaToimipiste(1,"Sepänkatu B4", "Sepänkatu 4",
//                80110,"Joensuu",358090900);

//        Tietokanta.lisaaPalvelu(1,"Kahvitarjoilu", "Ruoka/Juoma","Tarjoilu", 100,
//                24,1);
        Tietokanta.lisaaVaraus(1, new java.sql.Date(new java.util.Date().getTime()),
                new java.sql.Date(new java.util.Date().getTime()), 1, 1, 1);
    }
}

//    public static void lisaaLasku(int lasku_ID, int alv, int asiakas_ID, String nimi, String osoite, int postinro, String postitoimipaikka, double summa) {
//        // Tietokannan tiedot
//        String url = "jdbc:mysql://localhost:3306/ohtu";
//        String käyttäjä = "root";
//        String salasana = "Moimoi1212";
//
//        // SQL-kysely laskun lisäämiseksi
//        String sql = "INSERT INTO Lasku (lasku_ID, alv, asiakas_ID, nimi, osoite, postinro, postitoimipaikka, summa)" +
//                " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
//
//        try (Connection yhteys = DriverManager.getConnection(url, käyttäjä, salasana);
//             PreparedStatement valmisteltuLause = yhteys.prepareStatement(sql)) {
//
//            // Asetetaan parametrit kyselyyn
//            valmisteltuLause.setInt(1, lasku_ID);
//            valmisteltuLause.setInt(2, alv);
//            valmisteltuLause.setInt(3, asiakas_ID);
//            valmisteltuLause.setString(4, nimi);
//            valmisteltuLause.setString(5, osoite);
//            valmisteltuLause.setInt(6, postinro);
//            valmisteltuLause.setString(7, postitoimipaikka);
//            valmisteltuLause.setDouble(8, summa);
//
//            // Suoritetaan kysely
//            valmisteltuLause.executeUpdate();
//            System.out.println("Lasku lisätty onnistuneesti.");
//
//        } catch (SQLException e) {
//            System.out.println("Tietokantavirhe: " + e.getMessage());
//        }
//    }
//
//
//    public static void main(String[] args) {
//        Tietokanta laskuLisays = new Tietokanta();
//        Tietokanta.lisaaLasku(3, 24, 1, "janne", "Hämeenkatu 20", 33100, "Helsinki", 69696);
//    }
//}
package com.example.ohtuprojektiuus;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Tietokanta {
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


    public static void main(String[] args) {
        Tietokanta laskuLisays = new Tietokanta();
        Tietokanta.lisaaLasku(3, 24, 1, "janne", "Hämeenkatu 20", 33100, "Helsinki", 69696);
    }
}


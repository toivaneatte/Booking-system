package com.example.ohtuprojektiuus;
import java.sql.*;
/**
 * Lasku luokka laskun tiedoille
 */
public class Lasku {
    /**
     * Laskun asiakas_ID
     */
    public int lasku_ID;
    /**
     * Laskun summa
     */
    public double summa;
    /**
     * Laskun osoite
     */
    public String osoite;
    /**
     * Laskun postinumero
     */
    public String postinro;
    /**
     * Laskun nimi
     */
    public String nimi;
    /**
     * Laskun postitoimipaikka
     */
    public String postitoimipaikka;
    /**
     * Laskun alv
     */
    public double alv;

    /**
     * Palauttaa laskun tunnuksen kokonaislukuna
     * @return laskun asiakas_ID
     */
    public int getLasku_ID() {

        return lasku_ID;
    }

    /**
     * Palauttaa laskun summan desimaalilukuna
     * @return laskun summa
     */
    public double getSumma() {
        return summa;
    }

    /**
     * Palauttaa laskun osoitteen merkkijonona
     * @return laskun osoite
     */
    public String getOsoite() {
        return osoite;
    }

    /**
     * Palauttaa laskun postinumeron merkkijonona
     * @return laskun postinumero
     */
    public String getPostinro() {
        return postinro;
    }

    /**
     * Palauttaa laskun nimen merkkijonona
     * @return laskun nimi
     */
    public String getNimi() {
        return nimi;
    }

    /**
     * Palauttaa laskun postitoimipaikan merkkijonona
     * @return laskun postitoimipaikka
     */
    public String getPostitoimipaikka() {
        return postitoimipaikka;
    }

    /**
     * Palauttaa laskun alv:n desimaalilukuna
     * @return laskun alv
     */
    public double getAlv() {
        return alv;
    }

    /**
     * Asettaa laskun tunnuksen
     * @param lasku_ID asetettu laskun asiakas_ID
     */
    public void setLasku_ID(int lasku_ID) {
        this.lasku_ID = lasku_ID;
    }

    /**
     * Asettaa laskun summan
     * @param summa asetettu laskun summa
     */
    public void setSumma(double summa) {
        this.summa = summa;
    }

    /**
     * Asettaa laskun osoitteen
     * @param osoite asetettu laskun osoite
     */
    public void setOsoite(String osoite) {
        this.osoite = osoite;
    }

    /**
     * Asettaa laskun postinumeron
     * @param postinro asetettu laskun postinumero
     */
    public void setPostinro(String postinro) {
        this.postinro = postinro;
    }

    /**
     * Asettaa laskun nimen
     * @param nimi asetettu laskun nimi
     */
    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    /**
     * Asettaa laskun postitoimipaikan
     * @param postitoimipaikka asetettu laskun postitoimipaikka
     */
    public void setPostitoimipaikka(String postitoimipaikka) {
        this.postitoimipaikka = postitoimipaikka;
    }

    /**
     * Asettaa laskun alv
     * @param alv asetettu laskun alv
     */
    public void setAlv(double alv) {
        this.alv = alv;
    }
}

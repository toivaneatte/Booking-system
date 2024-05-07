package com.example.ohtuprojektiuus;

/**
 * Lasku luokka laskun tiedoille
 */
public class Lasku {
    /**
     * Laskun asiakas_ID
     */
    public int laskuTunnus;
    /**
     * Laskun summa
     */
    public double laskunSumma;
    /**
     * Laskun osoite
     */
    public String laskunOsoite;
    /**
     * Laskun postinumero
     */
    public String laskunPostinro;
    /**
     * Laskun nimi
     */
    public String laskunNimi;
    /**
     * Laskun postitoimipaikka
     */
    public String laskunPostitoimipaikka;
    /**
     * Laskun alv
     */
    public double laskunAlv;

    /**
     * Palauttaa laskun tunnuksen kokonaislukuna
     * @return laskun asiakas_ID
     */
    public int getLaskuTunnus() {

        return laskuTunnus;
    }

    /**
     * Palauttaa laskun summan desimaalilukuna
     * @return laskun summa
     */
    public double getLaskunSumma() {
        return laskunSumma;
    }

    /**
     * Palauttaa laskun osoitteen merkkijonona
     * @return laskun osoite
     */
    public String getLaskunOsoite() {
        return laskunOsoite;
    }

    /**
     * Palauttaa laskun postinumeron merkkijonona
     * @return laskun postinumero
     */
    public String getLaskunPostinro() {
        return laskunPostinro;
    }

    /**
     * Palauttaa laskun nimen merkkijonona
     * @return laskun nimi
     */
    public String getLaskunNimi() {
        return laskunNimi;
    }

    /**
     * Palauttaa laskun postitoimipaikan merkkijonona
     * @return laskun postitoimipaikka
     */
    public String getLaskunPostitoimipaikka() {
        return laskunPostitoimipaikka;
    }

    /**
     * Palauttaa laskun alv:n desimaalilukuna
     * @return laskun alv
     */
    public double getLaskunAlv() {
        return laskunAlv;
    }

    /**
     * Asettaa laskun tunnuksen
     * @param laskuTunnus asetettu laskun asiakas_ID
     */
    public void setLaskuTunnus(int laskuTunnus) {
        this.laskuTunnus = laskuTunnus;
    }

    /**
     * Asettaa laskun summan
     * @param laskunSumma asetettu laskun summa
     */
    public void setLaskunSumma(double laskunSumma) {
        this.laskunSumma = laskunSumma;
    }

    /**
     * Asettaa laskun osoitteen
     * @param laskunOsoite asetettu laskun osoite
     */
    public void setLaskunOsoite(String laskunOsoite) {
        this.laskunOsoite = laskunOsoite;
    }

    /**
     * Asettaa laskun postinumeron
     * @param laskunPostinro asetettu laskun postinumero
     */
    public void setLaskunPostinro(String laskunPostinro) {
        this.laskunPostinro = laskunPostinro;
    }

    /**
     * Asettaa laskun nimen
     * @param laskunNimi asetettu laskun nimi
     */
    public void setLaskunNimi(String laskunNimi) {
        this.laskunNimi = laskunNimi;
    }

    /**
     * Asettaa laskun postitoimipaikan
     * @param laskunPostitoimipaikka asetettu laskun postitoimipaikka
     */
    public void setLaskunPostitoimipaikka(String laskunPostitoimipaikka) {
        this.laskunPostitoimipaikka = laskunPostitoimipaikka;
    }

    /**
     * Asettaa laskun alv
     * @param laskunAlv asetettu laskun alv
     */
    public void setLaskunAlv(double laskunAlv) {
        this.laskunAlv = laskunAlv;
    }
}

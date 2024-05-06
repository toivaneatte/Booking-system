package com.example.ohtuprojektiuus;

/**
 * Luokka laskun tiedoille
 */
public class Lasku {
    /**
     * Laskun tunnus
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
     * @return laskun tunnus
     */
    public int getLaskuTunnus() {

        return laskuTunnus;
    }

    public double getLaskunSumma() {
        return laskunSumma;
    }

    public String getLaskunOsoite() {
        return laskunOsoite;
    }

    public String getLaskunPostinro() {
        return laskunPostinro;
    }

    public String getLaskunNimi() {
        return laskunNimi;
    }

    public String getLaskunPostitoimipaikka() {
        return laskunPostitoimipaikka;
    }

    public double getLaskunAlv() {
        return laskunAlv;
    }

    public void setLaskuTunnus(int laskuTunnus) {
        this.laskuTunnus = laskuTunnus;
    }

    public void setLaskunSumma(double laskunSumma) {
        this.laskunSumma = laskunSumma;
    }

    public void setLaskunOsoite(String laskunOsoite) {
        this.laskunOsoite = laskunOsoite;
    }

    public void setLaskunPostinro(String laskunPostinro) {
        this.laskunPostinro = laskunPostinro;
    }

    public void setLaskunNimi(String laskunNimi) {
        this.laskunNimi = laskunNimi;
    }

    public void setLaskunPostitoimipaikka(String laskunPostitoimipaikka) {
        this.laskunPostitoimipaikka = laskunPostitoimipaikka;
    }

    public void setLaskunAlv(double laskunAlv) {
        this.laskunAlv = laskunAlv;
    }
}

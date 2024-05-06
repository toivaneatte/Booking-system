package com.example.ohtuprojektiuus;

/**
 * Tilojen tarjoamat palvelut ja niiden tiedot.
 */
public class Palvelu {
    /**
     * Tietyn palvelun ID.
     */
    public int palveluID;
    /**
     * Palvelun nimi.
     */
    public String pNimi;
    /**
     * Palvelun tyyppi.
     */
    public String pTyyppi;
    /**
     * Palvelun kuvaus
     */
    public String kuvaus;
    /**
     * Palvelun hinta
     */
    public Double hinta;
    /**
     * Palvelun hinnan alv
     */
    public Double alv;
    /**
     * toimipisteen ID
     */
    public int tpID;

    public int getPalveluID() {
        return palveluID;
    }

    public String getpNimi() {
        return pNimi;
    }

    public String getpTyyppi() {
        return pTyyppi;
    }

    public String getKuvaus() {
        return kuvaus;
    }

    public Double getHinta() {
        return hinta;
    }

    public int getTpID() {
        return tpID;
    }

    public Double getAlv() {
        return alv;
    }

    public void setAlv(Double alv) {
        this.alv = alv;
    }

    public void setHinta(Double hinta) {
        this.hinta = hinta;
    }

    public void setPalveluID(int palveluID) {
        this.palveluID = palveluID;
    }

    public void setKuvaus(String kuvaus) {
        this.kuvaus = kuvaus;
    }

    public void setpNimi(String pNimi) {
        this.pNimi = pNimi;
    }

    public void setpTyyppi(String pTyyppi) {
        this.pTyyppi = pTyyppi;
    }

    public void setTpID(int tpID) {
        this.tpID = tpID;
    }
}

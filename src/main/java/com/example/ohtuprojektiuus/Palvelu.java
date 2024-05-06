package com.example.ohtuprojektiuus;

/**
 * Tilojen tarjoamat palvelut ja niiden tiedot.
 */
public class Palvelu {
    /**
     * Tietyn palvelun ID
     */
    public int palveluID;
    /**
     * Palvelun nimi
     */
    public String pNimi;
    /**
     * Palvelun tyyppi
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

    /**
     * Palauttaa palvelun ID:n kokonaislukuna
     * @return palvelun ID
     */
    public int getPalveluID() {
        return palveluID;
    }

    /**
     * Palauttaa palvelun nimen merkkijonona
     * @return palvelun nimi
     */
    public String getpNimi() {
        return pNimi;
    }

    /**
     * Palauttaa palvelun tyypin merkkijonona
     * @return palvelun tyyppi
     */
    public String getpTyyppi() {
        return pTyyppi;
    }

    /**
     * Palauttaa palvelun kuvauksen merkkijonona
     * @return palvelun kuvaus
     */
    public String getKuvaus() {
        return kuvaus;
    }

    /**
     * Palauttaa palvelun hinnan desimaalilukuna
     * @return palvelun hinta
     */
    public Double getHinta() {
        return hinta;
    }

    /**
     * Palauttaa toimipisteen ID:n kokonaislukuna
     * @return toimipisteen ID
     */
    public int getTpID() {
        return tpID;
    }

    /**
     * Palauttaa palvelun hinnan alv desimaalilukuna
     * @return palvelun hinnan alv
     */
    public Double getAlv() {
        return alv;
    }

    /**
     * Asettaa palvelun hinnalle alv
     * @param alv asetettu palvelun hinnan alv
     */
    public void setAlv(Double alv) {
        this.alv = alv;
    }

    /**
     * Asettaa palvelun hinnan
     * @param hinta asetettu palvelun hinta
     */
    public void setHinta(Double hinta) {
        this.hinta = hinta;
    }

    /**
     * Asettaa palvelun ID:n
     * @param palveluID asetettu palvelun ID
     */
    public void setPalveluID(int palveluID) {
        this.palveluID = palveluID;
    }

    /**
     * Asettaa palvelun kuvauksen
     * @param kuvaus asetettu palvelun kuvaus
     */
    public void setKuvaus(String kuvaus) {
        this.kuvaus = kuvaus;
    }

    /**
     * Asettaa palvelun nimen
     * @param pNimi asetettu palvelun nimi
     */
    public void setpNimi(String pNimi) {
        this.pNimi = pNimi;
    }

    /**
     * Asettaa palvelun tyypin
     * @param pTyyppi asetettu palvelun tyyppi
     */
    public void setpTyyppi(String pTyyppi) {
        this.pTyyppi = pTyyppi;
    }

    /**
     * Asettaa palvelun ID:n
     * @param tpID asetettu palvelun ID
     */
    public void setTpID(int tpID) {
        this.tpID = tpID;
    }
}

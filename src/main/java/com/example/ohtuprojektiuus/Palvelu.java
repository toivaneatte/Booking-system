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
     * Palauttaa palvelun ID:n
     * @return palvelun ID kokonaislukuna
     */
    public int getPalveluID() {
        return palveluID;
    }

    /**
     * Palauttaa palvelun nimen
     * @return palvelun nimi merkkijonona
     */
    public String getpNimi() {
        return pNimi;
    }

    /**
     * Palauttaa palvelun tyypin
     * @return palvelun tyyppi merkkijonona
     */
    public String getpTyyppi() {
        return pTyyppi;
    }

    /**
     * Palauttaa palvelun kuvauksen
     * @return palvelun kuvaus merkkijonona
     */
    public String getKuvaus() {
        return kuvaus;
    }

    /**
     * Palauttaa palvelun hinnan
     * @return palvelun hinta desimaalilukuna
     */
    public Double getHinta() {
        return hinta;
    }

    /**
     * Palauttaa toimipisteen ID:n
     * @return toimipisteen ID kokonaislukuna
     */
    public int getTpID() {
        return tpID;
    }

    /**
     * Palauttaa palvelun hinnan alv
     * @return palvelun hinnan alv desimaalilukuna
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

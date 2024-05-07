package com.example.ohtuprojektiuus;

/**
 * Tilojen tarjoamat palvelut ja niiden tiedot.
 */
public class Palvelu {
    /**
     * Tietyn palvelun ID
     */
    public int palvelu_ID;
    /**
     * Palvelun nimi
     */
    public String nimi;
    /**
     * Palvelun tyyppi
     */
    public String tyyppi;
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
    public int toimipiste_ID;

    /**
     * Palauttaa palvelun ID:n kokonaislukuna
     * @return palvelun ID
     */
    public int getPalvelu_ID() {
        return palvelu_ID;
    }

    /**
     * Palauttaa palvelun nimen merkkijonona
     * @return palvelun nimi
     */
    public String getNimi() {
        return nimi;
    }

    /**
     * Palauttaa palvelun tyypin merkkijonona
     * @return palvelun tyyppi
     */
    public String getTyyppi() {
        return tyyppi;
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
    public int getToimipiste_ID() {
        return toimipiste_ID;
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
     * @param palvelu_ID asetettu palvelun ID
     */
    public void setPalvelu_ID(int palvelu_ID) {
        this.palvelu_ID = palvelu_ID;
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
     * @param nimi asetettu palvelun nimi
     */
    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    /**
     * Asettaa palvelun tyypin
     * @param tyyppi asetettu palvelun tyyppi
     */
    public void setTyyppi(String tyyppi) {
        this.tyyppi = tyyppi;
    }

    /**
     * Asettaa palvelun ID:n
     * @param toimipiste_ID asetettu palvelun ID
     */
    public void setToimipiste_ID(int toimipiste_ID) {
        this.toimipiste_ID = toimipiste_ID;
    }
}

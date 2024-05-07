package com.example.ohtuprojektiuus;

/**
 * Toimipiste uokka sisältää toimipisteen tiedot
 */
public class Toimipiste {

    /**
     * Toimipisteen asiakas_ID
     */
    public int toimipisteTunnus;

    /**
     * Toimipisteen nimi
     */
    public String toimipisteNimi;

    /**
     * Toimipisteen osoite
     */
    public String toimipisteOsoite;

    /**
     * Toimipisteen postinumero
     */
    public String toimipistePostinro;

    /**
     * Toimipisteen postitoimipaikka
     */
    public String toimipistePostitoimipaikka;

    /**
     * Toimipisteen puhelin
     */
    public String toimipistePuhelin;

    /**
     * Toimipisteen tunnuksen palauttaminen kokonaislukuna
     * @return toimipisteen asiakas_ID
     */
    public int getToimipisteTunnus() {
        return toimipisteTunnus;
    }

    /**
     * Toimipisteen nimen palauttaminen merkkijonona
     * @return toimipisteen nimi
     */
    public String getToimipisteNimi() {
        return toimipisteNimi;
    }

    /**
     * Toimipisteen osoitteen palauttaminen merkkijonona
     * @return toimipisteen osoite
     */
    public String getToimipisteOsoite() {
        return toimipisteOsoite;
    }

    /**
     * Toimipisteen postinumeron palauttaminen merkkijonona
     * @return toimipisteen postinumero
     */
    public String getToimipistePostinro() {
        return toimipistePostinro;
    }

    /**
     * Toimipisteen postitoimipaikan palauttaminen merkkijonona
     * @return toimipisteen postitoimipaikka
     */
    public String getToimipistePostitoimipaikka() {
        return toimipistePostitoimipaikka;
    }

    /**
     * Toimipisteen puhelimen palauttaminen merkkijonona
     * @return toimipisteen puhelin
     */
    public String getToimipistePuhelin() {
        return toimipistePuhelin;
    }

    /**
     * Toimipisteen tunnuksen asettaminen
     * @param toimipisteTunnus asetettu toimipisteen asiakas_ID
     */
    public void setToimipisteTunnus(int toimipisteTunnus) {
        this.toimipisteTunnus = toimipisteTunnus;
    }

    /**
     * Asettaa toimipisteelle nimen
     * @param toimipisteNimi asetettu toimipisteen nimi
     */
    public void setToimipisteNimi(String toimipisteNimi) {
        this.toimipisteNimi = toimipisteNimi;
    }

    /**
     * Asettaa toimipisteelle osoitteen
     * @param toimipisteOsoite asetettu toimipisteen osoite
     */
    public void setToimipisteOsoite(String toimipisteOsoite) {
        this.toimipisteOsoite = toimipisteOsoite;
    }

    /**
     * Asettaa toimipisteelle postinumeron
     * @param toimipistePostinro asetettu toimipisteen postinumero
     */
    public void setToimipistePostinro(String toimipistePostinro) {
        this.toimipistePostinro = toimipistePostinro;
    }

    /**
     * Asettaa toimipisteelle postitoimipaikan
     * @param toimipistePostitoimipaikka asetettu toimipisteen postitoimipaikka
     */
    public void setToimipistePostitoimipaikka(String toimipistePostitoimipaikka) {
        this.toimipistePostitoimipaikka = toimipistePostitoimipaikka;
    }

    /**
     * Asettaa toimipisteelle puhelimen
     * @param toimipistePuhelin asetettu toimipisteen puhelin
     */
    public void setToimipistePuhelin(String toimipistePuhelin) {
        this.toimipistePuhelin = toimipistePuhelin;
    }
}

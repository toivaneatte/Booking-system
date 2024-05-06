package com.example.ohtuprojektiuus;

/**
 * Luokka sisältää toimipisteen tiedot
 */
public class Toimipiste {

    /**
     * Toimipisteen tunnus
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
     * Toimipisteen tunnuksen palauttaminen
     * @return toimipisteen tunnus kokonaislukuna
     */
    public int getToimipisteTunnus() {
        return toimipisteTunnus;
    }

    /**
     * Toimipisteen nimen palauttaminen
     * @return toimipisteen nimi merkkijonona
     */
    public String getToimipisteNimi() {
        return toimipisteNimi;
    }

    /**
     * Toimipisteen osoitteen palauttaminen
     * @return toimipisteen osoite merkkijonona
     */
    public String getToimipisteOsoite() {
        return toimipisteOsoite;
    }

    /**
     * Toimipisteen postinumeron palauttaminen
     * @return toimipisteen postinumero merkkijonona
     */
    public String getToimipistePostinro() {
        return toimipistePostinro;
    }

    /**
     * Toimipisteen postitoimipaikan palauttaminen
     * @return toimipisteen postitoimipaikka merkkijonona
     */
    public String getToimipistePostitoimipaikka() {
        return toimipistePostitoimipaikka;
    }

    /**
     * Toimipisteen puhelimen palauttaminen
     * @return toimipisteen puhelin merkkijonona
     */
    public String getToimipistePuhelin() {
        return toimipistePuhelin;
    }

    /**
     * Toimipisteen tunnuksen asettaminen
     * @param toimipisteTunnus asetettu toimipisteen tunnus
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

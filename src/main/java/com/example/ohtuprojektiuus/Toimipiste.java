package com.example.ohtuprojektiuus;

/**
 * Toimipiste uokka sisältää toimipisteen tiedot
 */
public class Toimipiste {

    /**
     * Toimipisteen tunnus
     */
    public int toimipiste_ID;

    /**
     * Toimipisteen nimi
     */
    public String nimi;

    /**
     * Toimipisteen osoite
     */
    public String osoite;

    /**
     * Toimipisteen postinumero
     */
    public String postinro;

    /**
     * Toimipisteen postitoimipaikka
     */
    public String postitoimipaikka;

    /**
     * Toimipisteen puhelin
     */
    public String puhelin;

    /**
     * Toimipisteen tunnuksen palauttaminen kokonaislukuna
     * @return toimipisteen tunnus
     */
    public int getToimipiste_ID () {
        return toimipiste_ID;
    }

    /**
     * Toimipisteen nimen palauttaminen merkkijonona
     * @return toimipisteen nimi
     */
    public String getNimi() {
        return nimi;
    }

    /**
     * Toimipisteen osoitteen palauttaminen merkkijonona
     * @return toimipisteen osoite
     */
    public String getOsoite() {
        return osoite;
    }

    /**
     * Toimipisteen postinumeron palauttaminen merkkijonona
     * @return toimipisteen postinumero.
     */
    public String getPostinro() {
        return postinro;
    }

    /**
     * Toimipisteen postitoimipaikan palauttaminen merkkijonona
     * @return toimipisteen postitoimipaikka
     */
    public String getPostitoimipaikka() {
        return postitoimipaikka;
    }

    /**
     * Toimipisteen puhelimen palauttaminen merkkijonona
     * @return toimipisteen puhelin
     */
    public String getPuhelin() {
        return puhelin;
    }

    /**
     * Toimipisteen tunnuksen asettaminen
     * @param toimipiste_ID asetettu toimipisteen tunnus
     */
    public void setToimipiste_ID(int toimipiste_ID) {
        this.toimipiste_ID = toimipiste_ID;
    }

    /**
     * Asettaa toimipisteelle nimen
     * @param nimi asetettu toimipisteen nimi
     */
    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    /**
     * Asettaa toimipisteelle osoitteen
     * @param osoite asetettu toimipisteen osoite
     */
    public void setOsoite(String osoite) {
        this.osoite = osoite;
    }

    /**
     * Asettaa toimipisteelle postinumeron
     * @param Postinro asetettu toimipisteen postinumero
     */
    public void setPostinro(String Postinro) {
        this.postinro = Postinro;
    }

    /**
     * Asettaa toimipisteelle postitoimipaikan
     * @param Postitoimipaikka asetettu toimipisteen postitoimipaikka
     */
    public void setPostitoimipaikka(String Postitoimipaikka) {
        this.postitoimipaikka = Postitoimipaikka;
    }

    /**
     * Asettaa toimipisteelle puhelimen
     * @param Puhelin asetettu toimipisteen puhelin
     */
    public void setPuhelin(String Puhelin) {
        this.puhelin = Puhelin;
    }
}

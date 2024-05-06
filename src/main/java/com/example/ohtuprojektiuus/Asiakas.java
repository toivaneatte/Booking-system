package com.example.ohtuprojektiuus;

/**
 * Asiakas luokka, mikä kertoo asiakkaan tiedot ja ominaisuudet.
 */
public class Asiakas {
    /**
     * Asiakkaan tunnus
     */
    public int tunnus;
    /**
     * Asiakkaan sahkoposti.
     */
    public String sahkoposti;
    /**
     * Asiakkaan nimi.
     */
    public String nimi;
    /**
     * Asiakkaan puhelinNro
     */
    public int puhelinNro;
    /**
     * Asiakkaan postiNro
     */
    public int postiNro;
    /**
     * Postitoimipaikka
     */
    public String postiTp;
    /**
     * Haetaan asiakkaan tunnus.
     * @return asiakkaan tunnuksen.
     */
    public int getTunnus() {
        return tunnus;
    }
    /**
     * Haetaan asiakkaan sahkoposti.
     * @return asiakkaan sahkopostin tunnuksen.
     */
    public String getSahkoposti() {
        return sahkoposti;
    }
    /**
     * Haetaan asiakkaan nimi.
     * @return asiakkaan nimen.
     */
    public String getNimi() {
        return nimi;
    }
    /**
     * Haetaan asiakkaan puhelinNro.
     * @return asiakkaan puhelinNro.
     */
    public int getPuhelinNro() {
        return puhelinNro;
    }
    /**
     * Haetaan asiakkaan postiNro
     * @return palauttaaa asiakkaan postiNro
     */
    public int getPostiNro() {
        return postiNro;
    }
    /**
     * Haetaan asiakkaan postitoimipaikkaa.
     * @return asiakkaan postitoimipaikan.
     */
    public String getPostiTp() {
        return postiTp;
    }

    /**
     * Asiakkaalle asetataan tunnus
     * @param tunnus asiakkaan tunnus.
     */
    public void setTunnus(int tunnus) {
        this.tunnus = tunnus;
    }

    /**
     * Asetetaan asiakkaalle sahkoposti.
     * @param sahkoposti asiakkaan sahkoposti.
     */
    public void setSahkoposti(String sahkoposti) {
        this.sahkoposti = sahkoposti;
    }

    /**
     * Asiakkaalle asetetaan nimi.
     * @param nimi asetettu nimi
     */
    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    /**
     * Asiakkaalle asetetaan puhelinNro
     * @param puhelinNro asetettu puhelinNro
     */
    public void setPuhelinNro(int puhelinNro) {
        this.puhelinNro = puhelinNro;
    }
    /**
     * Asetetaan postiNro
     * @param postiNro asetettu postiNro
     */
    public void setPostiNro(int postiNro) {
        this.postiNro = postiNro;
    }
    /**
     * Asetetaan postitoimipaikka.
     * @param postiTp postitoimipaikka.
     */
    public void setPostiTp(String postiTp) {
        this.postiTp = postiTp;
    }
}

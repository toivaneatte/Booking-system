package com.example.ohtuprojektiuus;

/**
 * Asiakas luokka, mikä kertoo asiakkaan tiedot ja ominaisuudet.
 */
public class Asiakas {
    /**
     * Asiakkaan asiakas_ID
     */
    public int asiakas_ID;
    /**
     * Asiakkaan email.
     */
    public String email;
    /**
     * Asiakkaan nimi.
     */
    public String nimi;
    /**
     * Asiakkaan puhelin_nro
     */
    public String puhelin_nro;
    /**
     * Asiakkaan postinro
     */
    public String postinro;
    /**
     * Postitoimipaikka
     */
    public String postitoimipaikka;

    public String osoite;

    public Asiakas(int asiakasID,
                   String nimi,
                   String osoite,
                   String email,
                   String puhelinNro,
                   String postinro,
                   String postitoimipaikka) {
        int aID = this.asiakas_ID;
        String aNimi = this.nimi;
        String aOsoite = this.osoite;
        String aEmail = this.email;
        String aPuhelinNro = this.puhelin_nro;
        String aPostitoimipaikka = this.postitoimipaikka;

    }

    public Asiakas() {

    }

    public Asiakas(String nimi, String osoite, String email, String puhelinNro, String postinro, String postitoimipaikka, String password) {
    }


    public String getOsoite() {
        return osoite;
    }

    public void setOsoite(String osoite) {
        this.osoite = osoite;
    }

    /**
     * Haetaan asiakkaan asiakas_ID.
     *
     * @return asiakkaan tunnuksen.
     */
    public int getAsiakas_ID() {
        return asiakas_ID;
    }

    /**
     * Haetaan asiakkaan email.
     *
     * @return asiakkaan sahkopostin tunnuksen.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Haetaan asiakkaan nimi.
     *
     * @return asiakkaan nimen.
     */
    public String getNimi() {
        return nimi;
    }

    /**
     * Haetaan asiakkaan puhelin_nro.
     *
     * @return asiakkaan puhelin_nro.
     */
    public String getPuhelin_nro() {
        return puhelin_nro;
    }

    /**
     * Haetaan asiakkaan postinro
     *
     * @return palauttaaa asiakkaan postinro
     */
    public String getPostinro() {
        return postinro;
    }

    /**
     * Haetaan asiakkaan postitoimipaikkaa.
     *
     * @return asiakkaan postitoimipaikan.
     */
    public String getPostitoimipaikka() {
        return postitoimipaikka;
    }

    /**
     * Asiakkaalle asetataan asiakas_ID
     *
     * @param asiakas_ID asiakkaan asiakas_ID.
     */
    public void setAsiakas_ID(int asiakas_ID) {
        this.asiakas_ID = asiakas_ID;
    }

    /**
     * Asetetaan asiakkaalle email.
     *
     * @param email asiakkaan email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Asiakkaalle asetetaan nimi.
     *
     * @param nimi asetettu nimi
     */
    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    /**
     * Asiakkaalle asetetaan puhelin_nro
     *
     * @param puhelin_nro asetettu puhelin_nro
     */
    public void setPuhelin_nro(String puhelin_nro) {
        this.puhelin_nro = puhelin_nro;
    }

    /**
     * Asetetaan postinro
     *
     * @param postinro asetettu postinro
     */
    public void setPostinro(String postinro) {
        this.postinro = postinro;
    }

    /**
     * Asetetaan postitoimipaikka.
     *
     * @param postitoimipaikka postitoimipaikka.
     */
    public void setPostitoimipaikka(String postitoimipaikka) {
        this.postitoimipaikka = postitoimipaikka;
    }

    @Override
    public String toString() {
        return nimi + " (" + email + ")";
    }
}

package com.example.ohtuprojektiuus;

import java.util.Date;

/**
 * Tämä luokka sisältää varauksen tiedot
 */
public class Varaus {

    /**
     * Varauksen asiakas_ID
     */
    public int varausTunnus;
    /**
     * Päivämäärä, jolloin varaus alkaa
     */
    public Date varausAlkuPvm;

    /**
     * Päivämäärä, jolloin varaus loppuu
     */
    public Date varausLoppuPvm;
    /**
     * Asiakkaan asiakas_ID
     */
    public int asiakasTunnus;

    /**
     * Laskun asiakas_ID
     */
    public int laskuTunnus;
    /**
     * Toimipisteen asiakas_ID
     */
    public int toimiPisteTunnus;

    /**
     * Haetaan varauksen asiakas_ID
     * @return varauksen asiakas_ID
     */
    public int getVarausTunnus() {
        return varausTunnus;
    }

    /**
     * Asetetaan varauksen asiakas_ID
     * @param varausTunnus varauksen asiakas_ID
     */
    public void setVarausTunnus(int varausTunnus) {
        this.varausTunnus = varausTunnus;
    }

    /**
     * Haetaan varauksen alkupäivämäärä
     * @return varauksen alkupäivämäärä
     */
    public Date getVarausAlkuPvm() {
        return varausAlkuPvm;
    }

    /**
     * Asetetaan varauksen alkupäivämäärä
     * @param varausAlkuPvm Varauksen alkupäivämäärä
     */
    public void setVarausAlkuPvm(Date varausAlkuPvm) {
        this.varausAlkuPvm = varausAlkuPvm;
    }

    /**
     * Haetaan varauksen loppumispäivämäärä
     * @return varauksen loppumispäivämäärä
     */
    public Date getVarausLoppuPvm() {
        return varausLoppuPvm;
    }

    /**
     * Asetetaan varauksen loppumispäivämäärä
     * @param varausLoppuPvm Varauksen loppupäivämäärä
     */
    public void setVarausLoppuPvm(Date varausLoppuPvm) {
        this.varausLoppuPvm = varausLoppuPvm;
    }

    /**
     * Haetaan asiakkaan asiakas_ID
     * @return asiakkaan asiakas_ID
     */
    public int getAsiakasTunnus() {
        return asiakasTunnus;
    }

    /**
     * Asetetaan asiakkaan asiakas_ID
     * @param asiakasTunnus Asiakkaan asiakas_ID
     */
    public void setAsiakasTunnus(int asiakasTunnus) {
        this.asiakasTunnus = asiakasTunnus;
    }

    /**
     * Haetaan laskun asiakas_ID
     * @return laskun asiakas_ID
     */
    public int getLaskuTunnus() {
        return laskuTunnus;
    }

    /**
     * Asetetaan laskun asiakas_ID
     * @param laskuTunnus laskun asiakas_ID
     */
    public void setLaskuTunnus(int laskuTunnus) {
        this.laskuTunnus = laskuTunnus;
    }

    /**
     * Haetaan toimipisteen asiakas_ID
     * @return toimipisteen asiakas_ID
     */
    public int getToimiPisteTunnus() {
        return toimiPisteTunnus;
    }

    /**
     * Asetetaan toimipisteen asiakas_ID
     * @param toimiPisteTunnus toimipisteen asiakas_ID
     */
    public void setToimiPisteTunnus(int toimiPisteTunnus) {
        this.toimiPisteTunnus = toimiPisteTunnus;
    }
}

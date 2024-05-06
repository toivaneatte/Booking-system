package com.example.ohtuprojektiuus;

import java.util.Date;

/**
 * Tämä luokka sisältää varauksen tiedot
 */
public class Varaus {

    /**
     * Varauksen tunnus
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
     * Asiakkaan tunnus
     */
    public int asiakasTunnus;

    /**
     * Laskun tunnus
     */
    public int laskuTunnus;
    /**
     * Toimipisteen tunnus
     */
    public int toimiPisteTunnus;

    /**
     * Haetaan varauksen tunnus
     * @return varauksen tunnus
     */
    public int getVarausTunnus() {
        return varausTunnus;
    }

    /**
     * Asetetaan varauksen tunnus
     * @param varausTunnus varauksen tunnus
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
     * Haetaan asiakkaan tunnus
     * @return asiakkaan tunnus
     */
    public int getAsiakasTunnus() {
        return asiakasTunnus;
    }

    /**
     * Asetetaan asiakkaan tunnus
     * @param asiakasTunnus Asiakkaan tunnus
     */
    public void setAsiakasTunnus(int asiakasTunnus) {
        this.asiakasTunnus = asiakasTunnus;
    }

    /**
     * Haetaan laskun tunnus
     * @return laskun tunnus
     */
    public int getLaskuTunnus() {
        return laskuTunnus;
    }

    /**
     * Asetetaan laskun tunnus
     * @param laskuTunnus laskun tunnus
     */
    public void setLaskuTunnus(int laskuTunnus) {
        this.laskuTunnus = laskuTunnus;
    }

    /**
     * Haetaan toimipisteen tunnus
     * @return toimipisteen tunnus
     */
    public int getToimiPisteTunnus() {
        return toimiPisteTunnus;
    }

    /**
     * Asetetaan toimipisteen tunnus
     * @param toimiPisteTunnus toimipisteen tunnus
     */
    public void setToimiPisteTunnus(int toimiPisteTunnus) {
        this.toimiPisteTunnus = toimiPisteTunnus;
    }
}

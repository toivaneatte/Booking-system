package com.example.ohtuprojektiuus;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

import java.util.Date;

/**
 * Tämä luokka sisältää varauksen tiedot
 */
public class Varaus {

    /**
     * Varauksen tunnus
     */
    public int varaus_ID;
    /**
     * Päivämäärä, jolloin varaus alkaa
     */
    public Date varattu_pvm;

    /**
     * Päivämäärä, jolloin varaus loppuu
     */
    public Date varattu_loppu_pvm;
    /**
     * Asiakkaan tunnus
     */
    public int asiakas_ID;

    /**
     * Laskun tunnus
     */
    public int lasku_ID;
    /**
     * Toimipisteen tunnus
     */
    public int toimipiste_ID;

    /**
     * Haetaan varauksen tunnus
     *
     * @return varauksen tunnus
     */
    public int getVaraus_ID() {
        return varaus_ID;
    }

    /**
     * Asetetaan varauksen tunnus
     *
     * @param varaus_ID tunnus
     */
    public void setVaraus_ID(int varaus_ID) {
        this.varaus_ID = varaus_ID;
    }

    /**
     * Haetaan varauksen alkupäivämäärä
     *
     * @return varauksen alkupäivämäärä
     */
    public Date getVarattu_pvm() {
        return varattu_pvm;
    }

    /**
     * Asetetaan varauksen alkupäivämäärä
     *
     * @param varattu_pvm Varauksen alkupäivämäärä
     */
    public void setVarattu_pvm(Date varattu_pvm) {
        this.varattu_pvm = varattu_pvm;
    }

    /**
     * Haetaan varauksen loppumispäivämäärä
     *
     * @return varauksen loppumispäivämäärä
     */
    public Date getVarattu_loppu_pvm() {
        return varattu_loppu_pvm;
    }

    /**
     * Asetetaan varauksen loppumispäivämäärä
     *
     * @param varattu_loppu_pvm Varauksen loppupäivämäärä
     */
    public void setVarattu_loppu_pvm(Date varattu_loppu_pvm) {
        this.varattu_loppu_pvm = varattu_loppu_pvm;
    }

    /**
     * Haetaan asiakkaan tunnus
     *
     * @return asiakkaan tunnus
     */
    public int getAsiakas_ID() {
        return asiakas_ID;
    }

    /**
     * Asetetaan asiakkaan tunnus
     *
     * @param asiakas_ID Asiakkaan tunnus
     */
    public void setAsiakas_ID(int asiakas_ID) {
        this.asiakas_ID = asiakas_ID;
    }

    /**
     * Haetaan laskun tunnus
     *
     * @return laskun tunnus
     */
    public int getLasku_ID() {
        return lasku_ID;
    }

    /**
     * Asetetaan laskun tunnus
     *
     * @param lasku_ID laskun tunnus
     */
    public void setLasku_ID(int lasku_ID) {
        this.lasku_ID = lasku_ID;
    }

    /**
     * Haetaan toimipisteen tunnus
     *
     * @return toimipisteen tunnus
     */
    public int getToimipiste_ID() {
        return toimipiste_ID;
    }

    /**
     * Asetetaan toimipisteen tunnus
     *
     * @param toimipiste_ID toimipisteen tunnus
     */
    public void setToimipiste_ID(int toimipiste_ID) {
        this.toimipiste_ID = toimipiste_ID;
    }


// Määrittää minkä toimistotilan käyttäjä on valinnut
// Muutetaan toimistotila ID:ksi??

    @FXML
    private ChoiceBox<String> toimistoValinta;

    public void valittuToimisto() {
        String valittu = toimistoValinta.getValue();
        System.out.println("Valittu arvo" + valittu);
    }

}
package com.example.ohtuprojektiuus;

import java.util.Date;

public class Varaus {

    public int varausTunnus;
    public Date varausAlkuPvm;
    public Date varausLoppuPvm;
    public int asiakasTunnus;

    public int laskuTunnus;

    public int toimiPisteTunnus;

    public int getVarausTunnus() {
        return varausTunnus;
    }

    public void setVarausTunnus(int varausTunnus) {
        this.varausTunnus = varausTunnus;
    }

    public Date getVarausAlkuPvm() {
        return varausAlkuPvm;
    }

    public void setVarausAlkuPvm(Date varausAlkuPvm) {
        this.varausAlkuPvm = varausAlkuPvm;
    }

    public Date getVarausLoppuPvm() {
        return varausLoppuPvm;
    }

    public void setVarausLoppuPvm(Date varausLoppuPvm) {
        this.varausLoppuPvm = varausLoppuPvm;
    }

    public int getAsiakasTunnus() {
        return asiakasTunnus;
    }

    public void setAsiakasTunnus(int asiakasTunnus) {
        this.asiakasTunnus = asiakasTunnus;
    }

    public int getLaskuTunnus() {
        return laskuTunnus;
    }

    public void setLaskuTunnus(int laskuTunnus) {
        this.laskuTunnus = laskuTunnus;
    }

    public int getToimiPisteTunnus() {
        return toimiPisteTunnus;
    }

    public void setToimiPisteTunnus(int toimiPisteTunnus) {
        this.toimiPisteTunnus = toimiPisteTunnus;
    }
}

package com.example.ohtuprojektiuus;

public class Toimipiste {
    /**
     * Toimipisteille on asetettu tunnus, nimi, osoite, postinumero ja postitoimipaikka.
     */
    public int toimipisteTunnus;
    public String toimipisteNimi;
    public String toimipisteOsoite;
    public String toimipistePostinro;
    public String toimipistePostitoimipaikka;
    public String toimipistePuhelin;

    /**
     * Get- ja setmetodit
     * @return
     */
    public int getToimipisteTunnus() {
        return toimipisteTunnus;
    }

    public String getToimipisteNimi() {
        return toimipisteNimi;
    }

    public String getToimipisteOsoite() {
        return toimipisteOsoite;
    }

    public String getToimipistePostinro() {
        return toimipistePostinro;
    }

    public String getToimipistePostitoimipaikka() {
        return toimipistePostitoimipaikka;
    }

    public String getToimipistePuhelin() {
        return toimipistePuhelin;
    }

    public void setToimipisteTunnus(int toimipisteTunnus) {
        this.toimipisteTunnus = toimipisteTunnus;
    }

    public void setToimipisteNimi(String toimipisteNimi) {
        this.toimipisteNimi = toimipisteNimi;
    }

    public void setToimipisteOsoite(String toimipisteOsoite) {
        this.toimipisteOsoite = toimipisteOsoite;
    }

    public void setToimipistePostinro(String toimipistePostinro) {
        this.toimipistePostinro = toimipistePostinro;
    }

    public void setToimipistePostitoimipaikka(String toimipistePostitoimipaikka) {
        this.toimipistePostitoimipaikka = toimipistePostitoimipaikka;
    }

    public void setToimipistePuhelin(String toimipistePuhelin) {
        this.toimipistePuhelin = toimipistePuhelin;
    }
}

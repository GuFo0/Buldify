package model.bean;

public class Psu {

    private int PsuID;
    private int PotenzaWatt;
    private String Certificazione;

    public Psu() {
    }

    public Psu(int PsuID, int PotenzaWatt, String Certificazione) {
        this.PsuID = PsuID;
        this.PotenzaWatt = PotenzaWatt;
        this.Certificazione = Certificazione;
    }

    public int getPsuID() {
        return PsuID;
    }

    public void setPsuID(int PsuID) {
        this.PsuID = PsuID;
    }

    public int getPotenzaWatt() {
        return PotenzaWatt;
    }

    public void setPotenzaWatt(int PotenzaWatt) {
        this.PotenzaWatt = PotenzaWatt;
    }

    public String getCertificazione() {
        return Certificazione;
    }

    public void setCertificazione(String Certificazione) {
        this.Certificazione = Certificazione;
    }

}

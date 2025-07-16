package model;

public class PSU extends Hardware {
    private int potenzaWatt;
    private String certificazione;


    public PSU() {
        super();
    }
    public PSU(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
               int potenzaWatt, String certificazione) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaHardware.PSU);
        this.potenzaWatt = potenzaWatt;
        this.certificazione = certificazione;
    }


    public int getPotenzaWatt() {
        return potenzaWatt;
    }

    public void setPotenzaWatt(int potenzaWatt) {
        this.potenzaWatt = potenzaWatt;
    }

    public String getCertificazione() {
        return certificazione;
    }

    public void setCertificazione(String certificazione) {
        this.certificazione = certificazione;
    }
}

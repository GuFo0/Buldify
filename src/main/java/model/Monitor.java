package model;

public class Monitor extends Periferica {
    private int frequenzaHz;
    private String risoluzione;
    private float dimensioneInch;

    public Monitor(){
        super();
    }
    public Monitor(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
                   int frequenzaHz, String risoluzione, float dimensioneInch) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaPeriferica.Monitor);
        this.frequenzaHz = frequenzaHz;
        this.risoluzione = risoluzione;
        this.dimensioneInch = dimensioneInch;
    }

    public int getFrequenzaHz() {
        return frequenzaHz;
    }

    public void setFrequenzaHz(int frequenzaHz) {
        this.frequenzaHz = frequenzaHz;
    }

    public String getRisoluzione() {
        return risoluzione;
    }

    public void setRisoluzione(String risoluzione) {
        this.risoluzione = risoluzione;
    }

    public float getDimensioneInch() {
        return dimensioneInch;
    }

    public void setDimensioneInch(float dimensioneInch) {
        this.dimensioneInch = dimensioneInch;
    }
}

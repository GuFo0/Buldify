package model;

public class RAM extends Hardware {
    private String tipo;
    private int dimensioneGB;
    private int frequenzaMHz;


    public RAM(){
        super();
    }
    public RAM(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
               String tipo, int dimensioneGB, int frequenzaMHz) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaHardware.RAM);
        this.tipo = tipo;
        this.dimensioneGB = dimensioneGB;
        this.frequenzaMHz = frequenzaMHz;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getDimensioneGB() {
        return dimensioneGB;
    }

    public void setDimensioneGB(int dimensioneGB) {
        this.dimensioneGB = dimensioneGB;
    }

    public int getFrequenzaMHz() {
        return frequenzaMHz;
    }

    public void setFrequenzaMHz(int frequenzaMHz) {
        this.frequenzaMHz = frequenzaMHz;
    }
}

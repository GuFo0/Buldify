package model;

public class GPU extends Hardware {
    private int vram;
    private int numeroCore;

    public GPU(){
        super();
    }
    public GPU(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
               int vram, int numeroCore) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaHardware.GPU);
        this.vram = vram;
        this.numeroCore = numeroCore;
    }

    public int getVram() {
        return vram;
    }

    public void setVram(int vram) {
        this.vram = vram;
    }

    public int getNumeroCore() {
        return numeroCore;
    }

    public void setNumeroCore(int numeroCore) {
        this.numeroCore = numeroCore;
    }
}

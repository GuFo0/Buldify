package model;

// GPU.java
public class GPU extends Prodotto {
    private int memoriaVRAM;
    private String tipoMemoria;
    private double frequenzaBase;
    private double frequenzaBoost;
    private int numeroCuda;

    public GPU() {}

    public GPU(String nome, String descrizione, double prezzo, String marca,
               int quantitaDisponibile, String immagine, int memoriaVRAM,
               String tipoMemoria, double frequenzaBase, double frequenzaBoost, int numeroCuda) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.memoriaVRAM = memoriaVRAM;
        this.tipoMemoria = tipoMemoria;
        this.frequenzaBase = frequenzaBase;
        this.frequenzaBoost = frequenzaBoost;
        this.numeroCuda = numeroCuda;
    }

    @Override
    public String getTipo() { return "GPU"; }

    // Getters e Setters specifici
    public int getMemoriaVRAM() { return memoriaVRAM; }
    public void setMemoriaVRAM(int memoriaVRAM) { this.memoriaVRAM = memoriaVRAM; }

    public String getTipoMemoria() { return tipoMemoria; }
    public void setTipoMemoria(String tipoMemoria) { this.tipoMemoria = tipoMemoria; }

    public double getFrequenzaBase() { return frequenzaBase; }
    public void setFrequenzaBase(double frequenzaBase) { this.frequenzaBase = frequenzaBase; }

    public double getFrequenzaBoost() { return frequenzaBoost; }
    public void setFrequenzaBoost(double frequenzaBoost) { this.frequenzaBoost = frequenzaBoost; }

    public int getNumeroCuda() { return numeroCuda; }
    public void setNumeroCuda(int numeroCuda) { this.numeroCuda = numeroCuda; }
}

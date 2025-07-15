package model;

// CPU.java
public class CPU extends Hardware {
    private String chipset;
    private double frequenza;
    private int numeroCore;
    private String socket;
    private int cache;

    public CPU(){
        super();
    }

    public CPU(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
               String chipset, double frequenza, int numeroCore, String socket, int cache) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, Hardware.CategoriaHardware.CPU);
        this.chipset = chipset;
        this.frequenza = frequenza;
        this.numeroCore = numeroCore;
        this.socket = socket;
        this.cache = cache;
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    public double getFrequenza() {
        return frequenza;
    }

    public void setFrequenza(double frequenza) {
        this.frequenza = frequenza;
    }

    public int getNumeroCore() {
        return numeroCore;
    }

    public void setNumeroCore(int numeroCore) {
        this.numeroCore = numeroCore;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    public int getCache() {
        return cache;
    }

    public void setCache(int cache) {
        this.cache = cache;
    }
}
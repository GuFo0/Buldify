package model;

// CPU.java
public class CPU extends Prodotto {
    private String socket;
    private int numeroCore;
    private double frequenza;
    private String architettura;
    
    public CPU() {}
    
    public CPU(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, String socket, 
               int numeroCore, double frequenza, String architettura) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.socket = socket;
        this.numeroCore = numeroCore;
        this.frequenza = frequenza;
        this.architettura = architettura;
    }
    
    @Override
    public String getTipo() { return "CPU"; }
    
    // Getters e Setters specifici
    public String getSocket() { return socket; }
    public void setSocket(String socket) { this.socket = socket; }
    
    public int getNumeroCore() { return numeroCore; }
    public void setNumeroCore(int numeroCore) { this.numeroCore = numeroCore; }
    
    public double getFrequenza() { return frequenza; }
    public void setFrequenza(double frequenza) { this.frequenza = frequenza; }
    
    public String getArchitettura() { return architettura; }
    public void setArchitettura(String architettura) { this.architettura = architettura; }
}
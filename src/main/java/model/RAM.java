package model;

// RAM.java
public class RAM extends Prodotto {
    private int capacita;
    private String tipo;
    private int frequenza;
    private String timing;
    private int numeroModuli;
    
    public RAM() {}
    
    public RAM(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int capacita, String tipo, 
               int frequenza, String timing, int numeroModuli) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.capacita = capacita;
        this.tipo = tipo;
        this.frequenza = frequenza;
        this.timing = timing;
        this.numeroModuli = numeroModuli;
    }
    
    @Override
    public String getTipo() { return "RAM"; }
    
    // Getters e Setters specifici
    public int getCapacita() { return capacita; }
    public void setCapacita(int capacita) { this.capacita = capacita; }
    
    public String getTipoRAM() { return tipo; }
    public void setTipoRAM(String tipo) { this.tipo = tipo; }
    
    public int getFrequenza() { return frequenza; }
    public void setFrequenza(int frequenza) { this.frequenza = frequenza; }
    
    public String getTiming() { return timing; }
    public void setTiming(String timing) { this.timing = timing; }
    
    public int getNumeroModuli() { return numeroModuli; }
    public void setNumeroModuli(int numeroModuli) { this.numeroModuli = numeroModuli; }
}
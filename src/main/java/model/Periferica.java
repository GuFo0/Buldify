package model;

// Periferica.java (classe astratta per periferiche)
public abstract class Periferica extends Prodotto {
    protected String connettivita;
    
    public Periferica() {}
    
    public Periferica(String nome, String descrizione, double prezzo, String marca, 
                      int quantitaDisponibile, String immagine, String connettivita) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.connettivita = connettivita;
    }
    
    public String getConnettivita() { return connettivita; }
    public void setConnettivita(String connettivita) { this.connettivita = connettivita; }
}
package model;

// Tastiera.java
public class Tastiera extends Periferica {
    private String tipoSwitch;
    private boolean meccanica;
    private boolean retroilluminata;
    private String layout;
    
    public Tastiera() {}
    
    public Tastiera(String nome, String descrizione, double prezzo, String marca, 
                    int quantitaDisponibile, String immagine, String connettivita, 
                    String tipoSwitch, boolean meccanica, boolean retroilluminata, String layout) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.tipoSwitch = tipoSwitch;
        this.meccanica = meccanica;
        this.retroilluminata = retroilluminata;
        this.layout = layout;
    }
    
    @Override
    public String getTipo() { return "Tastiera"; }
    
    // Getters e Setters specifici
    public String getTipoSwitch() { return tipoSwitch; }
    public void setTipoSwitch(String tipoSwitch) { this.tipoSwitch = tipoSwitch; }
    
    public boolean isMeccanica() { return meccanica; }
    public void setMeccanica(boolean meccanica) { this.meccanica = meccanica; }
    
    public boolean isRetroilluminata() { return retroilluminata; }
    public void setRetroilluminata(boolean retroilluminata) { this.retroilluminata = retroilluminata; }
    
    public String getLayout() { return layout; }
    public void setLayout(String layout) { this.layout = layout; }
}
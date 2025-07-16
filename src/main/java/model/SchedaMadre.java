package model;

public class SchedaMadre extends Hardware {
    public enum Formato { E_ATX, ATX, MICRO_ATX, MINI_ATX }

    private String socket;
    private Formato formato;


    public SchedaMadre() {
        super();
    }
    public SchedaMadre(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
                       String socket, Formato formato) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaHardware.SchedaMadre);
        this.socket = socket;
        this.formato = formato;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    public Formato getFormato() {
        return formato;
    }

    public void setFormato(Formato formato) {
        this.formato = formato;
    }
}

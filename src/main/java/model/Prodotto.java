package model;

// Prodotto.java (classe astratta per tutti i componenti)
public class Prodotto {
    private int id;
    private String nome;
    private String descrizione;
    private double prezzo;
    private String marca;
    private int quantita;
    private Double sconto;
    private String immagine;
    private CategoriaProdotto categoriaProdotto;
    public enum CategoriaProdotto{HARDWARE, PERIFERICA};

    // Costruttori
    public Prodotto() {}

    public Prodotto(String nome, String descrizione, double prezzo, String marca,
                    int quantita, String immagine, Double sconto, CategoriaProdotto categoriaProdotto) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.marca = marca;
        this.quantita = quantita;
        this.immagine = immagine;
        this.sconto = sconto;
        this.categoriaProdotto = categoriaProdotto;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public double getPrezzo() { return prezzo; }
    public void setPrezzo(double prezzo) { this.prezzo = prezzo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }

    public String getImmagine() { return immagine; }
    public void setImmagine(String immagine) { this.immagine = immagine; }

    public Double getSconto() {
        return sconto;
    }

    public void setSconto(Double sconto) {
        this.sconto = sconto;
    }

    public CategoriaProdotto getCategoriaProdotto() {
        return categoriaProdotto;
    }

    public void setCategoriaProdotto(CategoriaProdotto categoriaProdotto) {
        this.categoriaProdotto = categoriaProdotto;
    }
}

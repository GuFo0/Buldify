package model;

// Prodotto.java (classe astratta per tutti i componenti)
public abstract class Prodotto {
    protected int id;
    protected String nome;
    protected String descrizione;
    protected double prezzo;
    protected String marca;
    protected int quantitaDisponibile;
    protected String immagine;

    // Costruttori
    public Prodotto() {}

    public Prodotto(String nome, String descrizione, double prezzo, String marca,
                    int quantitaDisponibile, String immagine) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.marca = marca;
        this.quantitaDisponibile = quantitaDisponibile;
        this.immagine = immagine;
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

    public int getQuantitaDisponibile() { return quantitaDisponibile; }
    public void setQuantitaDisponibile(int quantitaDisponibile) { this.quantitaDisponibile = quantitaDisponibile; }

    public String getImmagine() { return immagine; }
    public void setImmagine(String immagine) { this.immagine = immagine; }

    public abstract String getTipo();
}


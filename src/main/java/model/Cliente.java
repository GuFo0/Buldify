package model;

// Cliente.java
public class Cliente {
    private int id;
    private String nome;
    private String cognome;
    private String email;
    private String password;
    private String indirizzo;
    private java.sql.Date dataNascita;

    // Costruttori
    public Cliente() {}

    public Cliente(String nome, String cognome, String email, String password,
                   String indirizzo, java.sql.Date dataNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.password = password;
        this.indirizzo = indirizzo;
        this.dataNascita = dataNascita;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getIndirizzo() { return indirizzo; }
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }

    public java.sql.Date getDataNascita() { return dataNascita; }
    public void setDataNascita(java.sql.Date dataNascita) { this.dataNascita = dataNascita; }
}


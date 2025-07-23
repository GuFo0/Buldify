package model.bean;

public class Cliente {

    private int ClienteID;
    private String Nome;
    private String Cognome;
    private String Email;
    private String Telefono;
    private String PasswordHash;
    private String Indirizzo;
    private String CAP;

    public Cliente() {
    }

    public Cliente(String Nome, String Cognome, String Email, String Telefono, String PasswordHash, String Indirizzo, String CAP) {
        this.Nome = Nome;
        this.Cognome = Cognome;
        this.Email = Email;
        this.Telefono = Telefono;
        this.PasswordHash = PasswordHash;
        this.Indirizzo = Indirizzo;
        this.CAP = CAP;
    }

    public int getClienteID() {
        return ClienteID;
    }

    public void setClienteID(int ClienteID) {
        this.ClienteID = ClienteID;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getCognome() {
        return Cognome;
    }

    public void setCognome(String Cognome) {
        this.Cognome = Cognome;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getPasswordHash() {
        return PasswordHash;
    }

    public void setPasswordHash(String PasswordHash) {
        this.PasswordHash = PasswordHash;
    }

    public String getIndirizzo() {
        return Indirizzo;
    }

    public void setIndirizzo(String Indirizzo) {
        this.Indirizzo = Indirizzo;
    }

    public String getCap() {
        return CAP;
    }

    public void setCap(String CAP) {
        this.CAP = CAP;
    }

}

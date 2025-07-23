package model.bean;

// Un DTO che "appiattisce" la gerarchia Prodotto -> Hardware/Periferica -> CPU/GPU...
// per un facile utilizzo nella vista (JSP).
public class ProdottoDettagliato extends Prodotto {

    // Campi specifici delle specializzazioni
    private String socket;
    private String formato;
    // Aggiungi qui altri campi di cui hai bisogno per la compatibilità
    // Esempio: private String ramType;

    public ProdottoDettagliato(Prodotto p) {
        // Copia tutti i campi dalla classe base Prodotto
        super(p.getNome(), p.getDescrizione(), p.getPrezzo(), p.getMarca(), p.getQuantita(), p.getSconto(), p.getImmaginePath(), p.getCategoriaProdotto());
        this.setProdottoID(p.getProdottoID());
    }

    // Getters e Setters per i nuovi campi
    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }
}
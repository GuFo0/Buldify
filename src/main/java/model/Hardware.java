package model;

public class Hardware extends Prodotto{
    private CategoriaHardware categoriaHardware;
    public enum CategoriaHardware{CPU, GPU, RAM, PSU, SchedaMadre, CasePC, Archiviazione};

    public Hardware(){
        super();
    }

    public Hardware(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine,
                    Double sconto, CategoriaHardware categoriaHardware) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaProdotto.HARDWARE);
        this.categoriaHardware = categoriaHardware;
    }

    public CategoriaHardware getCategoriaHardware() {
        return categoriaHardware;
    }

    public void setCategoriaHardware(CategoriaHardware categoriaHardware) {
        this.categoriaHardware = categoriaHardware;
    }
}

package model;

// SchedaMadre.java
public class SchedaMadre extends Prodotto {
    private String socket;
    private String chipset;
    private String formatoScheda;
    private int slotRAM;
    private int maxRAM;
    private boolean wifiIntegrato;

    public SchedaMadre() {}

    public SchedaMadre(String nome, String descrizione, double prezzo, String marca,
                       int quantitaDisponibile, String immagine, String socket, String chipset,
                       String formatoScheda, int slotRAM, int maxRAM, boolean wifiIntegrato) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.socket = socket;
        this.chipset = chipset;
        this.formatoScheda = formatoScheda;
        this.slotRAM = slotRAM;
        this.maxRAM = maxRAM;
        this.wifiIntegrato = wifiIntegrato;
    }

    @Override
    public String getTipo() { return "SchedaMadre"; }

    // Getters e Setters specifici
    public String getSocket() { return socket; }
    public void setSocket(String socket) { this.socket = socket; }

    public String getChipset() { return chipset; }
    public void setChipset(String chipset) { this.chipset = chipset; }

    public String getFormatoScheda() { return formatoScheda; }
    public void setFormatoScheda(String formatoScheda) { this.formatoScheda = formatoScheda; }

    public int getSlotRAM() { return slotRAM; }
    public void setSlotRAM(int slotRAM) { this.slotRAM = slotRAM; }

    public int getMaxRAM() { return maxRAM; }
    public void setMaxRAM(int maxRAM) { this.maxRAM = maxRAM; }

    public boolean isWifiIntegrato() { return wifiIntegrato; }
    public void setWifiIntegrato(boolean wifiIntegrato) { this.wifiIntegrato = wifiIntegrato; }
}

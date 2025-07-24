package model.bean; // O il tuo package corretto

import model.bean.Prodotto;

/**
 * Un DTO (Data Transfer Object) che "appiattisce" la gerarchia dei prodotti
 * per un facile utilizzo nelle viste (JSP). Contiene sia i dati base del Prodotto
 * sia tutti i possibili campi specifici delle sue specializzazioni.
 * I campi non pertinenti per un dato prodotto saranno null.
 */
public class ProdottoDettagliato {

    // Oggetto Prodotto base incapsulato (approccio a composizione, più robusto)
    private Prodotto prodotto;

    // Campi di categoria per un facile controllo nella JSP
    private String categoriaHardware; // Es. "CPU", "GPU"
    private String categoriaPeriferica; // Es. "Mouse", "Monitor"

    // --- Campi Specifici per HARDWARE ---

    // CPU
    private String chipset;
    private float frequenzaGHz;
    private int core;
    private String socket; // Usato sia da CPU che da SchedaMadre
    private int cache;


    // GPU
    private int vramGB;
    private int numeroCore;

    // RAM
    private String ramTipo; // Alias: ram.Tipo AS RamTipo
    private int dimensioneGB;
    private int frequenzaMHz;

    // PSU
    private int potenzaWatt;
    private String certificazione;

    // SchedaMadre
    private String formato; // Usato sia da SchedaMadre che da CasePC

    // CasePC
    private boolean isRGB;

    // Archiviazione
    private int capacitaGB;
    private int velocitaMbs;
    private String archiviazioneTipo; // Alias: a.Tipo AS ArchiviazioneTipo

    // --- Campi Specifici per PERIFERICHE ---

    // Mouse
    private int tasti;
    private int dpi;

    // Tastiera
    private String taglia;
    private String tastieraTipo; // Alias: t.Tipo AS TastieraTipo

    // Monitor
    private int frequenzaHz;
    private String risoluzione;
    private float dimensioneInch;

    // Cuffie
    private String cuffieTipo; // Alias: cuf.Tipo AS CuffieTipo

    /**
     * Costruttore che prende un oggetto Prodotto base.
     * @param p L'oggetto Prodotto da incapsulare.
     */
    public ProdottoDettagliato(Prodotto p) {
        this.prodotto = p;
    }

    // --- Getters e Setters ---

    public Prodotto getProdotto() {
        return prodotto;
    }

    public void setProdotto(Prodotto prodotto) {
        this.prodotto = prodotto;
    }

    public String getCategoriaHardware() {
        return categoriaHardware;
    }

    public void setCategoriaHardware(String categoriaHardware) {
        this.categoriaHardware = categoriaHardware;
    }

    public String getCategoriaPeriferica() {
        return categoriaPeriferica;
    }

    public void setCategoriaPeriferica(String categoriaPeriferica) {
        this.categoriaPeriferica = categoriaPeriferica;
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    public float getFrequenzaGHz() {
        return frequenzaGHz;
    }

    public void setFrequenzaGHz(float frequenzaGHz) {
        this.frequenzaGHz = frequenzaGHz;
    }

    public int getCore() {
        return core;
    }

    public void setCore(int core) {
        this.core = core;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    public int getVramGB() {
        return vramGB;
    }

    public void setVramGB(int vramGB) {
        this.vramGB = vramGB;
    }

    public int getNumeroCore() {
        return numeroCore;
    }

    public void setNumeroCore(int numeroCore) {
        this.numeroCore = numeroCore;
    }

    public String getRamTipo() {
        return ramTipo;
    }

    public void setRamTipo(String ramTipo) {
        this.ramTipo = ramTipo;
    }

    public int getDimensioneGB() {
        return dimensioneGB;
    }

    public void setDimensioneGB(int dimensioneGB) {
        this.dimensioneGB = dimensioneGB;
    }

    public int getFrequenzaMHz() {
        return frequenzaMHz;
    }

    public void setFrequenzaMHz(int frequenzaMHz) {
        this.frequenzaMHz = frequenzaMHz;
    }

    public int getPotenzaWatt() {
        return potenzaWatt;
    }

    public void setPotenzaWatt(int potenzaWatt) {
        this.potenzaWatt = potenzaWatt;
    }

    public String getCertificazione() {
        return certificazione;
    }

    public void setCertificazione(String certificazione) {
        this.certificazione = certificazione;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public boolean isRGB() {
        return isRGB;
    }

    public void setRGB(boolean RGB) {
        isRGB = RGB;
    }

    public int getCapacitaGB() {
        return capacitaGB;
    }

    public void setCapacitaGB(int capacitaGB) {
        this.capacitaGB = capacitaGB;
    }

    public int getVelocitaMbs() {
        return velocitaMbs;
    }

    public void setVelocitaMbs(int velocitaMbs) {
        this.velocitaMbs = velocitaMbs;
    }

    public String getArchiviazioneTipo() {
        return archiviazioneTipo;
    }

    public void setArchiviazioneTipo(String archiviazioneTipo) {
        this.archiviazioneTipo = archiviazioneTipo;
    }

    public int getTasti() {
        return tasti;
    }

    public void setTasti(int tasti) {
        this.tasti = tasti;
    }

    public int getDpi() {
        return dpi;
    }

    public void setDpi(int dpi) {
        this.dpi = dpi;
    }

    public String getTaglia() {
        return taglia;
    }

    public void setTaglia(String taglia) {
        this.taglia = taglia;
    }

    public String getTastieraTipo() {
        return tastieraTipo;
    }

    public void setTastieraTipo(String tastieraTipo) {
        this.tastieraTipo = tastieraTipo;
    }

    public int getFrequenzaHz() {
        return frequenzaHz;
    }

    public void setFrequenzaHz(int frequenzaHz) {
        this.frequenzaHz = frequenzaHz;
    }

    public String getRisoluzione() {
        return risoluzione;
    }

    public void setRisoluzione(String risoluzione) {
        this.risoluzione = risoluzione;
    }

    public float getDimensioneInch() {
        return dimensioneInch;
    }

    public void setDimensioneInch(float dimensioneInch) {
        this.dimensioneInch = dimensioneInch;
    }

    public String getCuffieTipo() {
        return cuffieTipo;
    }

    public void setCuffieTipo(String cuffieTipo) {
        this.cuffieTipo = cuffieTipo;
    }

    public int getCache() {
        return cache;
    }

    public void setCache(int cache) {
        this.cache = cache;
    }
}
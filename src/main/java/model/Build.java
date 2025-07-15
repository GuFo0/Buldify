package model;

// Build.java (Configurazione personalizzata)
public class Build {
    private int id;
    private String nome;
    private String descrizione;
    private boolean pubblica;
    private int clienteId;
    private double prezzoTotale;
    private java.sql.Timestamp dataCreazione;

    // Componenti della build
    private int cpuId;
    private int gpuId;
    private int ramId;
    private int schedaMadreId;
    private int psuId;
    private int casePCId;
    private int ssdId;
    private int hddId;

    // Costruttori
    public Build() {}

    public Build(String nome, String descrizione, boolean pubblica, int clienteId) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.pubblica = pubblica;
        this.clienteId = clienteId;
        this.dataCreazione = new java.sql.Timestamp(System.currentTimeMillis());
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public boolean isPubblica() { return pubblica; }
    public void setPubblica(boolean pubblica) { this.pubblica = pubblica; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public double getPrezzoTotale() { return prezzoTotale; }
    public void setPrezzoTotale(double prezzoTotale) { this.prezzoTotale = prezzoTotale; }

    public java.sql.Timestamp getDataCreazione() { return dataCreazione; }
    public void setDataCreazione(java.sql.Timestamp dataCreazione) { this.dataCreazione = dataCreazione; }

    // Componenti
    public int getCpuId() { return cpuId; }
    public void setCpuId(int cpuId) { this.cpuId = cpuId; }

    public int getGpuId() { return gpuId; }
    public void setGpuId(int gpuId) { this.gpuId = gpuId; }

    public int getRamId() { return ramId; }
    public void setRamId(int ramId) { this.ramId = ramId; }

    public int getSchedaMadreId() { return schedaMadreId; }
    public void setSchedaMadreId(int schedaMadreId) { this.schedaMadreId = schedaMadreId; }

    public int getPsuId() { return psuId; }
    public void setPsuId(int psuId) { this.psuId = psuId; }

    public int getCasePCId() { return casePCId; }
    public void setCasePCId(int casePCId) { this.casePCId = casePCId; }

    public int getSsdId() { return ssdId; }
    public void setSsdId(int ssdId) { this.ssdId = ssdId; }

    public int getHddId() { return hddId; }
    public void setHddId(int hddId) { this.hddId = hddId; }
}

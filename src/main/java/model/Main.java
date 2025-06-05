// ========================= ENTITÀ MODEL =========================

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

// CPU.java
public class CPU extends Prodotto {
    private String socket;
    private int numeroCore;
    private double frequenza;
    private String architettura;
    
    public CPU() {}
    
    public CPU(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, String socket, 
               int numeroCore, double frequenza, String architettura) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.socket = socket;
        this.numeroCore = numeroCore;
        this.frequenza = frequenza;
        this.architettura = architettura;
    }
    
    @Override
    public String getTipo() { return "CPU"; }
    
    // Getters e Setters specifici
    public String getSocket() { return socket; }
    public void setSocket(String socket) { this.socket = socket; }
    
    public int getNumeroCore() { return numeroCore; }
    public void setNumeroCore(int numeroCore) { this.numeroCore = numeroCore; }
    
    public double getFrequenza() { return frequenza; }
    public void setFrequenza(double frequenza) { this.frequenza = frequenza; }
    
    public String getArchitettura() { return architettura; }
    public void setArchitettura(String architettura) { this.architettura = architettura; }
}

// GPU.java
public class GPU extends Prodotto {
    private int memoriaVRAM;
    private String tipoMemoria;
    private double frequenzaBase;
    private double frequenzaBoost;
    private int numeroCuda;
    
    public GPU() {}
    
    public GPU(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int memoriaVRAM, 
               String tipoMemoria, double frequenzaBase, double frequenzaBoost, int numeroCuda) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.memoriaVRAM = memoriaVRAM;
        this.tipoMemoria = tipoMemoria;
        this.frequenzaBase = frequenzaBase;
        this.frequenzaBoost = frequenzaBoost;
        this.numeroCuda = numeroCuda;
    }
    
    @Override
    public String getTipo() { return "GPU"; }
    
    // Getters e Setters specifici
    public int getMemoriaVRAM() { return memoriaVRAM; }
    public void setMemoriaVRAM(int memoriaVRAM) { this.memoriaVRAM = memoriaVRAM; }
    
    public String getTipoMemoria() { return tipoMemoria; }
    public void setTipoMemoria(String tipoMemoria) { this.tipoMemoria = tipoMemoria; }
    
    public double getFrequenzaBase() { return frequenzaBase; }
    public void setFrequenzaBase(double frequenzaBase) { this.frequenzaBase = frequenzaBase; }
    
    public double getFrequenzaBoost() { return frequenzaBoost; }
    public void setFrequenzaBoost(double frequenzaBoost) { this.frequenzaBoost = frequenzaBoost; }
    
    public int getNumeroCuda() { return numeroCuda; }
    public void setNumeroCuda(int numeroCuda) { this.numeroCuda = numeroCuda; }
}

// RAM.java
public class RAM extends Prodotto {
    private int capacita;
    private String tipo;
    private int frequenza;
    private String timing;
    private int numeroModuli;
    
    public RAM() {}
    
    public RAM(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int capacita, String tipo, 
               int frequenza, String timing, int numeroModuli) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.capacita = capacita;
        this.tipo = tipo;
        this.frequenza = frequenza;
        this.timing = timing;
        this.numeroModuli = numeroModuli;
    }
    
    @Override
    public String getTipo() { return "RAM"; }
    
    // Getters e Setters specifici
    public int getCapacita() { return capacita; }
    public void setCapacita(int capacita) { this.capacita = capacita; }
    
    public String getTipoRAM() { return tipo; }
    public void setTipoRAM(String tipo) { this.tipo = tipo; }
    
    public int getFrequenza() { return frequenza; }
    public void setFrequenza(int frequenza) { this.frequenza = frequenza; }
    
    public String getTiming() { return timing; }
    public void setTiming(String timing) { this.timing = timing; }
    
    public int getNumeroModuli() { return numeroModuli; }
    public void setNumeroModuli(int numeroModuli) { this.numeroModuli = numeroModuli; }
}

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

// PSU.java (Alimentatore)
public class PSU extends Prodotto {
    private int potenza;
    private String certificazione;
    private boolean modulare;
    
    public PSU() {}
    
    public PSU(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int potenza, 
               String certificazione, boolean modulare) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.potenza = potenza;
        this.certificazione = certificazione;
        this.modulare = modulare;
    }
    
    @Override
    public String getTipo() { return "PSU"; }
    
    // Getters e Setters specifici
    public int getPotenza() { return potenza; }
    public void setPotenza(int potenza) { this.potenza = potenza; }
    
    public String getCertificazione() { return certificazione; }
    public void setCertificazione(String certificazione) { this.certificazione = certificazione; }
    
    public boolean isModulare() { return modulare; }
    public void setModulare(boolean modulare) { this.modulare = modulare; }
}

// CasePC.java
public class CasePC extends Prodotto {
    private String formato;
    private String materiale;
    private boolean finestraLaterale;
    private int numeroVentole;
    
    public CasePC() {}
    
    public CasePC(String nome, String descrizione, double prezzo, String marca, 
                  int quantitaDisponibile, String immagine, String formato, 
                  String materiale, boolean finestraLaterale, int numeroVentole) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibili, immagine);
        this.formato = formato;
        this.materiale = materiale;
        this.finestraLaterale = finestraLaterale;
        this.numeroVentole = numeroVentole;
    }
    
    @Override
    public String getTipo() { return "CasePC"; }
    
    // Getters e Setters specifici
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    
    public String getMateriale() { return materiale; }
    public void setMateriale(String materiale) { this.materiale = materiale; }
    
    public boolean isFinestraLaterale() { return finestraLaterale; }
    public void setFinestraLaterale(boolean finestraLaterale) { this.finestraLaterale = finestraLaterale; }
    
    public int getNumeroVentole() { return numeroVentole; }
    public void setNumeroVentole(int numeroVentole) { this.numeroVentole = numeroVentole; }
}

// SSD.java
public class SSD extends Prodotto {
    private int capacita;
    private String interfaccia;
    private String formFactor;
    private int velocitaLettura;
    private int velocitaScrittura;
    
    public SSD() {}
    
    public SSD(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int capacita, String interfaccia, 
               String formFactor, int velocitaLettura, int velocitaScrittura) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.capacita = capacita;
        this.interfaccia = interfaccia;
        this.formFactor = formFactor;
        this.velocitaLettura = velocitaLettura;
        this.velocitaScrittura = velocitaScrittura;
    }
    
    @Override
    public String getTipo() { return "SSD"; }
    
    // Getters e Setters specifici
    public int getCapacita() { return capacita; }
    public void setCapacita(int capacita) { this.capacita = capacita; }
    
    public String getInterfaccia() { return interfaccia; }
    public void setInterfaccia(String interfaccia) { this.interfaccia = interfaccia; }
    
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String formFactor) { this.formFactor = formFactor; }
    
    public int getVelocitaLettura() { return velocitaLettura; }
    public void setVelocitaLettura(int velocitaLettura) { this.velocitaLettura = velocitaLettura; }
    
    public int getVelocitaScrittura() { return velocitaScrittura; }
    public void setVelocitaScrittura(int velocitaScrittura) { this.velocitaScrittura = velocitaScrittura; }
}

// HDD.java
public class HDD extends Prodotto {
    private int capacita;
    private int rpm;
    private int cache;
    private String interfaccia;
    
    public HDD() {}
    
    public HDD(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int capacita, int rpm, 
               int cache, String interfaccia) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.capacita = capacita;
        this.rpm = rpm;
        this.cache = cache;
        this.interfaccia = interfaccia;
    }
    
    @Override
    public String getTipo() { return "HDD"; }
    
    // Getters e Setters specifici
    public int getCapacita() { return capacita; }
    public void setCapacita(int capacita) { this.capacita = capacita; }
    
    public int getRpm() { return rpm; }
    public void setRpm(int rpm) { this.rpm = rpm; }
    
    public int getCache() { return cache; }
    public void setCache(int cache) { this.cache = cache; }
    
    public String getInterfaccia() { return interfaccia; }
    public void setInterfaccia(String interfaccia) { this.interfaccia = interfaccia; }
}

// Periferica.java (classe astratta per periferiche)
public abstract class Periferica extends Prodotto {
    protected String connettivita;
    
    public Periferica() {}
    
    public Periferica(String nome, String descrizione, double prezzo, String marca, 
                      int quantitaDisponibile, String immagine, String connettivita) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.connettivita = connettivita;
    }
    
    public String getConnettivita() { return connettivita; }
    public void setConnettivita(String connettivita) { this.connettivita = connettivita; }
}

// Monitor.java
public class Monitor extends Periferica {
    private double dimensione;
    private String risoluzione;
    private int refreshRate;
    private String pannello;
    
    public Monitor() {}
    
    public Monitor(String nome, String descrizione, double prezzo, String marca, 
                   int quantitaDisponibile, String immagine, String connettivita, 
                   double dimensione, String risoluzione, int refreshRate, String pannello) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.dimensione = dimensione;
        this.risoluzione = risoluzione;
        this.refreshRate = refreshRate;
        this.pannello = pannello;
    }
    
    @Override
    public String getTipo() { return "Monitor"; }
    
    // Getters e Setters specifici
    public double getDimensione() { return dimensione; }
    public void setDimensione(double dimensione) { this.dimensione = dimensione; }
    
    public String getRisoluzione() { return risoluzione; }
    public void setRisoluzione(String risoluzione) { this.risoluzione = risoluzione; }
    
    public int getRefreshRate() { return refreshRate; }
    public void setRefreshRate(int refreshRate) { this.refreshRate = refreshRate; }
    
    public String getPannello() { return pannello; }
    public void setPannello(String pannello) { this.pannello = pannello; }
}

// Mouse.java
public class Mouse extends Periferica {
    private int dpi;
    private int numeroPulsanti;
    private boolean gaming;
    
    public Mouse() {}
    
    public Mouse(String nome, String descrizione, double prezzo, String marca, 
                 int quantitaDisponibile, String immagine, String connettivita, 
                 int dpi, int numeroPulsanti, boolean gaming) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.dpi = dpi;
        this.numeroPulsanti = numeroPulsanti;
        this.gaming = gaming;
    }
    
    @Override
    public String getTipo() { return "Mouse"; }
    
    // Getters e Setters specifici
    public int getDpi() { return dpi; }
    public void setDpi(int dpi) { this.dpi = dpi; }
    
    public int getNumeroPulsanti() { return numeroPulsanti; }
    public void setNumeroPulsanti(int numeroPulsanti) { this.numeroPulsanti = numeroPulsanti; }
    
    public boolean isGaming() { return gaming; }
    public void setGaming(boolean gaming) { this.gaming = gaming; }
}

// Tastiera.java
public class Tastiera extends Periferica {
    private String tipoSwitch;
    private boolean meccanica;
    private boolean retroilluminata;
    private String layout;
    
    public Tastiera() {}
    
    public Tastiera(String nome, String descrizione, double prezzo, String marca, 
                    int quantitaDisponibile, String immagine, String connettivita, 
                    String tipoSwitch, boolean meccanica, boolean retroilluminata, String layout) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.tipoSwitch = tipoSwitch;
        this.meccanica = meccanica;
        this.retroilluminata = retroilluminata;
        this.layout = layout;
    }
    
    @Override
    public String getTipo() { return "Tastiera"; }
    
    // Getters e Setters specifici
    public String getTipoSwitch() { return tipoSwitch; }
    public void setTipoSwitch(String tipoSwitch) { this.tipoSwitch = tipoSwitch; }
    
    public boolean isMeccanica() { return meccanica; }
    public void setMeccanica(boolean meccanica) { this.meccanica = meccanica; }
    
    public boolean isRetroilluminata() { return retroilluminata; }
    public void setRetroilluminata(boolean retroilluminata) { this.retroilluminata = retroilluminata; }
    
    public String getLayout() { return layout; }
    public void setLayout(String layout) { this.layout = layout; }
}

// Cuffie.java
public class Cuffie extends Periferica {
    private String tipoCuffie;
    private boolean microfono;
    private int impedenza;
    private String driver;
    
    public Cuffie() {}
    
    public Cuffie(String nome, String descrizione, double prezzo, String marca, 
                  int quantitaDisponibile, String immagine, String connettivita, 
                  String tipoCuffie, boolean microfono, int impedenza, String driver) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.tipoCuffie = tipoCuffie;
        this.microfono = microfono;
        this.impedenza = impedenza;
        this.driver = driver;
    }
    
    @Override
    public String getTipo() { return "Cuffie"; }
    
    // Getters e Setters specifici
    public String getTipoCuffie() { return tipoCuffie; }
    public void setTipoCuffie(String tipoCuffie) { this.tipoCuffie = tipoCuffie; }
    
    public boolean isMicrofono() { return microfono; }
    public void setMicrofono(boolean microfono) { this.microfono = microfono; }
    
    public int getImpedenza() { return impedenza; }
    public void setImpedenza(int impedenza) { this.impedenza = impedenza; }
    
    public String getDriver() { return driver; }
    public void setDriver(String driver) { this.driver = driver; }
}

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

// Carrello.java
public class Carrello {
    private int id;
    private int clienteId;
    private java.sql.Timestamp dataCreazione;
    private java.sql.Timestamp dataModifica;
    
    public Carrello() {}
    
    public Carrello(int clienteId) {
        this.clienteId = clienteId;
        this.dataCreazione = new java.sql.Timestamp(System.currentTimeMillis());
        this.dataModifica = this.dataCreazione;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    
    public java.sql.Timestamp getDataCreazione() { return dataCreazione; }
    public void setDataCreazione(java.sql.Timestamp dataCreazione) { this.dataCreazione = dataCreazione; }
    
    public java.sql.Timestamp getDataModifica() { return dataModifica; }
    public void setDataModifica(java.sql.Timestamp dataModifica) { this.dataModifica = dataModifica; }
}

// Presenza.java (Elemento del carrello)
public class Presenza {
    private int id;
    private int carrelloId;
    private int prodottoId;
    private int quantita;
    private String tipoProdotto;
    
    public Presenza() {}
    
    public Presenza(int carrelloId, int prodottoId, int quantita, String tipoProdotto) {
        this.carrelloId = carrelloId;
        this.prodottoId = prodottoId;
        this.quantita = quantita;
        this.tipoProdotto = tipoProdotto;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getCarrelloId() { return carrelloId; }
    public void setCarrelloId(int carrelloId) { this.carrelloId = carrelloId; }
    
    public int getProdottoId() { return prodottoId; }
    public void setProdottoId(int prodottoId) { this.prodottoId = prodottoId; }
    
    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }
    
    public String getTipoProdotto() { return tipoProdotto; }
    public void setTipoProdotto(String tipoProdotto) { this.tipoProdotto = tipoProdotto; }
}

// Ordine.java
public class Ordine {
    private int id;
    private int clienteId;
    private double totale;
    private String stato;
    private String metodoPagamento;
    private String indirizzoSpedizione;
    private java.sql.Timestamp dataOrdine;
    private java.sql.Timestamp dataSpedizione;
    
    public Ordine() {}
    
    public Ordine(int clienteId, double totale, String metodoPagamento, String indirizzoSpedizione) {
        this.clienteId = clienteId;
        this.totale = totale;
        this.metodoPagamento = metodoPagamento;
        this.indirizzoSpedizione = indirizzoSpedizione;
        this.stato = "In elaborazione";
        this.dataOrdine = new java.sql.Timestamp(System.currentTimeMillis());
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    
    public double getTotale() { return totale; }
    public void setTotale(double totale) { this.totale = totale; }
    
    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }
    
    public String getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(String metodoPagamento) { this.metodoPagamento = metodoPagamento; }
    
    public String getIndirizzoSpedizione() { return indirizzoSpedizione; }
    public void setIndirizzoSpedizione(String indirizzoSpedizione) { this.indirizzoSpedizione = indirizzoSpedizione; }
    
    public java.sql.Timestamp getDataOrdine() { return dataOrdine; }
    public void setDataOrdine(java.sql.Timestamp dataOrdine) { this.dataOrdine = dataOrdine; }
    
    public java.sql.Timestamp getDataSpedizione() { return dataSpedizione; }
    public void setDataSpedizione(java.sql.Timestamp dataSpedizione) { this.dataSpedizione = dataSpedizione; }
}

// Acquisto.java (Dettaglio prodotti nell'ordine)
public class Acquisto {
    private int id;
    private int ordineId;
    private int prodottoId;
    private String tipoProdotto;
    private int quantita;
    private double prezzoUnitario;
    
    public Acquisto() {}
    
    public Acquisto(int ordineId, int prodottoId, String tipoProdotto, int quantita, double prezzoUnitario) {
        this.ordineId = ordineId;
        this.prodottoId = prodottoId;
        this.tipoProdotto = tipoProdotto;
        this.quantita = quantita;
        this.prezzoUnitario = prezzoUnitario;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getOrdineId() { return ordineId; }
    public void setOrdineId(int ordineId) { this.ordineId = ordineId; }
    
    public int getProdottoId() { return prodottoId; }
    public void setProdottoId(int prodottoId) { this.prodottoId = prodottoId; }
    
    public String getTipoProdotto() { return tipoProdotto; }
    public void setTipoProdotto(String tipoProdotto) { this.tipoProdotto = tipoProdotto; }
    
    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }
    
    public double getPrezzoUnitario() { return prezzoUnitario; }
    public void setPrezzoUnitario(double prezzoUnitario) { this.prezzoUnitario = prezzoUnitario; }
    
    public double getSubtotale() {
        return quantita * prezzoUnitario;
    }
}

// ========================= CLASSI DAO =========================

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DatabaseConnection.java
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/buildify";
    private static final String USERNAME = "your_username";
    private static final String PASSWORD = "your_password";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}

// ClienteDAO.java
public class ClienteDAO {
    
    public void inserisciCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO Cliente (nome, cognome, email, password, indirizzo, dataNascita) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCognome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getPassword());
            stmt.setString(5, cliente.getIndirizzo());
            stmt.setDate(6, cliente.getDataNascita());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cliente.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public Cliente trovaClientePerEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE email = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("id"));
                    cliente.setNome(rs.getString("nome"));
                    cliente.setCognome(rs.getString("cognome"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setPassword(rs.getString("password"));
                    cliente.setIndirizzo(rs.getString("indirizzo"));
                    cliente.setDataNascita(rs.getDate("dataNascita"));
                    return cliente;
                }
            }
        }
        return null;
    }
    
    public Cliente trovaClientePerId(int id) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("id"));
                    cliente.setNome(rs.getString("nome"));
                    cliente.setCognome(rs.getString("cognome"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setPassword(rs.getString("password"));
                    cliente.setIndirizzo(rs.getString("indirizzo"));
                    cliente.setDataNascita(rs.getDate("dataNascita"));
                    return cliente;
                }
            }
        }
        return null;
    }
    
    public void aggiornaCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE Cliente SET nome = ?, cognome = ?, email = ?, password = ?, indirizzo = ?, dataNascita = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCognome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getPassword());
            stmt.setString(5, cliente.getIndirizzo());
            stmt.setDate(6, cliente.getDataNascita());
            stmt.setInt(7, cliente.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaCliente(int id) throws SQLException {
        String sql = "DELETE FROM Cliente WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}

// CPUDAO.java
public class CPUDAO {
    
    public void inserisciCPU(CPU cpu) throws SQLException {
        String sql = "INSERT INTO CPU (nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, socket, numeroCore, frequenza, architettura) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, cpu.getNome());
            stmt.setString(2, cpu.getDescrizione());
            stmt.setDouble(3, cpu.getPrezzo());
            stmt.setString(4, cpu.getMarca());
            stmt.setInt(5, cpu.getQuantitaDisponibile());
            stmt.setString(6, cpu.getImmagine());
            stmt.setString(7, cpu.getSocket());
            stmt.setInt(8, cpu.getNumeroCore());
            stmt.setDouble(9, cpu.getFrequenza());
            stmt.setString(10, cpu.getArchitettura());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cpu.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public List<CPU> trovaTutteCPU() throws SQLException {
        List<CPU> cpus = new ArrayList<>();
        String sql = "SELECT * FROM CPU";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                CPU cpu = new CPU();
                cpu.setId(rs.getInt("id"));
                cpu.setNome(rs.getString("nome"));
                cpu.setDescrizione(rs.getString("descrizione"));
                cpu.setPrezzo(rs.getDouble("prezzo"));
                cpu.setMarca(rs.getString("marca"));
                cpu.setQuantitaDisponibile(rs.getInt("quantitaDisponibile"));
                cpu.setImmagine(rs.getString("immagine"));
                cpu.setSocket(rs.getString("socket"));
                cpu.setNumeroCore(rs.getInt("numeroCore"));
                cpu.setFrequenza(rs.getDouble("frequenza"));
                cpu.setArchitettura(rs.getString("architettura"));
                cpus.add(cpu);
            }
        }
        return cpus;
    }
    
    public CPU trovaCPUPerId(int id) throws SQLException {
        String sql = "SELECT * FROM CPU WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    CPU cpu = new CPU();
                    cpu.setId(rs.getInt("id"));
                    cpu.setNome(rs.getString("nome"));
                    cpu.setDescrizione(rs.getString("descrizione"));
                    cpu.setPrezzo(rs.getDouble("prezzo"));
                    cpu.setMarca(rs.getString("marca"));
                    cpu.setQuantitaDisponibile(rs.getInt("quantitaDisponibile"));
                    cpu.setImmagine(rs.getString("immagine"));
                    cpu.setSocket(rs.getString("socket"));
                    cpu.setNumeroCore(rs.getInt("numeroCore"));
                    cpu.setFrequenza(rs.getDouble("frequenza"));
                    cpu.setArchitettura(rs.getString("architettura"));
                    return cpu;
                }
            }
        }
        return null;
    }
    
    public List<CPU> trovaCPUPerSocket(String socket) throws SQLException {
        List<CPU> cpus = new ArrayList<>();
        String sql = "SELECT * FROM CPU WHERE socket = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, socket);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    CPU cpu = new CPU();
                    cpu.setId(rs.getInt("id"));
                    cpu.setNome(rs.getString("nome"));
                    cpu.setDescrizione(rs.getString("descrizione"));
                    cpu.setPrezzo(rs.getDouble("prezzo"));
                    cpu.setMarca(rs.getString("marca"));
                    cpu.setQuantitaDisponibile(rs.getInt("quantitaDisponibile"));
                    cpu.setImmagine(rs.getString("immagine"));
                    cpu.setSocket(rs.getString("socket"));
                    cpu.setNumeroCore(rs.getInt("numeroCore"));
                    cpu.setFrequenza(rs.getDouble("frequenza"));
                    cpu.setArchitettura(rs.getString("architettura"));
                    cpus.add(cpu);
                }
            }
        }
        return cpus;
    }
    
    public void aggiornaCPU(CPU cpu) throws SQLException {
        String sql = "UPDATE CPU SET nome = ?, descrizione = ?, prezzo = ?, marca = ?, quantitaDisponibile = ?, immagine = ?, socket = ?, numeroCore = ?, frequenza = ?, architettura = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpu.getNome());
            stmt.setString(2, cpu.getDescrizione());
            stmt.setDouble(3, cpu.getPrezzo());
            stmt.setString(4, cpu.getMarca());
            stmt.setInt(5, cpu.getQuantitaDisponibile());
            stmt.setString(6, cpu.getImmagine());
            stmt.setString(7, cpu.getSocket());
            stmt.setInt(8, cpu.getNumeroCore());
            stmt.setDouble(9, cpu.getFrequenza());
            stmt.setString(10, cpu.getArchitettura());
            stmt.setInt(11, cpu.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaCPU(int id) throws SQLException {
        String sql = "DELETE FROM CPU WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}

// BuildDAO.java
public class BuildDAO {
    
    public void inserisciBuild(Build build) throws SQLException {
        String sql = "INSERT INTO Build (nome, descrizione, pubblica, clienteId, prezzoTotale, dataCreazione, cpuId, gpuId, ramId, schedaMadreId, psuId, casePCId, ssdId, hddId) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, build.getNome());
            stmt.setString(2, build.getDescrizione());
            stmt.setBoolean(3, build.isPubblica());
            stmt.setInt(4, build.getClienteId());
            stmt.setDouble(5, build.getPrezzoTotale());
            stmt.setTimestamp(6, build.getDataCreazione());
            stmt.setInt(7, build.getCpuId());
            stmt.setInt(8, build.getGpuId());
            stmt.setInt(9, build.getRamId());
            stmt.setInt(10, build.getSchedaMadreId());
            stmt.setInt(11, build.getPsuId());
            stmt.setInt(12, build.getCasePCId());
            stmt.setInt(13, build.getSsdId());
            stmt.setInt(14, build.getHddId());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    build.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public List<Build> trovaBuildPubbliche() throws SQLException {
        List<Build> builds = new ArrayList<>();
        String sql = "SELECT * FROM Build WHERE pubblica = true";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Build build = new Build();
                build.setId(rs.getInt("id"));
                build.setNome(rs.getString("nome"));
                build.setDescrizione(rs.getString("descrizione"));
                build.setPubblica(rs.getBoolean("pubblica"));
                build.setClienteId(rs.getInt("clienteId"));
                build.setPrezzoTotale(rs.getDouble("prezzoTotale"));
                build.setDataCreazione(rs.getTimestamp("dataCreazione"));
                build.setCpuId(rs.getInt("cpuId"));
                build.setGpuId(rs.getInt("gpuId"));
                build.setRamId(rs.getInt("ramId"));
                build.setSchedaMadreId(rs.getInt("schedaMadreId"));
                build.setPsuId(rs.getInt("psuId"));
                build.setCasePCId(rs.getInt("casePCId"));
                build.setSsdId(rs.getInt("ssdId"));
                build.setHddId(rs.getInt("hddId"));
                builds.add(build);
            }
        }
        return builds;
    }
    
    public List<Build> trovaBuildPerCliente(int clienteId) throws SQLException {
        List<Build> builds = new ArrayList<>();
        String sql = "SELECT * FROM Build WHERE clienteId = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Build build = new Build();
                    build.setId(rs.getInt("id"));
                    build.setNome(rs.getString("nome"));
                    build.setDescrizione(rs.getString("descrizione"));
                    build.setPubblica(rs.getBoolean("pubblica"));
                    build.setClienteId(rs.getInt("clienteId"));
                    build.setPrezzoTotale(rs.getDouble("prezzoTotale"));
                    build.setDataCreazione(rs.getTimestamp("dataCreazione"));
                    build.setCpuId(rs.getInt("cpuId"));
                    build.setGpuId(rs.getInt("gpuId"));
                    build.setRamId(rs.getInt("ramId"));
                    build.setSchedaMadreId(rs.getInt("schedaMadreId"));
                    build.setPsuId(rs.getInt("psuId"));
                    build.setCasePCId(rs.getInt("casePCId"));
                    build.setSsdId(rs.getInt("ssdId"));
                    build.setHddId(rs.getInt("hddId"));
                    builds.add(build);
                }
            }
        }
        return builds;
    }
    
    public Build trovaBuildPerId(int id) throws SQLException {
        String sql = "SELECT * FROM Build WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Build build = new Build();
                    build.setId(rs.getInt("id"));
                    build.setNome(rs.getString("nome"));
                    build.setDescrizione(rs.getString("descrizione"));
                    build.setPubblica(rs.getBoolean("pubblica"));
                    build.setClienteId(rs.getInt("clienteId"));
                    build.setPrezzoTotale(rs.getDouble("prezzoTotale"));
                    build.setDataCreazione(rs.getTimestamp("dataCreazione"));
                    build.setCpuId(rs.getInt("cpuId"));
                    build.setGpuId(rs.getInt("gpuId"));
                    build.setRamId(rs.getInt("ramId"));
                    build.setSchedaMadreId(rs.getInt("schedaMadreId"));
                    build.setPsuId(rs.getInt("psuId"));
                    build.setCasePCId(rs.getInt("casePCId"));
                    build.setSsdId(rs.getInt("ssdId"));
                    build.setHddId(rs.getInt("hddId"));
                    return build;
                }
            }
        }
        return null;
    }
    
    public void aggiornaBuild(Build build) throws SQLException {
        String sql = "UPDATE Build SET nome = ?, descrizione = ?, pubblica = ?, prezzoTotale = ?, cpuId = ?, gpuId = ?, ramId = ?, schedaMadreId = ?, psuId = ?, casePCId = ?, ssdId = ?, hddId = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, build.getNome());
            stmt.setString(2, build.getDescrizione());
            stmt.setBoolean(3, build.isPubblica());
            stmt.setDouble(4, build.getPrezzoTotale());
            stmt.setInt(5, build.getCpuId());
            stmt.setInt(6, build.getGpuId());
            stmt.setInt(7, build.getRamId());
            stmt.setInt(8, build.getSchedaMadreId());
            stmt.setInt(9, build.getPsuId());
            stmt.setInt(10, build.getCasePCId());
            stmt.setInt(11, build.getSsdId());
            stmt.setInt(12, build.getHddId());
            stmt.setInt(13, build.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaBuild(int id) throws SQLException {
        String sql = "DELETE FROM Build WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}

// CarrelloDAO.java
public class CarrelloDAO {
    
    public void inserisciCarrello(Carrello carrello) throws SQLException {
        String sql = "INSERT INTO Carrello (clienteId, dataCreazione, dataModifica) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, carrello.getClienteId());
            stmt.setTimestamp(2, carrello.getDataCreazione());
            stmt.setTimestamp(3, carrello.getDataModifica());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    carrello.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public Carrello trovaCarrelloPerCliente(int clienteId) throws SQLException {
        String sql = "SELECT * FROM Carrello WHERE clienteId = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Carrello carrello = new Carrello();
                    carrello.setId(rs.getInt("id"));
                    carrello.setClienteId(rs.getInt("clienteId"));
                    carrello.setDataCreazione(rs.getTimestamp("dataCreazione"));
                    carrello.setDataModifica(rs.getTimestamp("dataModifica"));
                    return carrello;
                }
            }
        }
        return null;
    }
    
    public void aggiornaCarrello(Carrello carrello) throws SQLException {
        String sql = "UPDATE Carrello SET dataModifica = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(2, carrello.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaCarrello(int id) throws SQLException {
        String sql = "DELETE FROM Carrello WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}

// PresenzaDAO.java
public class PresenzaDAO {
    
    public void inserisciPresenza(Presenza presenza) throws SQLException {
        String sql = "INSERT INTO Presenza (carrelloId, prodottoId, quantita, tipoProdotto) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, presenza.getCarrelloId());
            stmt.setInt(2, presenza.getProdottoId());
            stmt.setInt(3, presenza.getQuantita());
            stmt.setString(4, presenza.getTipoProdotto());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    presenza.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public List<Presenza> trovaPresenzePerCarrello(int carrelloId) throws SQLException {
        List<Presenza> presenze = new ArrayList<>();
        String sql = "SELECT * FROM Presenza WHERE carrelloId = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, carrelloId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Presenza presenza = new Presenza();
                    presenza.setId(rs.getInt("id"));
                    presenza.setCarrelloId(rs.getInt("carrelloId"));
                    presenza.setProdottoId(rs.getInt("prodottoId"));
                    presenza.setQuantita(rs.getInt("quantita"));
                    presenza.setTipoProdotto(rs.getString("tipoProdotto"));
                    presenze.add(presenza);
                }
            }
        }
        return presenze;
    }
    
    public void aggiornaQuantitaPresenza(int id, int nuovaQuantita) throws SQLException {
        String sql = "UPDATE Presenza SET quantita = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, nuovaQuantita);
            stmt.setInt(2, id);
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaPresenza(int id) throws SQLException {
        String sql = "DELETE FROM Presenza WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    public void eliminaPresenzeCarrello(int carrelloId) throws SQLException {
        String sql = "DELETE FROM Presenza WHERE carrelloId = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, carrelloId);
            stmt.executeUpdate();
        }
    }
}

// OrdineDAO.java
public class OrdineDAO {
    
    public void inserisciOrdine(Ordine ordine) throws SQLException {
        String sql = "INSERT INTO Ordine (clienteId, totale, stato, metodoPagamento, indirizzoSpedizione, dataOrdine) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, ordine.getClienteId());
            stmt.setDouble(2, ordine.getTotale());
            stmt.setString(3, ordine.getStato());
            stmt.setString(4, ordine.getMetodoPagamento());
            stmt.setString(5, ordine.getIndirizzoSpedizione());
            stmt.setTimestamp(6, ordine.getDataOrdine());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    ordine.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public List<Ordine> trovaOrdiniPerCliente(int clienteId) throws SQLException {
        List<Ordine> ordini = new ArrayList<>();
        String sql = "SELECT * FROM Ordine WHERE clienteId = ? ORDER BY dataOrdine DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            
            try (ResultSet rs =
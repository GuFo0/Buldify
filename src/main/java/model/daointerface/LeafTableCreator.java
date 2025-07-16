package model.daointerface; // Or your actual package

import model.bean.*;
import model.dao.*;

/**
 * A utility class (Factory/Facade) to simplify the creation of fully specialized "leaf" products.
 * Each method in this class encapsulates the multi-step DAO calls required to create a complete
 * product entry across several related tables (e.g., Prodotto -> Hardware -> CPU).
 */
public class LeafTableCreator {
    private final ProdottoDAO prodottoDAO;
    private final HardwareDAO hardwareDAO;
    private final PerifericaDAO perifericaDAO;
    private final CpuDAO cpuDAO;
    private final GpuDAO gpuDAO;
    private final RamDAO ramDAO;
    private final PsuDAO psuDAO;
    private final SchedaMadreDAO schedaMadreDAO;
    private final CasePcDAO casePcDAO;
    private final ArchiviazioneDAO archiviazioneDAO;
    private final HddDAO hddDAO;
    private final SsdDAO ssdDAO;
    private final MouseDAO mouseDAO;
    private final TastieraDAO tastieraDAO;
    private final MonitorDAO monitorDAO;
    private final CuffieDAO cuffieDAO;

    public LeafTableCreator() {
        // Initialize all DAOs in the constructor
        prodottoDAO = new ProdottoDAO();
        hardwareDAO = new HardwareDAO();
        perifericaDAO = new PerifericaDAO();
        cpuDAO = new CpuDAO();
        gpuDAO = new GpuDAO();
        ramDAO = new RamDAO();
        psuDAO = new PsuDAO();
        schedaMadreDAO = new SchedaMadreDAO();
        casePcDAO = new CasePcDAO();
        archiviazioneDAO = new ArchiviazioneDAO();
        hddDAO = new HddDAO();
        ssdDAO = new SsdDAO();
        mouseDAO = new MouseDAO();
        tastieraDAO = new TastieraDAO();
        monitorDAO = new MonitorDAO();
        cuffieDAO = new CuffieDAO();
    }

    // --- HARDWARE CREATION METHODS ---

    /**
     * Creates a complete CPU product entry (Prodotto -> Hardware -> CPU).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createCpu(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                              String chipset, float frequenzaGHz, int core, String socket, int cache) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware); // Assumes String, use Enum if available
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.CPU); // Assumes String, use Enum if available
        hardwareDAO.doSave(h);
        Cpu c = new Cpu();
        c.setCpuID(p.getProdottoID());
        c.setChipset(chipset);
        c.setFrequenzaGHz(frequenzaGHz);
        c.setCore(core);
        c.setSocket(socket);
        c.setCache(cache);
        cpuDAO.doSave(c);
        return p;
    }

    /**
     * Creates a complete GPU product entry (Prodotto -> Hardware -> GPU).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createGpu(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                              int vramGB, int numeroCore) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.GPU);
        hardwareDAO.doSave(h);
        Gpu g = new Gpu();
        g.setGpuID(p.getProdottoID());
        g.setVramGB(vramGB);
        g.setNumeroCore(numeroCore);
        gpuDAO.doSave(g);
        return p;
    }

    /**
     * Creates a complete RAM product entry (Prodotto -> Hardware -> RAM).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createRam(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                              String tipo, int dimensioneGB, int frequenzaMHz) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.RAM);
        hardwareDAO.doSave(h);
        Ram r = new Ram();
        r.setRamID(p.getProdottoID());
        r.setTipo(tipo);
        r.setDimensioneGB(dimensioneGB);
        r.setFrequenzaMHz(frequenzaMHz);
        ramDAO.doSave(r);
        return p;
    }

    /**
     * Creates a complete PSU product entry (Prodotto -> Hardware -> PSU).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createPsu(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                              int potenzaWatt, String certificazione) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.PSU);
        hardwareDAO.doSave(h);
        Psu psu = new Psu();
        psu.setPsuID(p.getProdottoID());
        psu.setPotenzaWatt(potenzaWatt);
        psu.setCertificazione(certificazione);
        psuDAO.doSave(psu);
        return p;
    }

    /**
     * Creates a complete Motherboard product entry (Prodotto -> Hardware -> SchedaMadre).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createSchedaMadre(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                                      String socket, String formato) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.SchedaMadre);
        hardwareDAO.doSave(h);
        SchedaMadre sm = new SchedaMadre();
        sm.setSchedaMadreID(p.getProdottoID());
        sm.setSocket(socket);
        sm.setFormato(formato);
        schedaMadreDAO.doSave(sm);
        return p;
    }

    /**
     * Creates a complete PC Case product entry (Prodotto -> Hardware -> CasePC).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createCasePc(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                                 String formato, boolean isRGB) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.CasePC);
        hardwareDAO.doSave(h);
        CasePc c = new CasePc();
        c.setCasePcID(p.getProdottoID());
        c.setFormato(formato);
        c.setIsRGB(isRGB);
        casePcDAO.doSave(c);
        return p;
    }

    /**
     * Creates a complete SSD product entry (Prodotto -> Hardware -> Archiviazione -> SSD).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createSsd(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                              int capacitaGB, int velocitaMbs, String tipoSSD) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.Archiviazione);
        hardwareDAO.doSave(h);
        Archiviazione a = new Archiviazione();
        a.setArchiviazioneID(p.getProdottoID());
        a.setCapacitaGB(capacitaGB);
        a.setVelocitaMbs(velocitaMbs);
        a.setTipo(Archiviazione.TipoArchiviazione.SSD);
        archiviazioneDAO.doSave(a);
        Ssd s = new Ssd();
        s.setSsdID(p.getProdottoID());
        s.setTipo(tipoSSD);
        ssdDAO.doSave(s);
        return p;
    }

    /**
     * Creates a complete HDD product entry (Prodotto -> Hardware -> Archiviazione -> HDD).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createHdd(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                              int capacitaGB, int velocitaMbs, int rpm) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Hardware);
        prodottoDAO.doSave(p);
        Hardware h = new Hardware();
        h.setHardwareID(p.getProdottoID());
        h.setCategoriaHardware(Hardware.CategoriaHardware.Archiviazione);
        hardwareDAO.doSave(h);
        Archiviazione a = new Archiviazione();
        a.setArchiviazioneID(p.getProdottoID());
        a.setCapacitaGB(capacitaGB);
        a.setVelocitaMbs(velocitaMbs);
        a.setTipo(Archiviazione.TipoArchiviazione.HDD);
        archiviazioneDAO.doSave(a);
        Hdd hdd = new Hdd();
        hdd.setHddID(p.getProdottoID());
        hdd.setRpm(rpm);
        hddDAO.doSave(hdd);
        return p;
    }

    // --- PERIPHERAL CREATION METHODS ---

    /**
     * Creates a complete Mouse product entry (Prodotto -> Periferica -> Mouse).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createMouse(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                                int tasti, int dpi) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Periferica);
        prodottoDAO.doSave(p);
        Periferica pe = new Periferica();
        pe.setPerifericaID(p.getProdottoID());
        pe.setCategoriaPeriferica(Periferica.CategoriaPeriferica.Mouse);
        perifericaDAO.doSave(pe);
        Mouse m = new Mouse();
        m.setMouseID(p.getProdottoID());
        m.setTasti(tasti);
        m.setDPI(dpi);
        mouseDAO.doSave(m);
        return p;
    }

    /**
     * Creates a complete Keyboard product entry (Prodotto -> Periferica -> Tastiera).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createTastiera(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                                   String taglia, String tipo) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Periferica);
        prodottoDAO.doSave(p);
        Periferica pe = new Periferica();
        pe.setPerifericaID(p.getProdottoID());
        pe.setCategoriaPeriferica(Periferica.CategoriaPeriferica.Tastiera);
        perifericaDAO.doSave(pe);
        Tastiera t = new Tastiera();
        t.setTastieraID(p.getProdottoID());
        t.setTaglia(taglia);
        t.setTipo(tipo);
        tastieraDAO.doSave(t);
        return p;
    }

    /**
     * Creates a complete Monitor product entry (Prodotto -> Periferica -> Monitor).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createMonitor(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                                  int frequenzaHz, String risoluzione, float dimensioneInch) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Periferica);
        prodottoDAO.doSave(p);
        Periferica pe = new Periferica();
        pe.setPerifericaID(p.getProdottoID());
        pe.setCategoriaPeriferica(Periferica.CategoriaPeriferica.Monitor);
        perifericaDAO.doSave(pe);
        Monitor m = new Monitor();
        m.setMonitorID(p.getProdottoID());
        m.setFrequenzaHz(frequenzaHz);
        m.setRisoluzione(risoluzione);
        m.setDimensioneInch(dimensioneInch);
        monitorDAO.doSave(m);
        return p;
    }

    /**
     * Creates a complete Headset product entry (Prodotto -> Periferica -> Cuffie).
     *
     * @return The created Prodotto object with its generated ID.
     */
    public Prodotto createCuffie(String nome, String descrizione, double prezzo, String marca, int quantita, double sconto, String immaginePath,
                                 String tipo) {
        Prodotto p = new Prodotto(nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, Prodotto.CategoriaProdotto.Periferica);
        prodottoDAO.doSave(p);
        Periferica pe = new Periferica();
        pe.setPerifericaID(p.getProdottoID());
        pe.setCategoriaPeriferica(Periferica.CategoriaPeriferica.Cuffie);
        perifericaDAO.doSave(pe);
        Cuffie c = new Cuffie();
        c.setCuffieID(p.getProdottoID());
        c.setTipo(tipo);
        cuffieDAO.doSave(c);
        return p;
    }
}
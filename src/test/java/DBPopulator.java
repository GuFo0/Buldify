import model.bean.*;
import model.dao.*;
import model.daointerface.LeafTableCreator;
import util.PasswordUtils;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DBPopulator {

    // DAOs still needed for non-product entities
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final CarrelloDAO carrelloDAO = new CarrelloDAO();
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final BuildDAO buildDAO = new BuildDAO();
    private final BuildPrivataDAO buildPrivataDAO = new BuildPrivataDAO();
    private final BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();
    private final CarrelloDAO presenzaDAO = new CarrelloDAO();
    private final AcquistoDAO acquistoDAO = new AcquistoDAO();

    // The new creator utility
    private final LeafTableCreator leafTableCreator = new LeafTableCreator();

    private final Random random = new Random();
    private List<Cliente> createdClienti = new ArrayList<>();
    private List<Prodotto> createdProdotti = new ArrayList<>();

    public static void main(String[] args) {
        DBPopulator populator = new DBPopulator();
        System.out.println("Starting database population...");
        populator.run();
        System.out.println("Database population finished successfully.");
    }

    public void run() {
        clearDatabase();
        populateClienti();
        populateProdotti(); // This method is now refactored
        populateCarrelli();
        populateOrdiniEAcquisti();
        populateBuilds();
    }

    private void clearDatabase() {
        // ... (This method remains unchanged)
        System.out.print("Clearing all tables... ");
        try (var con = util.ConPool.getConnection()) {
            var stmt = con.createStatement();
            stmt.execute("SET FOREIGN_KEY_CHECKS = 0;");
            stmt.addBatch("TRUNCATE TABLE Acquisto;");
            stmt.addBatch("TRUNCATE TABLE Carrello;");
            stmt.addBatch("TRUNCATE TABLE BuildPrivata;");
            stmt.addBatch("TRUNCATE TABLE BuildPubblica;");
            stmt.addBatch("TRUNCATE TABLE Build;");
            stmt.addBatch("TRUNCATE TABLE Ordine;");
            stmt.addBatch("TRUNCATE TABLE Cliente;");
            stmt.addBatch("TRUNCATE TABLE CPU;");
            stmt.addBatch("TRUNCATE TABLE GPU;");
            stmt.addBatch("TRUNCATE TABLE RAM;");
            stmt.addBatch("TRUNCATE TABLE PSU;");
            stmt.addBatch("TRUNCATE TABLE SchedaMadre;");
            stmt.addBatch("TRUNCATE TABLE CasePC;");
            stmt.addBatch("TRUNCATE TABLE HDD;");
            stmt.addBatch("TRUNCATE TABLE SSD;");
            stmt.addBatch("TRUNCATE TABLE Archiviazione;");
            stmt.addBatch("TRUNCATE TABLE Hardware;");
            stmt.addBatch("TRUNCATE TABLE Mouse;");
            stmt.addBatch("TRUNCATE TABLE Tastiera;");
            stmt.addBatch("TRUNCATE TABLE Monitor;");
            stmt.addBatch("TRUNCATE TABLE Cuffie;");
            stmt.addBatch("TRUNCATE TABLE Periferica;");
            stmt.addBatch("TRUNCATE TABLE Prodotto;");
            stmt.executeBatch();
            stmt.execute("SET FOREIGN_KEY_CHECKS = 1;");
        } catch (Exception e) {
            throw new RuntimeException("Failed to clear database", e);
        }
        System.out.println("Done.");
    }

    private void populateClienti() {
        // ... (This method remains unchanged)
        System.out.print("Populating Clienti... ");
        Cliente c1 = new Cliente("Admin", "Admin", "site.admin@buildify.it", "3331234567", PasswordUtils.hashPassword("Admin1234!"), "Via Roma 1", "00100");
        Cliente c2 = new Cliente("Luigi", "Verdi", "luigi.verdi@example.com", "3347654321", PasswordUtils.hashPassword("hash2"), "Piazza Duomo 10", "20121");
        Cliente c3 = new Cliente("Anna", "Bianchi", "anna.bianchi@example.com", "3351122334", PasswordUtils.hashPassword("hash3"), "Corso Italia 50", "50123");
        clienteDAO.doSave(c1);
        clienteDAO.doSave(c2);
        clienteDAO.doSave(c3);
        createdClienti.add(c1);
        createdClienti.add(c2);
        createdClienti.add(c3);
        System.out.println("Done.");
    }

    /**
     * REFACTORED to use LeafTableCreator.
     * This method is now much cleaner and delegates creation logic.
     */
    private void populateProdotti() {
        System.out.print("Populating Prodotti using LeafTableCreator... ");

        // Hardware
        createdProdotti.add(leafTableCreator.createCpu("AMD Ryzen 7 7800X3D", "CPU potente per gaming", 449.00, "AMD", 20, 0, "/img/cpu.png", "B650", 4.2f, 8, "AM5", 96));
        createdProdotti.add(leafTableCreator.createGpu("NVIDIA GeForce RTX 4070", "GPU performante per 1440p", 649.99, "NVIDIA", 15, 0, "/img/gpu.png", 12, 5888));
        createdProdotti.add(leafTableCreator.createRam("Corsair Vengeance DDR5 32GB", "Kit RAM veloce per AMD Expo", 129.99, "Corsair", 50, 0, "/img/ram.png", "DDR5", 32, 6000));
        createdProdotti.add(leafTableCreator.createPsu("Seasonic FOCUS Plus Gold 750W", "Alimentatore modulare affidabile", 109.99, "Seasonic", 30, 0, "/img/psu.png", 750, "80+ Gold"));
        createdProdotti.add(leafTableCreator.createSchedaMadre("ASUS ROG STRIX B650-A", "Scheda madre ATX per AM5", 279.99, "ASUS", 25, 0, "/img/mobo.png", "AM5", "ATX"));
        createdProdotti.add(leafTableCreator.createCasePc("NZXT H5 Flow", "Case mid-tower con buon airflow", 94.99, "NZXT", 40, 0, "/img/case.png", "ATX", false));
        createdProdotti.add(leafTableCreator.createCasePc("Cooler Master MasterBox Q300L", "Case microATX compatto con buon airflow e pannello laterale trasparente", 59.99, "Cooler Master", 35, 0, "/img/Q300case.png", "mATX", false));
        createdProdotti.add(leafTableCreator.createSsd("Samsung 980 Pro 1TB", "SSD NVMe ultra-veloce PCIe 4.0", 99.99, "Samsung", 100, 0, "/img/ssd.png", 1000, 7000, "NVMe"));
        createdProdotti.add(leafTableCreator.createHdd("Seagate Barracuda 2TB", "HDD per archiviazione di massa", 54.99, "Seagate", 80, 0, "/img/hdd.png", 2000, 150, 7200));
        createdProdotti.add(leafTableCreator.createCpu("Intel Core i9-13900K", "CPU top di gamma per multitasking", 589.99, "Intel", 10, 0, "/img/i9.png", "Z790", 3.0f, 24, "LGA1700", 36));
        createdProdotti.add(leafTableCreator.createCpu("AMD Ryzen 9 7950X", "CPU ad alte prestazioni per gaming e produttività", 699.99, "AMD", 12, 0, "/img/ryzen9.png", "X670", 4.5f, 16, "AM5", 64));
        createdProdotti.add(leafTableCreator.createGpu("NVIDIA GeForce RTX 4090", "GPU estrema per 4K e AI", 1599.99, "NVIDIA", 8, 0, "/img/4090.png", 24, 16384));
        createdProdotti.add(leafTableCreator.createGpu("AMD Radeon RX 7900 XTX", "GPU high-end per 1440p e 4K", 999.99, "AMD", 10, 0, "/img/7900RX.png", 24, 12288));
        createdProdotti.add(leafTableCreator.createPsu("Corsair RM850x", "Alimentatore modulare 850W 80+ Gold", 139.99, "Corsair", 20, 0, "/img/rm850x.png", 850, "80+ Gold"));
        createdProdotti.add(leafTableCreator.createPsu("be quiet! Straight Power 11 750W", "Alimentatore silenzioso e affidabile", 129.99, "be quiet!", 18, 0, "/img/bequiet.png", 750, "80+ Gold"));
        createdProdotti.add(leafTableCreator.createSchedaMadre("ASUS ROG Strix Z790-E", "Scheda madre ATX per Intel LGA1700", 399.99, "ASUS", 15, 0, "/img/Z790.png", "LGA1700", "ATX"));
        createdProdotti.add(leafTableCreator.createSchedaMadre("MSI MPG B650 Carbon WiFi", "Scheda madre ATX per AMD AM5", 289.99, "MSI", 18, 0, "/img/B650.png", "AM5", "ATX"));
        createdProdotti.add(leafTableCreator.createRam("Kingston Fury Beast DDR5 32GB", "RAM DDR5 con prestazioni elevate", 124.99, "Kingston", 35, 0, "/img/kingstonFury.png", "DDR5", 32, 6000));
        createdProdotti.add(leafTableCreator.createRam("G.Skill Trident Z5 RGB DDR5 32GB", "RAM DDR5 con illuminazione RGB", 149.99, "G.Skill", 35, 0, "/img/trident.png", "DDR5", 32, 6400));
        createdProdotti.add(leafTableCreator.createSsd("Samsung 970 Pro 512GB", "SSD NVMe PCIe 4.0 ultra veloce", 99.99, "Samsung", 100, 5, "/img/970PRO.png", 512, 7000, "NVMe"));
        createdProdotti.add(leafTableCreator.createSsd("WD Black SN850X 1TB", "SSD NVMe PCIe 4.0 per gaming", 109.99, "Western Digital", 90, 0, "/img/wdblackSSD.png", 1000, 7300, "NVMe"));
        createdProdotti.add(leafTableCreator.createHdd("Toshiba P300 2TB", "HDD desktop performante 7200 RPM", 52.99, "Toshiba", 60, 0, "/img/toshiba.png", 2000, 150, 7200));
        createdProdotti.add(leafTableCreator.createHdd("Western Digital Blue 1TB", "HDD affidabile per uso quotidiano", 44.99, "Western Digital", 70, 0, "/img/wdblue.png", 1000, 150, 7200));
        createdProdotti.add(leafTableCreator.createMonitor("LG UltraGear 27GN950", "Monitor 4K 144Hz IPS per gaming", 799.99, "LG", 20, 0, "/img/lgmonitor.png", 144, "3840x2160", 27f));
        createdProdotti.add(leafTableCreator.createTastiera("Logitech G915 TKL", "Tastiera meccanica wireless RGB", 229.99, "Logitech", 30, 0, "/img/g915tkl.png", "Tenkeyless", "Meccanica"));
        createdProdotti.add(leafTableCreator.createMouse("Razer DeathAdder V2", "Mouse ergonomico da gaming", 69.99, "Razer", 50, 0, "/img/razerda.png", 5, 20000));
        createdProdotti.add(leafTableCreator.createMouse("Logitech G Pro X Superlight", "Mouse da gaming wireless ultraleggero", 149.99, "Logitech", 60, 0, "/img/mouse.png", 5, 25600));
        createdProdotti.add(leafTableCreator.createTastiera("Razer Huntsman V2", "Tastiera meccanica con switch ottici", 199.99, "Razer", 45, 15, "/img/keyboard.png", "Full-size", "Ottico-meccanica"));
        createdProdotti.add(leafTableCreator.createMonitor("LG 27GP850 UltraGear", "Monitor 1440p 165Hz IPS", 449.99, "LG", 35, 0, "/img/monitor.png", 165, "2560x1440", 27f));
        createdProdotti.add(leafTableCreator.createCuffie("SteelSeries Arctis Nova Pro", "Cuffie wireless con cancellazione del rumore", 349.99, "SteelSeries", 28, 0, "/img/headset.png", "Wireless"));
        createdProdotti.add(leafTableCreator.createCuffie("Logitech G Pro X 2 Lightspeed", "Cuffie da gaming wireless con audio surround e microfono removibile", 269.99, "Logitech", 25, 0, "/img/proX2.png", "Wireless"));

        System.out.println("Done.");
    }

    private void populateCarrelli() {
    System.out.print("Populating Carrelli (DB Carts)... ");
    for (Cliente cliente : createdClienti) {
        // NO MORE Carrello object needed!

        // Add 1 or 2 random items to each user's cart (Carrello table)
        for (int i = 0; i < random.nextInt(2) + 1; i++) {
            Prodotto p = createdProdotti.get(random.nextInt(createdProdotti.size()));

            Carrello presenza = new Carrello();
            // Use ClienteID directly
            presenza.setClienteID(cliente.getClienteID());
            presenza.setProdottoID(p.getProdottoID());
            presenza.setQuantita(1);

            // Use a try-catch in case we randomly pick the same product twice for the same cart
            try {
                presenzaDAO.doSave(presenza);
            } catch (RuntimeException e) {
                // Ignore duplicate key error, just means we tried to add the same product twice
            }
        }
    }
    System.out.println("Done.");
}

    private void populateOrdiniEAcquisti() {
        // ... (This method remains unchanged)
        System.out.print("Populating Ordini and Acquisti... ");
        for (Cliente cliente : createdClienti) {
            Prodotto p1 = createdProdotti.get(random.nextInt(createdProdotti.size()));
            Prodotto p2 = createdProdotti.get(random.nextInt(createdProdotti.size()));
            Ordine ordine = new Ordine();
            ordine.setClienteID(cliente.getClienteID());
            ordine.setDataOrdine(Timestamp.from(Instant.now()));
            ordine.setStato(Ordine.StatoOrdine.Spedito);
            ordine.setIndirizzoSpedizione(cliente.getIndirizzo());
            ordine.setCAPSpedizione(cliente.getCap());
            ordine.setTotale(p1.getPrezzo() + p2.getPrezzo());
            ordineDAO.doSave(ordine);
            Acquisto a1 = new Acquisto();
            a1.setOrdineID(ordine.getOrdineID());
            a1.setProdottoID(p1.getProdottoID());
            a1.setQuantita(1);
            a1.setPrezzoSingolo(p1.getPrezzo());
            acquistoDAO.doSave(a1);
            if (p1.getProdottoID() != p2.getProdottoID()) {
                Acquisto a2 = new Acquisto();
                a2.setOrdineID(ordine.getOrdineID());
                a2.setProdottoID(p2.getProdottoID());
                a2.setQuantita(1);
                a2.setPrezzoSingolo(p2.getPrezzo());
                acquistoDAO.doSave(a2);
            }
        }
        System.out.println("Done.");
    }

    private void populateBuilds() {
        // ... (This method remains unchanged)
        System.out.print("Populating Builds... ");
        Build buildPub = new Build();
        buildPub.setNome("Mid-Range Gaming Beast");
        buildPub.setCpuID(findProduct("Ryzen").getProdottoID());
        buildPub.setGpuID(findProduct("RTX 4070").getProdottoID());
        buildPub.setRamID(findProduct("Vengeance").getProdottoID());
        buildPub.setPsuID(findProduct("Seasonic").getProdottoID());
        buildPub.setSchedaMadreID(findProduct("ROG STRIX").getProdottoID());
        buildPub.setCasePcID(findProduct("NZXT").getProdottoID());
        buildPub.setArchiviazioneID(findProduct("980 Pro").getProdottoID());
        buildDAO.doSave(buildPub);

        BuildPubblica buildPubblica = new BuildPubblica();
        buildPubblica.setBuildPubblicaID(buildPub.getBuildID());
        buildPubblica.setSconto(5.0);
        buildPubblicaDAO.doSave(buildPubblica);


        Build buildPriv = new Build();
        buildPriv.setNome("My First PC Build");
        buildPriv.setCpuID(findProduct("Ryzen").getProdottoID());
        buildPriv.setGpuID(findProduct("RTX 4070").getProdottoID());
        buildPriv.setRamID(findProduct("Vengeance").getProdottoID());
        buildPriv.setPsuID(findProduct("Seasonic").getProdottoID());
        buildPriv.setSchedaMadreID(findProduct("ROG STRIX").getProdottoID());
        buildPriv.setCasePcID(findProduct("NZXT").getProdottoID());
        buildPriv.setArchiviazioneID(findProduct("980 Pro").getProdottoID());
        buildPriv.setMouseID(findProduct("Superlight").getProdottoID());
        buildPriv.setTastieraID(findProduct("Huntsman").getProdottoID());
        buildPriv.setMonitorID(findProduct("UltraGear").getProdottoID());
        buildDAO.doSave(buildPriv);

        BuildPrivata buildPrivata = new BuildPrivata();
        buildPrivata.setBuildPrivataID(buildPriv.getBuildID());
        buildPrivata.setClienteID(createdClienti.get(0).getClienteID());
        buildPrivataDAO.doSave(buildPrivata);
        System.out.println("Done.");
    }

    private Prodotto findProduct(String nameSubstring) {
        return createdProdotti.stream()
                .filter(p -> p.getNome().contains(nameSubstring))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Could not find product with name containing: " + nameSubstring));
    }
}
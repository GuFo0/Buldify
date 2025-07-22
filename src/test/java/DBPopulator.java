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
    private final CostruzioneDAO costruzioneDAO = new CostruzioneDAO();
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
            stmt.addBatch("TRUNCATE TABLE Costruzione;");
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
        createdProdotti.add(leafTableCreator.createCpu("AMD Ryzen 7 7800X3D", "CPU potente per gaming", 449.00, "AMD", 20, 0, "/img/cpu.jpg", "B650", 4.2f, 8, "AM5", 96));
        createdProdotti.add(leafTableCreator.createGpu("NVIDIA GeForce RTX 4070", "GPU performante per 1440p", 649.99, "NVIDIA", 15, 0, "/img/gpu.jpg", 12, 5888));
        createdProdotti.add(leafTableCreator.createRam("Corsair Vengeance DDR5 32GB", "Kit RAM veloce per AMD Expo", 129.99, "Corsair", 50, 10, "/img/ram.jpg", "DDR5", 32, 6000));
        createdProdotti.add(leafTableCreator.createPsu("Seasonic FOCUS Plus Gold 750W", "Alimentatore modulare affidabile", 109.99, "Seasonic", 30, 0, "/img/psu.jpg", 750, "80+ Gold"));
        createdProdotti.add(leafTableCreator.createSchedaMadre("ASUS ROG STRIX B650-A", "Scheda madre ATX per AM5", 279.99, "ASUS", 25, 0, "/img/mobo.jpg", "AM5", "ATX"));
        createdProdotti.add(leafTableCreator.createCasePc("NZXT H5 Flow", "Case mid-tower con buon airflow", 94.99, "NZXT", 40, 0, "/img/case.jpg", "ATX", false));
        createdProdotti.add(leafTableCreator.createSsd("Samsung 980 Pro 1TB", "SSD NVMe ultra-veloce PCIe 4.0", 99.99, "Samsung", 100, 5, "/img/ssd.jpg", 1000, 7000, "NVMe"));
        createdProdotti.add(leafTableCreator.createHdd("Seagate Barracuda 2TB", "HDD per archiviazione di massa", 54.99, "Seagate", 80, 0, "/img/hdd.jpg", 2000, 150, 7200));

        // Periferiche
        createdProdotti.add(leafTableCreator.createMouse("Logitech G Pro X Superlight", "Mouse da gaming wireless ultraleggero", 149.99, "Logitech", 60, 0, "/img/mouse.jpg", 5, 25600));
        createdProdotti.add(leafTableCreator.createTastiera("Razer Huntsman V2", "Tastiera meccanica con switch ottici", 199.99, "Razer", 45, 15, "/img/keyboard.jpg", "Full-size", "Ottico-meccanica"));
        createdProdotti.add(leafTableCreator.createMonitor("LG 27GP850 UltraGear", "Monitor 1440p 165Hz IPS", 449.99, "LG", 35, 0, "/img/monitor.jpg", 165, "2560x1440", 27f));
        createdProdotti.add(leafTableCreator.createCuffie("SteelSeries Arctis Nova Pro", "Cuffie wireless con cancellazione del rumore", 349.99, "SteelSeries", 28, 0, "/img/headset.jpg", "Wireless"));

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
            ordine.setCAPSpedizione(cliente.getCAP());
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
        buildDAO.doSave(buildPub);
        BuildPubblica buildPubblica = new BuildPubblica();
        buildPubblica.setBuildPubblicaID(buildPub.getBuildID());
        buildPubblica.setSconto(5.0);
        buildPubblicaDAO.doSave(buildPubblica);
        Costruzione costrPub = new Costruzione();
        costrPub.setBuildID(buildPub.getBuildID());
        costrPub.setCpuID(findProduct("Ryzen").getProdottoID());
        costrPub.setGpuID(findProduct("RTX 4070").getProdottoID());
        costrPub.setRamID(findProduct("Vengeance").getProdottoID());
        costrPub.setPsuID(findProduct("Seasonic").getProdottoID());
        costrPub.setSchedaMadreID(findProduct("ROG STRIX").getProdottoID());
        costrPub.setCasePcID(findProduct("NZXT").getProdottoID());
        costrPub.setArchiviazioneID(findProduct("980 Pro").getProdottoID());
        costruzioneDAO.doSave(costrPub);
        Build buildPriv = new Build();
        buildPriv.setNome("My First PC Build");
        buildDAO.doSave(buildPriv);
        BuildPrivata buildPrivata = new BuildPrivata();
        buildPrivata.setBuildPrivataID(buildPriv.getBuildID());
        buildPrivata.setClienteID(createdClienti.get(0).getClienteID());
        buildPrivataDAO.doSave(buildPrivata);
        Costruzione costrPriv = new Costruzione();
        costrPriv.setBuildID(buildPriv.getBuildID());
        costrPriv.setCpuID(findProduct("Ryzen").getProdottoID());
        costrPriv.setGpuID(findProduct("RTX 4070").getProdottoID());
        costrPriv.setRamID(findProduct("Vengeance").getProdottoID());
        costrPriv.setPsuID(findProduct("Seasonic").getProdottoID());
        costrPriv.setSchedaMadreID(findProduct("ROG STRIX").getProdottoID());
        costrPriv.setCasePcID(findProduct("NZXT").getProdottoID());
        costrPriv.setArchiviazioneID(findProduct("980 Pro").getProdottoID());
        costrPriv.setMouseID(findProduct("Superlight").getProdottoID());
        costrPriv.setTastieraID(findProduct("Huntsman").getProdottoID());
        costrPriv.setMonitorID(findProduct("UltraGear").getProdottoID());
        costruzioneDAO.doSave(costrPriv);
        System.out.println("Done.");
    }

    private Prodotto findProduct(String nameSubstring) {
        return createdProdotti.stream()
                .filter(p -> p.getNome().contains(nameSubstring))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Could not find product with name containing: " + nameSubstring));
    }
}
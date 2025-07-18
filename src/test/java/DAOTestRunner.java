import model.bean.*;
import model.dao.*;
import model.daointerface.LeafTableCreator;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Objects;

public class DAOTestRunner {

    // DAOs needed for testing retrieval, update, delete
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final CarrelloDAO carrelloDAO = new CarrelloDAO();
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final BuildDAO buildDAO = new BuildDAO();
    private final HardwareDAO hardwareDAO = new HardwareDAO();
    private final PerifericaDAO perifericaDAO = new PerifericaDAO();
    private final CpuDAO cpuDAO = new CpuDAO();
    private final RamDAO ramDAO = new RamDAO();
    private final PsuDAO psuDAO = new PsuDAO();
    private final MouseDAO mouseDAO = new MouseDAO();
    private final BuildPrivataDAO buildPrivataDAO = new BuildPrivataDAO();
    private final BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();
    private final AcquistoDAO acquistoDAO = new AcquistoDAO();

    // The new creator utility for setting up tests
    private final LeafTableCreator leafTableCreator = new LeafTableCreator();

    public static void main(String[] args) {
        try {
            System.out.println("=============================================");
            System.out.println("INITIALIZING DATABASE WITH POPULATOR");
            System.out.println("=============================================");
            DBPopulator.main(null);
            System.out.println("=============================================");
            System.out.println("DATABASE INITIALIZED. STARTING TESTS.");
            System.out.println("=============================================");
        } catch (Exception e) {
            System.err.println("FATAL: Database population failed. Halting tests.");
            e.printStackTrace();
            return;
        }

        DAOTestRunner runner = new DAOTestRunner();
        int passed = 0;
        int failed = 0;

        if (runner.runTest("testClienteLifecycle", runner::testClienteLifecycle)) passed++;
        else failed++;
        if (runner.runTest("testProdottoAndSpecializationsLifecycle", runner::testProdottoAndSpecializationsLifecycle))
            passed++;
        else failed++;
        if (runner.runTest("testCarrelloLifecycle", runner::testCarrelloLifecycle)) passed++;
        else failed++;
        if (runner.runTest("testOrdineAndAcquistoLifecycle", runner::testOrdineAndAcquistoLifecycle)) passed++;
        else failed++;
        if (runner.runTest("testBuildLifecycle", runner::testBuildLifecycle)) passed++;
        else failed++;

        System.out.println("\n--------------------");
        System.out.println("TESTS FINISHED");
        System.out.printf("PASSED: %d, FAILED: %d\n", passed, failed);
        System.out.println("--------------------");
    }

    private boolean runTest(String testName, Runnable testMethod) {
        System.out.println("--- Running test: " + testName + " ---");
        try {
            testMethod.run();
            System.out.println(">>> " + testName + ": PASSED\n");
            return true;
        } catch (Throwable t) {
            System.err.println(">>> " + testName + ": FAILED");
            t.printStackTrace(System.err);
            System.err.println();
            return false;
        }
    }

    // --- TEST METHODS (REFACTORED) ---

    public void testClienteLifecycle() {
        // ... (This test does not create products, so it remains unchanged)
        Cliente cliente = new Cliente("TestNome", "TestCognome", "test." + System.nanoTime() + "@example.com", "1234567890", "hashpassword", "Via Test 1", "12345");
        clienteDAO.doSave(cliente);
        assertNotNull(cliente.getClienteID(), "Cliente ID should not be null after save.");
        Cliente retrievedCliente = clienteDAO.doRetrieveById(cliente.getClienteID());
        assertNotNull(retrievedCliente, "Retrieved cliente should not be null.");
        retrievedCliente.setIndirizzo("Via Nuova 99");
        clienteDAO.doUpdate(retrievedCliente);
        Cliente updatedCliente = clienteDAO.doRetrieveById(cliente.getClienteID());
        assertEquals("Via Nuova 99", updatedCliente.getIndirizzo(), "Cliente address was not updated.");
        clienteDAO.doDelete(cliente.getClienteID());
        assertNull(clienteDAO.doRetrieveById(cliente.getClienteID()), "Cliente should be null after deletion.");
    }

    // In DAOTestRunner.java

    public void testProdottoAndSpecializationsLifecycle() {
        // ARRANGE: Use the creator to simplify setup
        Prodotto prodottoHardware = leafTableCreator.createCpu("Test CPU", "Una CPU di test", 299.99, "TestBrand", 10, 0, "/img/cpu.jpg", "TestChip", 3.8f, 8, "AM4", 16);
        Prodotto prodottoPeriferica = leafTableCreator.createMouse("Test Mouse", "Un mouse di test", 49.99, "TestBrand", 50, 5, "/img/mouse.jpg", 5, 1600);

        int hardwareId = prodottoHardware.getProdottoID();
        int perifericaId = prodottoPeriferica.getProdottoID();

        // ACT & ASSERT: The rest of the test validates retrieval and deletion DAOs
        Hardware retrievedHardware = hardwareDAO.doRetrieveById(hardwareId);
        assertNotNull(retrievedHardware, "Retrieved hardware should not be null.");

        // --- THE FIX IS HERE: Compare an enum to an enum ---
        assertEquals(Hardware.CategoriaHardware.CPU, retrievedHardware.getCategoriaHardware(), "Hardware category mismatch.");

        Cpu retrievedCpu = cpuDAO.doRetrieveById(hardwareId);
        assertNotNull(retrievedCpu, "Retrieved CPU should not be null.");
        assertEquals("AM4", retrievedCpu.getSocket(), "CPU socket mismatch.");

        // Also check the periferica part
        Periferica retrievedPeriferica = perifericaDAO.doRetrieveById(perifericaId);
        assertNotNull(retrievedPeriferica, "Retrieved periferica should not be null.");

        // --- APPLY THE SAME FIX HERE ---
        assertEquals(Periferica.CategoriaPeriferica.Mouse, retrievedPeriferica.getCategoriaPeriferica(), "Periferica category mismatch.");

        Mouse retrievedMouse = mouseDAO.doRetrieveById(perifericaId);
        assertNotNull(retrievedMouse, "Retrieved mouse should not be null.");
        assertEquals(1600, retrievedMouse.getDPI(), "Mouse DPI mismatch.");

        // CLEANUP
        // The DAOs for deletion must still be called directly to test them.
        cpuDAO.doDelete(hardwareId);
        hardwareDAO.doDelete(hardwareId);
        prodottoDAO.doDelete(hardwareId);
        mouseDAO.doDelete(perifericaId);
        perifericaDAO.doDelete(perifericaId);
        prodottoDAO.doDelete(perifericaId);

        assertNull(prodottoDAO.doRetrieveById(hardwareId), "Hardware prodotto should be deleted.");
        assertNull(prodottoDAO.doRetrieveById(perifericaId), "Periferica prodotto should be deleted.");
    }

    // In DAOTestRunner.java

// You can rename this method for clarity if you wish
    public void testCarrelloLifecycle() {
        // ARRANGE: Create dependencies
        Cliente cliente = new Cliente("CarrelloNome", "CarrelloCognome", "carrello." + System.nanoTime() + "@example.com", "111222333", "hash", "Via Carrello 1", "54321");
        clienteDAO.doSave(cliente);
        Prodotto prodotto = leafTableCreator.createRam("Test RAM", "RAM per test carrello", 50.0, "TestBrand", 100, 0, "/img/ram.jpg", "DDR4", 16, 3200);
    
        // ACT & ASSERT
    
        // 1. Create and Save Carrello (the cart item)
        Carrello carrello = new Carrello();
        carrello.setClienteID(cliente.getClienteID()); // Use ClienteID directly
        carrello.setProdottoID(prodotto.getProdottoID());
        carrello.setQuantita(2);
        carrelloDAO.doSave(carrello);
    
        // 2. Retrieve Carrello by composite ID
        Carrello retrievedCarrello = carrelloDAO.doRetrieveByIds(cliente.getClienteID(), prodotto.getProdottoID());
        assertNotNull(retrievedCarrello, "Retrieved carrello should not be null.");
        assertEquals(2, retrievedCarrello.getQuantita(), "Carrello quantita mismatch.");
    
        // 3. Update Carrello
        retrievedCarrello.setQuantita(5);
        carrelloDAO.doUpdate(retrievedCarrello);
        Carrello updatedCarrello = carrelloDAO.doRetrieveByIds(cliente.getClienteID(), prodotto.getProdottoID());
        assertEquals(5, updatedCarrello.getQuantita(), "Carrello quantita was not updated.");
    
        // CLEANUP
        // Delete the Carrello item
        carrelloDAO.doDelete(cliente.getClienteID(), prodotto.getProdottoID());
    
        // Delete the dependencies
        clienteDAO.doDelete(cliente.getClienteID());
        // Must also clean up the product and its specializations
        ramDAO.doDelete(prodotto.getProdottoID());
        hardwareDAO.doDelete(prodotto.getProdottoID());
        prodottoDAO.doDelete(prodotto.getProdottoID());
    
        assertNull(carrelloDAO.doRetrieveByIds(cliente.getClienteID(), prodotto.getProdottoID()), "Carrello should be deleted.");
    }

    public void testOrdineAndAcquistoLifecycle() {
        // ARRANGE: Create dependencies
        Cliente cliente = new Cliente("OrdineNome", "OrdineCognome", "ordine." + System.nanoTime() + "@example.com", "444555666", "hash", "Via Ordine 1", "13579");
        clienteDAO.doSave(cliente);
        // Use the creator for the product
        Prodotto prodotto = leafTableCreator.createPsu("Test PSU", "PSU per ordine", 80.0, "TestBrand", 100, 0, "/img/psu.jpg", 550, "80+ Bronze");

        // ACT & ASSERT
        Ordine ordine = new Ordine();
        ordine.setClienteID(cliente.getClienteID());
        ordine.setDataOrdine(Timestamp.from(Instant.now()));
        ordine.setStato(Ordine.StatoOrdine.Elaborazione);
        ordine.setTotale(prodotto.getPrezzo());
        ordine.setIndirizzoSpedizione("Via Ordine 1");
        ordine.setCAPSpedizione("13579");
        ordineDAO.doSave(ordine);
        assertTrue(ordine.getOrdineID() > 0, "Ordine ID should be positive.");

        Acquisto acquisto = new Acquisto();
        acquisto.setOrdineID(ordine.getOrdineID());
        acquisto.setProdottoID(prodotto.getProdottoID());
        acquisto.setQuantita(1);
        acquisto.setPrezzoSingolo(prodotto.getPrezzo());
        acquistoDAO.doSave(acquisto);
        Acquisto retrievedAcquisto = acquistoDAO.doRetrieveByIds(ordine.getOrdineID(), prodotto.getProdottoID());
        assertNotNull(retrievedAcquisto, "Retrieved acquisto should not be null.");


        // CLEANUP
        acquistoDAO.doDelete(ordine.getOrdineID(), prodotto.getProdottoID());
        ordineDAO.doDelete(ordine.getOrdineID());
        clienteDAO.doDelete(cliente.getClienteID());
        // Must also clean up the product and its specializations
        psuDAO.doDelete(prodotto.getProdottoID());
        hardwareDAO.doDelete(prodotto.getProdottoID());
        prodottoDAO.doDelete(prodotto.getProdottoID());
    }

    public void testBuildLifecycle() {
        // ... (This test does not create leaf products, so it remains unchanged)
        Cliente cliente = new Cliente("BuildNome", "BuildCognome", "build." + System.nanoTime() + "@example.com", "777888999", "hash", "Via Build 1", "97531");
        clienteDAO.doSave(cliente);
        Build buildPubblica = new Build();
        buildPubblica.setNome("Build Pubblica Test");
        buildDAO.doSave(buildPubblica);
        BuildPubblica bPubblica = new BuildPubblica();
        bPubblica.setBuildPubblicaID(buildPubblica.getBuildID());
        bPubblica.setSconto(10.0);
        buildPubblicaDAO.doSave(bPubblica);
        assertNotNull(buildPubblicaDAO.doRetrieveById(buildPubblica.getBuildID()), "Retrieved BuildPubblica should not be null.");
        Build buildPrivata = new Build();
        buildPrivata.setNome("Build Privata Test");
        buildDAO.doSave(buildPrivata);
        BuildPrivata bPrivata = new BuildPrivata();
        bPrivata.setBuildPrivataID(buildPrivata.getBuildID());
        bPrivata.setClienteID(cliente.getClienteID());
        buildPrivataDAO.doSave(bPrivata);
        assertNotNull(buildPrivataDAO.doRetrieveById(buildPrivata.getBuildID()), "Retrieved BuildPrivata should not be null.");
        buildPubblicaDAO.doDelete(buildPubblica.getBuildID());
        buildDAO.doDelete(buildPubblica.getBuildID());
        buildPrivataDAO.doDelete(buildPrivata.getBuildID());
        buildDAO.doDelete(buildPrivata.getBuildID());
        clienteDAO.doDelete(cliente.getClienteID());
    }

    // --- CUSTOM ASSERTION HELPERS ---
    private void assertEquals(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format("%s Expected: <%s>, but was: <%s>", message, expected, actual));
        }
    }

    private void assertNotNull(Object obj, String message) {
        if (obj == null) {
            throw new AssertionError(message);
        }
    }

    private void assertNull(Object obj, String message) {
        if (obj != null) {
            throw new AssertionError(message);
        }
    }

    private void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}
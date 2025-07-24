package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.dao.BuildDAO;
import model.dao.BuildPrivataDAO;
import model.dao.ProdottoDAO;
import model.dao.ProdottoDettagliatoDAO;


import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// URL aggiornato per chiarezza: /builds per la lista, /build/... per azioni singole
@WebServlet(name = "BuildServlet", urlPatterns = {"/builds", "/build/create", "/build/details", "/build/delete",
        "/build/copy", "/build/edit"})
public class BuildServlet extends HttpServlet {
    private final BuildDAO buildDAO = new BuildDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final BuildPrivataDAO buildPrivataDAO = new BuildPrivataDAO();
    private final ProdottoDettagliatoDAO prodottoDettagliatoDAO = new ProdottoDettagliatoDAO();
    // CostruzioneDAO non è più necessario e viene rimosso

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        switch (path) {
            case "/builds":
                showBuildsList(req, resp);
                break;
            case "/build/create":
                showConfigurator(req, resp);
                break;
            case "/build/details":
                showBuildDetails(req, resp);
                break;
            case "/build/edit": // <-- NUOVO
                showEditBuildForm(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

      switch (path) {
        case "/build/create":
            saveCustomBuild(req, resp);
            break;
        case "/build/delete":
            handleDeleteBuild(req, resp);
            break;
        case "/build/copy":
            handleCopyBuild(req, resp);
            break;
        case "/build/edit":
            handleUpdateBuild(req, resp);
            break;
        default:
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            break;
    }
    }

    private void showBuildsList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Determina se l'utente è loggato e ottieni il suo ID
        HttpSession session = req.getSession(false);
        Cliente user = (session != null) ? (Cliente) session.getAttribute("user") : null;
        Integer clienteId = (user != null) ? user.getClienteID() : null;

        // 2. USA UN'UNICA CHIAMATA AL DAO POTENTE
        // Passiamo null per min/max price per ottenere tutte le build,
        // e l'ID del cliente (o null se è un guest).
        // Questo metodo ora gestisce tutta la logica di recupero e calcolo del prezzo.
        List<Build> buildsToShow = buildDAO.doRetrieveFiltered(null, null, clienteId);

        // 3. La logica per recuperare le immagini dei case rimane necessaria
        Map<Integer, String> caseImages = new HashMap<>();
        for (Build build : buildsToShow) {
            Prodotto caseProduct = prodottoDAO.doRetrieveById(build.getCasePcID());
            if (caseProduct != null) {
                caseImages.put(build.getBuildID(), caseProduct.getImmaginePath());
            }
        }

        // 4. NON È PIÙ NECESSARIO CALCOLARE I PREZZI QUI!
        // Il DAO ha già popolato i campi totalPrice e discountedPrice nel bean.

        req.setAttribute("builds", buildsToShow);
        req.setAttribute("caseImages", caseImages);
        // Non è più necessario passare buildPrices, perché il prezzo è dentro ogni oggetto 'build'.

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/builds.jsp");
        dispatcher.forward(req, resp);
    }

   private void showConfigurator(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    // 1. Recupera i componenti con dettagli specifici necessari per la logica AJAX/compatibilità.
    // Questi metodi restituiscono già una List<ProdottoDettagliatoDTO>.
    req.setAttribute("cpus", prodottoDettagliatoDAO.doRetrieveAllCPUsWithDetails());
    req.setAttribute("mobos", prodottoDettagliatoDAO.doRetrieveAllMotherboardsWithDetails());
    // Assicurati di aver creato questo metodo nel ProdottoDettagliatoDAO per il formato
    req.setAttribute("cases", prodottoDettagliatoDAO.doRetrieveAllCasesWithDetails());

    // 2. Recupera gli altri componenti come semplici List<Prodotto>.
    List<Prodotto> gpus = prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.GPU);
    List<Prodotto> rams = prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.RAM);
    List<Prodotto> psus = prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.PSU);
    List<Prodotto> storage = prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.Archiviazione);
    List<Prodotto> monitors = prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Monitor);
    List<Prodotto> keyboards = prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Tastiera);
    List<Prodotto> mouses = prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Mouse);
    List<Prodotto> headsets = prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Cuffie);

    // 3. CONVERSIONE: Usa il metodo helper del ProdottoDettagliatoDAO per convertire
    //    le liste di Prodotto in liste di ProdottoDettagliatoDTO.
    //    Questo garantisce che la JSP riceva sempre lo stesso tipo di oggetto.
    req.setAttribute("gpus", prodottoDettagliatoDAO.convertToDettagliato(gpus));
    req.setAttribute("rams", prodottoDettagliatoDAO.convertToDettagliato(rams));
    req.setAttribute("psus", prodottoDettagliatoDAO.convertToDettagliato(psus));
    req.setAttribute("storage", prodottoDettagliatoDAO.convertToDettagliato(storage));
    req.setAttribute("monitors", prodottoDettagliatoDAO.convertToDettagliato(monitors));
    req.setAttribute("keyboards", prodottoDettagliatoDAO.convertToDettagliato(keyboards));
    req.setAttribute("mouses", prodottoDettagliatoDAO.convertToDettagliato(mouses));
    req.setAttribute("headsets", prodottoDettagliatoDAO.convertToDettagliato(headsets));

    // 4. Inoltra alla JSP.
    RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/private-build-configurator.jsp");
    dispatcher.forward(req, resp);
}

    private void saveCustomBuild(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Cliente user = (Cliente) req.getSession().getAttribute("user");

        // MODIFICATO: Crea e popola un singolo oggetto Build con tutti i dati
        Build newBuild = new Build();
        newBuild.setNome(req.getParameter("buildName"));
        newBuild.setCpuID(Integer.parseInt(req.getParameter("cpu")));
        newBuild.setGpuID(Integer.parseInt(req.getParameter("gpu")));
        newBuild.setRamID(Integer.parseInt(req.getParameter("ram")));
        newBuild.setPsuID(Integer.parseInt(req.getParameter("psu")));
        newBuild.setSchedaMadreID(Integer.parseInt(req.getParameter("mobo")));
        newBuild.setCasePcID(Integer.parseInt(req.getParameter("casepc")));
        newBuild.setArchiviazioneID(Integer.parseInt(req.getParameter("storage")));

        // Gestisce le periferiche opzionali
        String headsetId = req.getParameter("headset");
        if (headsetId != null && !headsetId.isEmpty()) newBuild.setCuffieID(Integer.parseInt(headsetId));

        String monitorId = req.getParameter("monitor");
        if (monitorId != null && !monitorId.isEmpty()) newBuild.setMonitorID(Integer.parseInt(monitorId));

        String mouseId = req.getParameter("mouse");
        if (mouseId != null && !mouseId.isEmpty()) newBuild.setMouseID(Integer.parseInt(mouseId));

        String keyboardId = req.getParameter("keyboard");
        if (keyboardId != null && !keyboardId.isEmpty()) newBuild.setTastieraID(Integer.parseInt(keyboardId));

        // Salva l'oggetto Build completo in un'unica operazione
        buildDAO.doSave(newBuild);

        // Collega la nuova build all'utente come build privata
        BuildPrivata buildPrivata = new BuildPrivata();
        buildPrivata.setBuildPrivataID(newBuild.getBuildID());
        buildPrivata.setClienteID(user.getClienteID());
        buildPrivataDAO.doSave(buildPrivata);

        resp.sendRedirect(req.getContextPath() + "/account");
    }

     private void showBuildDetails(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int buildId = Integer.parseInt(req.getParameter("id"));
            Build build = buildDAO.doRetrieveById(buildId); // L'oggetto Build ora contiene tutto

            if (build == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Build non trovata.");
                return;
            }

            BuildPrivata buildPrivata = buildPrivataDAO.doRetrieveById(buildId);

            // MODIFICATO: Recupera i dettagli dei componenti direttamente dall'oggetto Build
            Map<String, Prodotto> components = new HashMap<>();
            components.put("CPU", prodottoDAO.doRetrieveById(build.getCpuID()));
            components.put("GPU", prodottoDAO.doRetrieveById(build.getGpuID()));
            components.put("RAM", prodottoDAO.doRetrieveById(build.getRamID()));
            components.put("PSU", prodottoDAO.doRetrieveById(build.getPsuID()));
            components.put("SchedaMadre", prodottoDAO.doRetrieveById(build.getSchedaMadreID()));
            components.put("CasePC", prodottoDAO.doRetrieveById(build.getCasePcID()));
            components.put("Archiviazione", prodottoDAO.doRetrieveById(build.getArchiviazioneID()));
            if (build.getMouseID() != null) components.put("Mouse", prodottoDAO.doRetrieveById(build.getMouseID()));
            if (build.getMonitorID() != null) components.put("Monitor", prodottoDAO.doRetrieveById(build.getMonitorID()));
            if (build.getCuffieID() != null) components.put("Cuffie", prodottoDAO.doRetrieveById(build.getCuffieID()));
            if (build.getTastieraID() != null) components.put("Tastiera", prodottoDAO.doRetrieveById(build.getTastieraID()));

            req.setAttribute("build", build);
            // Non è più necessario passare "costruzione" alla JSP
            req.setAttribute("buildPrivata", buildPrivata);
            req.setAttribute("components", components);

            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/build-details.jsp");
            dispatcher.forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Build non valido.");
        }
    }

    private void handleDeleteBuild(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Cliente user = (Cliente) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Accesso negato.");
            return;
        }

        try {
            int buildId = Integer.parseInt(req.getParameter("buildId"));
            BuildPrivata buildPrivata = buildPrivataDAO.doRetrieveById(buildId);

            if (buildPrivata != null && buildPrivata.getClienteID() == user.getClienteID()) {
                // La logica non cambia: ON DELETE CASCADE gestisce le tabelle figlie (BuildPrivata)
                buildDAO.doDelete(buildId);
                resp.sendRedirect(req.getContextPath() + "/account");
            } else {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Non sei autorizzato a eliminare questa build.");
            }
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Build non valido.");
        }
    }

    private void handleCopyBuild(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Cliente user = (Cliente) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Devi essere loggato per copiare una build.");
            return;
        }

        try {
            int originalBuildId = Integer.parseInt(req.getParameter("buildId"));
            Build originalBuild = buildDAO.doRetrieveById(originalBuildId);

            if (originalBuild == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Build originale non trovata.");
                return;
            }

            // --- LOGICA DI COPIA SEMPLIFICATA ---
            // 1. Crea il nuovo oggetto Build copiando tutti i dati
            Build copiedBuild = new Build();
            copiedBuild.setNome("Copia di " + originalBuild.getNome());
            copiedBuild.setCpuID(originalBuild.getCpuID());
            copiedBuild.setGpuID(originalBuild.getGpuID());
            copiedBuild.setRamID(originalBuild.getRamID());
            copiedBuild.setPsuID(originalBuild.getPsuID());
            copiedBuild.setSchedaMadreID(originalBuild.getSchedaMadreID());
            copiedBuild.setCasePcID(originalBuild.getCasePcID());
            copiedBuild.setArchiviazioneID(originalBuild.getArchiviazioneID());
            copiedBuild.setMouseID(originalBuild.getMouseID());
            copiedBuild.setMonitorID(originalBuild.getMonitorID());
            copiedBuild.setCuffieID(originalBuild.getCuffieID());
            copiedBuild.setTastieraID(originalBuild.getTastieraID());

            // 2. Salva la nuova build (verrà generato un nuovo ID)
            buildDAO.doSave(copiedBuild);

            // 3. Collega la nuova build all'utente corrente
            BuildPrivata buildPrivata = new BuildPrivata();
            buildPrivata.setBuildPrivataID(copiedBuild.getBuildID());
            buildPrivata.setClienteID(user.getClienteID());
            buildPrivataDAO.doSave(buildPrivata);

            resp.sendRedirect(req.getContextPath() + "/build/details?id=" + copiedBuild.getBuildID());

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Build non valido.");
        }
    }

    /**
     * Mostra la pagina del configuratore pre-popolata con i dati di una build esistente.
     */
    private void showEditBuildForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cliente user = (Cliente) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Devi essere loggato per modificare una build.");
            return;
        }

        try {
            int buildId = Integer.parseInt(req.getParameter("id"));
            Build buildToEdit = buildDAO.doRetrieveById(buildId);
            BuildPrivata buildPrivata = buildPrivataDAO.doRetrieveById(buildId);

            // --- CONTROLLO DI SICUREZZA FONDAMENTALE ---
            // Assicurati che la build esista, sia privata e appartenga all'utente corrente.
            if (buildToEdit == null || buildPrivata == null || buildPrivata.getClienteID() != user.getClienteID()) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Non sei autorizzato a modificare questa build.");
                return;
            }

            // Passa la build da modificare alla JSP. La JSP la userà per preselezionare i valori.
            req.setAttribute("buildToEdit", buildToEdit);

            // Carica tutte le liste di componenti, esattamente come per la creazione di una nuova build.
            // La JSP userà queste liste per popolare i menu a tendina.
            showConfigurator(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Build non valido.");
        }
    }

    /**
     * Gestisce il salvataggio delle modifiche a una build esistente.
     */
    private void handleUpdateBuild(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Cliente user = (Cliente) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Accesso negato.");
            return;
        }

        try {
            int buildId = Integer.parseInt(req.getParameter("buildId"));
            Build buildToUpdate = buildDAO.doRetrieveById(buildId);
            BuildPrivata buildPrivata = buildPrivataDAO.doRetrieveById(buildId);

            // --- CONTROLLO DI SICUREZZA FONDAMENTALE ---
            if (buildToUpdate == null || buildPrivata == null || buildPrivata.getClienteID() != user.getClienteID()) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Non sei autorizzato a modificare questa build.");
                return;
            }

            // Aggiorna l'oggetto Build con i nuovi dati dal form
            buildToUpdate.setNome(req.getParameter("buildName"));
            buildToUpdate.setCpuID(Integer.parseInt(req.getParameter("cpu")));
            buildToUpdate.setGpuID(Integer.parseInt(req.getParameter("gpu")));
            buildToUpdate.setRamID(Integer.parseInt(req.getParameter("ram")));
            buildToUpdate.setPsuID(Integer.parseInt(req.getParameter("psu")));
            buildToUpdate.setSchedaMadreID(Integer.parseInt(req.getParameter("mobo")));
            buildToUpdate.setCasePcID(Integer.parseInt(req.getParameter("casepc")));
            buildToUpdate.setArchiviazioneID(Integer.parseInt(req.getParameter("storage")));

            // Gestisce le periferiche opzionali
            String headsetId = req.getParameter("headset");
            buildToUpdate.setCuffieID((headsetId != null && !headsetId.isEmpty()) ? Integer.parseInt(headsetId) : null);

            String monitorId = req.getParameter("monitor");
            buildToUpdate.setMonitorID((monitorId != null && !monitorId.isEmpty()) ? Integer.parseInt(monitorId) : null);

            String mouseId = req.getParameter("mouse");
            buildToUpdate.setMouseID((mouseId != null && !mouseId.isEmpty()) ? Integer.parseInt(mouseId) : null);

            String keyboardId = req.getParameter("keyboard");
            buildToUpdate.setTastieraID((keyboardId != null && !keyboardId.isEmpty()) ? Integer.parseInt(keyboardId) : null);

            // Chiama il metodo doUpdate del DAO. Il trigger del DB ricalcolerà il prezzo.
            buildDAO.doUpdate(buildToUpdate);

            // Reindirizza alla pagina dei dettagli della build appena modificata
            resp.sendRedirect(req.getContextPath() + "/build/details?id=" + buildId);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Dati del form non validi.");
        }
    }
}
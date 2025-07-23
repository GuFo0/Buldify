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
@WebServlet(name = "BuildServlet", urlPatterns = {"/builds", "/build/create", "/build/details", "/build/delete", "/build/copy"})
public class BuildServlet extends HttpServlet {
    private final BuildDAO buildDAO = new BuildDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final BuildPrivataDAO buildPrivataDAO = new BuildPrivataDAO();
    private final ProdottoDettagliatoDAO prodottoDettagliatoDAO = new ProdottoDettagliatoDAO();
    // CostruzioneDAO non è più necessario e viene rimosso

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/builds".equals(path)) {
            showBuilds(req, resp);
        } else if ("/build/create".equals(path)) {
            showConfigurator(req, resp);
        } else if ("/build/details".equals(path)) {
            showBuildDetails(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/build/create".equals(path)) {
            saveCustomBuild(req, resp);
        } else if ("/build/delete".equals(path)) {
            handleDeleteBuild(req, resp);
        } else if ("/build/copy".equals(path)) {
            handleCopyBuild(req, resp);
        }
    }

    private void showBuilds(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Recupera sempre tutte le build pubbliche
        List<Build> buildsToShow = buildDAO.doRetrieveAllPublic();

        // 2. Controlla se l'utente è loggato
        HttpSession session = req.getSession(false);
        if (session != null) {
            Cliente user = (Cliente) session.getAttribute("user");
            if (user != null) {
                // 3. Se l'utente è loggato, recupera le sue build private e le aggiunge alla lista
                List<Build> privateBuilds = buildDAO.doRetrievePrivateByClienteId(user.getClienteID());
                buildsToShow.addAll(privateBuilds);
                req.setAttribute("privateBuildsForUser", privateBuilds); // <-- AGGIUNGI QUESTA RIGA
            }
        }

        // La logica per calcolare i prezzi e recuperare le immagini rimane la stessa,
        // ma ora opera sulla lista combinata 'buildsToShow'.
        Map<Integer, String> caseImages = new HashMap<>();
        Map<Integer, Double> buildPrices = new HashMap<>();

        for (Build build : buildsToShow) {
            // Logica per l'immagine del case
            Prodotto caseProduct = prodottoDAO.doRetrieveById(build.getCasePcID());
            if (caseProduct != null) {
                caseImages.put(build.getBuildID(), caseProduct.getImmaginePath());
            }

            // Logica per il calcolo del prezzo totale
            double totalPrice = 0;
            totalPrice += prodottoDAO.doRetrieveById(build.getCpuID()).getPrezzo();
            totalPrice += prodottoDAO.doRetrieveById(build.getGpuID()).getPrezzo();
            totalPrice += prodottoDAO.doRetrieveById(build.getRamID()).getPrezzo();
            totalPrice += prodottoDAO.doRetrieveById(build.getPsuID()).getPrezzo();
            totalPrice += prodottoDAO.doRetrieveById(build.getSchedaMadreID()).getPrezzo();
            totalPrice += prodottoDAO.doRetrieveById(build.getCasePcID()).getPrezzo();
            totalPrice += prodottoDAO.doRetrieveById(build.getArchiviazioneID()).getPrezzo();
            if (build.getMouseID() != null) totalPrice += prodottoDAO.doRetrieveById(build.getMouseID()).getPrezzo();
            if (build.getMonitorID() != null)
                totalPrice += prodottoDAO.doRetrieveById(build.getMonitorID()).getPrezzo();
            // ... aggiungi altri componenti opzionali

            buildPrices.put(build.getBuildID(), totalPrice);
        }

        req.setAttribute("builds", buildsToShow);
        req.setAttribute("caseImages", caseImages);
        req.setAttribute("buildPrices", buildPrices);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/builds.jsp");
        dispatcher.forward(req, resp);
    }

    private void showConfigurator(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Per il filtro di compatibilità
        req.setAttribute("cpus", prodottoDettagliatoDAO.doRetrieveAllCPUsWithDetails());
        req.setAttribute("mobos", prodottoDettagliatoDAO.doRetrieveAllMotherboardsWithDetails());

        // Recupera tutti i componenti per i menu a tendina del configuratore
        req.setAttribute("gpus", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.GPU));
        req.setAttribute("rams", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.RAM));
        req.setAttribute("psus", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.PSU));
        req.setAttribute("cases", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.CasePC));
        req.setAttribute("storage", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.Archiviazione));
        req.setAttribute("headsets", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Cuffie));
        req.setAttribute("monitors", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Monitor));
        req.setAttribute("mouses", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Mouse));
        req.setAttribute("keyboards", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Tastiera));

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
}
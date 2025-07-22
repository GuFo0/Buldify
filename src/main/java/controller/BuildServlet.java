package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.*;
import model.dao.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name = "BuildServlet", urlPatterns = {"/build", "/build/create", "/build/details", "/build/delete", "/build/copy"})
public class BuildServlet extends HttpServlet {
    private final BuildDAO buildDAO = new BuildDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final CostruzioneDAO costruzioneDAO = new CostruzioneDAO();
    private final BuildPrivataDAO buildPrivataDAO = new BuildPrivataDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/build".equals(path)) {
            showPublicBuilds(req, resp);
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

    private void showPublicBuilds(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // For now, just show all builds. Filtering logic would be added here.
        Map<Build, Costruzione> builds = buildDAO.doRetrieveAllWithComponents();

        // We need to fetch the case product for each build to get the image
        Map<Integer, Prodotto> caseImages = new HashMap<>();
        for (Costruzione c : builds.values()) {
            Prodotto caseProduct = prodottoDAO.doRetrieveById(c.getCasePcID());
            if (caseProduct != null) {
                caseImages.put(c.getBuildID(), caseProduct);
            }
        }

        req.setAttribute("builds", builds);
        req.setAttribute("caseImages", caseImages);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/builds.jsp");
        dispatcher.forward(req, resp);
    }

    private void showConfigurator(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Fetch all components needed for the builder dropdowns
        req.setAttribute("cpus", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.CPU));
        req.setAttribute("gpus", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.GPU));
        req.setAttribute("rams", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.RAM));
        req.setAttribute("psus", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.PSU));
        req.setAttribute("mobos", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.SchedaMadre));
        req.setAttribute("cases", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.CasePC));
        req.setAttribute("storage", prodottoDAO.doRetrieveByHardwareCategory(Hardware.CategoriaHardware.Archiviazione));
        req.setAttribute("headsets", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Cuffie));
        req.setAttribute("monitors", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Monitor));
        req.setAttribute("mouses", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Mouse));
        req.setAttribute("keyboards", prodottoDAO.doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica.Tastiera));

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/configurator.jsp");
        dispatcher.forward(req, resp);
    }

    private void saveCustomBuild(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Cliente user = (Cliente) req.getSession().getAttribute("user");

        // 1. Create the base Build object
        Build newBuild = new Build();
        newBuild.setNome(req.getParameter("buildName"));
        buildDAO.doSave(newBuild);

        // 2. Create the Costruzione object linking all components
        Costruzione newCostruzione = new Costruzione();
        newCostruzione.setBuildID(newBuild.getBuildID());
        newCostruzione.setCpuID(Integer.parseInt(req.getParameter("cpu")));
        newCostruzione.setGpuID(Integer.parseInt(req.getParameter("gpu")));
        newCostruzione.setRamID(Integer.parseInt(req.getParameter("ram")));
        newCostruzione.setPsuID(Integer.parseInt(req.getParameter("psu")));
        newCostruzione.setSchedaMadreID(Integer.parseInt(req.getParameter("mobo")));
        newCostruzione.setCasePcID(Integer.parseInt(req.getParameter("case")));
        newCostruzione.setArchiviazioneID(Integer.parseInt(req.getParameter("storage"))); // Assuming one storage for simplicity

        // Handle optional peripherals
        String headsetId = req.getParameter("headset");
        if (headsetId != null && !headsetId.isEmpty()) {
            newCostruzione.setCuffieID(Integer.parseInt(headsetId));
        }

        String monitorId = req.getParameter("monitor");
        if (monitorId != null && !monitorId.isEmpty()) {
            newCostruzione.setMonitorID(Integer.parseInt(monitorId));
        }

        String mouseId = req.getParameter("mouse");
        if (mouseId != null && !mouseId.isEmpty()) {
            newCostruzione.setMouseID(Integer.parseInt(mouseId));
        }

        String keyboardId = req.getParameter("keyboard");
        if (keyboardId != null && !keyboardId.isEmpty()) {
            newCostruzione.setTastieraID(Integer.parseInt(keyboardId));
        }

        costruzioneDAO.doSave(newCostruzione);

        // 3. Create the BuildPrivata record to link it to the user
        BuildPrivata buildPrivata = new BuildPrivata();
        buildPrivata.setBuildPrivataID(newBuild.getBuildID());
        buildPrivata.setClienteID(user.getClienteID());
        buildPrivataDAO.doSave(buildPrivata);

        // Redirect to the user's account page to see their new build
        resp.sendRedirect(req.getContextPath() + "/account");
    }

     private void showBuildDetails(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int buildId = Integer.parseInt(req.getParameter("id"));

            Build build = buildDAO.doRetrieveById(buildId);
            if (build == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Build non trovata.");
                return;
            }

            Costruzione costruzione = costruzioneDAO.doRetrieveById(buildId);
            BuildPrivata buildPrivata = buildPrivataDAO.doRetrieveById(buildId); // Check if it's a private build

            // Fetch all product details for the components
            Map<String, Prodotto> components = new HashMap<>();
            components.put("CPU", prodottoDAO.doRetrieveById(costruzione.getCpuID()));
            components.put("GPU", prodottoDAO.doRetrieveById(costruzione.getGpuID()));
            components.put("RAM", prodottoDAO.doRetrieveById(costruzione.getRamID()));
            components.put("PSU", prodottoDAO.doRetrieveById(costruzione.getPsuID()));
            components.put("SchedaMadre", prodottoDAO.doRetrieveById(costruzione.getSchedaMadreID()));
            components.put("CasePC", prodottoDAO.doRetrieveById(costruzione.getCasePcID()));
            components.put("Archiviazione", prodottoDAO.doRetrieveById(costruzione.getArchiviazioneID()));
            if (costruzione.getMouseID() != null) components.put("Mouse", prodottoDAO.doRetrieveById(costruzione.getMouseID()));
            if (costruzione.getMonitorID() != null) components.put("Monitor", prodottoDAO.doRetrieveById(costruzione.getMonitorID()));
            // ... fetch other optional components

            req.setAttribute("build", build);
            req.setAttribute("costruzione", costruzione);
            req.setAttribute("buildPrivata", buildPrivata); // Will be null if it's a public build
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

            // Security Check: Ensure the logged-in user is the owner of this private build
            if (buildPrivata != null && buildPrivata.getClienteID() == user.getClienteID()) {
                // The ON DELETE CASCADE constraints in the DB will handle deleting
                // Costruzione and BuildPrivata when the parent Build is deleted.
                buildDAO.doDelete(buildId);
                resp.sendRedirect(req.getContextPath() + "/account"); // Redirect to account page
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
            Costruzione originalCostruzione = costruzioneDAO.doRetrieveById(originalBuildId);

            if (originalBuild == null || originalCostruzione == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Build originale non trovata.");
                return;
            }

            // --- COPY LOGIC ---
            // 1. Create the new base Build
            Build copiedBuild = new Build();
            copiedBuild.setNome("Copia di " + originalBuild.getNome());
            buildDAO.doSave(copiedBuild); // A new ID is generated

            // 2. Create the new Costruzione, copying all component IDs
            Costruzione copiedCostruzione = new Costruzione();
            copiedCostruzione.setBuildID(copiedBuild.getBuildID()); // Use the NEW build ID
            copiedCostruzione.setCpuID(originalCostruzione.getCpuID());
            copiedCostruzione.setGpuID(originalCostruzione.getGpuID());
            copiedCostruzione.setRamID(originalCostruzione.getRamID());
            copiedCostruzione.setPsuID(originalCostruzione.getPsuID());
            copiedCostruzione.setSchedaMadreID(originalCostruzione.getSchedaMadreID());
            copiedCostruzione.setCasePcID(originalCostruzione.getCasePcID());
            copiedCostruzione.setArchiviazioneID(originalCostruzione.getArchiviazioneID());
            copiedCostruzione.setMouseID(originalCostruzione.getMouseID());
            copiedCostruzione.setMonitorID(originalCostruzione.getMonitorID());
            // ... copy other optional components
            costruzioneDAO.doSave(copiedCostruzione);

            // 3. Create the BuildPrivata record to link the new build to the current user
            BuildPrivata buildPrivata = new BuildPrivata();
            buildPrivata.setBuildPrivataID(copiedBuild.getBuildID());
            buildPrivata.setClienteID(user.getClienteID());
            buildPrivataDAO.doSave(buildPrivata);

            // Redirect to the details page of the NEWLY created build
            resp.sendRedirect(req.getContextPath() + "/build/details?id=" + copiedBuild.getBuildID());

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Build non valido.");
        }
    }
}
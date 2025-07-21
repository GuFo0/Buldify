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

@WebServlet(name = "BuildServlet", urlPatterns = {"/build", "/build/create"})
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
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/build/create".equals(path)) {
            saveCustomBuild(req, resp);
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
}
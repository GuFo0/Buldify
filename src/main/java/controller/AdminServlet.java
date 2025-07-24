package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.*;
import model.dao.*;
import model.daointerface.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// This servlet handles all requests under the /admin/ path
@WebServlet(name = "AdminServlet", urlPatterns = {"/admin/*"})
public class AdminServlet extends HttpServlet {
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final LeafTableCreator leafTableCreator = new LeafTableCreator();

    private final BuildDAO buildDAO = new BuildDAO();
    private final BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null) {
            path = "/dashboard"; // Default to dashboard
        }

        switch (path) {
            case "/users":
                showUserList(req, resp);
                break;
            case "/products":
                showProductList(req, resp);
                break;
            case "/products/add":
                showAddProductForm(req, resp);
                break;
            case "/orders":
                showOrderList(req, resp);
                break;
            case "/publicbuild":
                showPublicBuilds(req, resp);
            case "/publicbuild/create":
                showConfigurator(req, resp);
            case "/dashboard":
            default:
                showDashboard(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if ("/products/add".equals(path)) {
            handleAddProduct(req, resp);
        } else if( "/publicbuild/create".equals(path)){
            savePublicBuild(req, resp);
        }else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void showDashboard(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Fetch some summary data for the dashboard
        long totalUsers = clienteDAO.doRetrieveAll().size();
        long totalProducts = prodottoDAO.doRetrieveAll().size();
        long totalOrders = ordineDAO.doRetrieveAll().size();
        long totalPublicBuilds = buildPubblicaDAO.doRetrieveAll().size();

        req.setAttribute("totalUsers", totalUsers);
        req.setAttribute("totalProducts", totalProducts);
        req.setAttribute("totalOrders", totalOrders);
        req.setAttribute("totalPublicBuilds", totalPublicBuilds);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp");
        dispatcher.forward(req, resp);
    }

    private void showUserList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Cliente> users = clienteDAO.doRetrieveAll();
        req.setAttribute("users", users);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/users.jsp");
        dispatcher.forward(req, resp);
    }

    private void showProductList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Prodotto> products = prodottoDAO.doRetrieveAll();
        req.setAttribute("products", products);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/products.jsp");
        dispatcher.forward(req, resp);
    }

    private void showOrderList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Ordine> orders = ordineDAO.doRetrieveAll(); // You might want to add pagination later
        req.setAttribute("orders", orders);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/orders.jsp");
        dispatcher.forward(req, resp);
    }

    private void showAddProductForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // This page will contain the form to add a new product
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/add-product.jsp");
        dispatcher.forward(req, resp);
    }

    private void handleAddProduct(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // This is a simplified example for adding a CPU. A real implementation
        // would use JavaScript to show/hide form fields based on the selected category.
        String category = req.getParameter("category");

        if ("CPU".equalsIgnoreCase(category)) {
            String nome = req.getParameter("nome");
            String descrizione = req.getParameter("descrizione");
            double prezzo = Double.parseDouble(req.getParameter("prezzo"));
            String marca = req.getParameter("marca");
            int quantita = Integer.parseInt(req.getParameter("quantita"));
            // ... get other CPU-specific parameters

            // Use the LeafTableCreator to simplify product creation
            leafTableCreator.createCpu(nome, descrizione, prezzo, marca, quantita, 0, "/img/placeholder.png",
                    "SocketTest", 4.0f, 8, "AM5", 32); // Example parameters
        }
        // ... else if for GPU, RAM, etc.

        // Redirect back to the product list after adding
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private void showPublicBuilds(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Recupera sempre tutte le build pubbliche
        List<Build> buildsToShow = buildDAO.doRetrieveAllPublic();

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

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/public-builds.jsp");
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

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/admin/public-build-configurator.jsp");
        dispatcher.forward(req, resp);
    }

    private void savePublicBuild(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 1. Create the base Build object
        Build newBuild = new Build();
        newBuild.setNome(req.getParameter("buildName"));

        // 2. Create the Costruzione object linking all components
        newBuild.setCpuID(Integer.parseInt(req.getParameter("cpu")));
        newBuild.setGpuID(Integer.parseInt(req.getParameter("gpu")));
        newBuild.setRamID(Integer.parseInt(req.getParameter("ram")));
        newBuild.setPsuID(Integer.parseInt(req.getParameter("psu")));
        newBuild.setSchedaMadreID(Integer.parseInt(req.getParameter("mobo")));
        newBuild.setCasePcID(Integer.parseInt(req.getParameter("case")));
        newBuild.setArchiviazioneID(Integer.parseInt(req.getParameter("storage"))); // Assuming one storage for simplicity

        // Handle optional peripherals
        String headsetId = req.getParameter("headset");
        if (headsetId != null && !headsetId.isEmpty()) {
            newBuild.setCuffieID(Integer.parseInt(headsetId));
        }

        String monitorId = req.getParameter("monitor");
        if (monitorId != null && !monitorId.isEmpty()) {
            newBuild.setMonitorID(Integer.parseInt(monitorId));
        }

        String mouseId = req.getParameter("mouse");
        if (mouseId != null && !mouseId.isEmpty()) {
            newBuild.setMouseID(Integer.parseInt(mouseId));
        }

        String keyboardId = req.getParameter("keyboard");
        if (keyboardId != null && !keyboardId.isEmpty()) {
            newBuild.setTastieraID(Integer.parseInt(keyboardId));
        }

        buildDAO.doSave(newBuild);

        // 3. Create the BuildPrivata record to link it to the user
        BuildPubblica buildPubblica = new BuildPubblica();
        buildPubblica.setBuildPubblicaID(newBuild.getBuildID());
        buildPubblica.setSconto(Double.parseDouble(req.getParameter("sale")));
        buildPubblicaDAO.doSave(buildPubblica);

        // Redirect to the user's account page to see their new build
        resp.sendRedirect(req.getContextPath() + "/admin/publicbuild");
    }
}

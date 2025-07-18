package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Cliente;
import model.bean.Ordine;
import model.bean.Prodotto;
import model.dao.ClienteDAO;
import model.dao.OrdineDAO;
import model.dao.ProdottoDAO;
import model.daointerface.LeafTableCreator;

import java.io.IOException;
import java.util.List;

// This servlet handles all requests under the /admin/ path
@WebServlet(name = "AdminServlet", urlPatterns = {"/admin/*"})
public class AdminServlet extends HttpServlet {
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final LeafTableCreator leafTableCreator = new LeafTableCreator();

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
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void showDashboard(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Fetch some summary data for the dashboard
        long totalUsers = clienteDAO.doRetrieveAll().size();
        long totalProducts = prodottoDAO.doRetrieveAll().size();
        long totalOrders = ordineDAO.doRetrieveAll().size();

        req.setAttribute("totalUsers", totalUsers);
        req.setAttribute("totalProducts", totalProducts);
        req.setAttribute("totalOrders", totalOrders);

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
}
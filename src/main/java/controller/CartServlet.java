package controller;

import model.bean.Carrello;
import model.bean.Prodotto;
import model.daointerface.CarrelloManager; // Import the new manager
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Get the detailed cart using the manager
        Map<Carrello, Prodotto> detailedCart = CarrelloManager.getCartWithDetails(req);

        // 2. Calculate the total
        double total = 0.0;
        for (Map.Entry<Carrello, Prodotto> entry : detailedCart.entrySet()) {
            total += entry.getValue().getPrezzo() * entry.getKey().getQuantita();
        }

        // 3. Set attributes for the JSP
        req.setAttribute("detailedCart", detailedCart);
        req.setAttribute("cartTotal", total);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/cart.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Azione non specificata");
            return;
        }

        try {
            int productId = Integer.parseInt(req.getParameter("productId"));

            switch (action) {
                case "add":
                    int quantity = Integer.parseInt(req.getParameter("quantity"));
                    CarrelloManager.addItem(req, productId, quantity);
                    break;
                case "update":
                    int newQuantity = Integer.parseInt(req.getParameter("quantity"));
                    CarrelloManager.updateItemQuantity(req, productId, newQuantity);
                    break;
                case "remove":
                    CarrelloManager.deleteItem(req, productId);
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Azione non valida");
                    return;
            }
            resp.sendRedirect(req.getContextPath() + "/cart");

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Prodotto o quantità non validi");
        }
    }
}
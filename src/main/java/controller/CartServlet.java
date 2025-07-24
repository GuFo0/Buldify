package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.*;
import model.dao.BuildDAO;
import model.dao.BuildPubblicaDAO;
import model.dao.ProdottoDAO;
import model.daointerface.CarrelloManager; // Nome aggiornato

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Il compito del doGet è preparare la struttura dati complessa per la JSP.
        Map<String, Object> cartData = CarrelloManager.getCartDataForView(req);

        // Passa l'intera mappa alla JSP come un singolo attributo.
        req.setAttribute("cartData", cartData);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/cart.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // Questo metodo serve come fallback per l'aggiunta di prodotti singoli
        // se JavaScript è disabilitato. Le operazioni AJAX sono gestite dall'ApiServlet.
        try {
            String action = req.getParameter("action");
            if ("add".equals(action)) {
                int productId = Integer.parseInt(req.getParameter("productId"));
                int quantity = (req.getParameter("quantity") != null) ? Integer.parseInt(req.getParameter("quantity")) : 1;
                Carrello itemSingolo = new Carrello();
                itemSingolo.setProdottoID(productId);
                itemSingolo.setQuantita(quantity);
                itemSingolo.setBuildID(null);
                CarrelloManager.addItem(req, itemSingolo);
            }
            // Le azioni di update e remove sono gestite principalmente da AJAX,
            // ma potrebbero essere aggiunte qui per un fallback completo.

            resp.sendRedirect(req.getContextPath() + "/cart");
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Prodotto o quantità non validi");
        }
    }


}
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Build;
import model.bean.Carrello;
import model.dao.BuildDAO;
import model.daointerface.CarrelloManager;

import java.io.IOException;

@WebServlet("/build-to-cart")
public class BuildToCartServlet extends HttpServlet {

    private final BuildDAO buildDAO = new BuildDAO();

    @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    try {
        int buildId = Integer.parseInt(req.getParameter("buildId"));
        Build build = buildDAO.doRetrieveById(buildId);

        if (build == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Build non trovata.");
            return;
        }

        // Chiama il nuovo metodo centralizzato del manager
        CarrelloManager.addBuildToCart(req, build);

        resp.sendRedirect(req.getContextPath() + "/cart");

    } catch (NumberFormatException e) {
        resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Build non valido.");
    }
}

    /**
     * Metodo helper per creare un oggetto Carrello e passarlo al manager.
     */
    private void addItemToCart(HttpServletRequest req, int productId, int quantity, int buildId) {
        Carrello item = new Carrello();
        item.setProdottoID(productId);
        item.setQuantita(quantity);
        item.setBuildID(buildId); // Associa questo item alla build

        CarrelloManager.addItem(req, item);
    }
}
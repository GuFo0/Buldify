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

            // Aggiungi i componenti obbligatori
            addItemToCart(req, build.getCpuID(), 1, buildId);
            addItemToCart(req, build.getGpuID(), 1, buildId);
            addItemToCart(req, build.getRamID(), 1, buildId);
            addItemToCart(req, build.getPsuID(), 1, buildId);
            addItemToCart(req, build.getSchedaMadreID(), 1, buildId);
            addItemToCart(req, build.getCasePcID(), 1, buildId);
            addItemToCart(req, build.getArchiviazioneID(), 1, buildId);

            // Aggiungi i componenti opzionali solo se presenti
            if (build.getMouseID() != null) addItemToCart(req, build.getMouseID(), 1, buildId);
            if (build.getMonitorID() != null) addItemToCart(req, build.getMonitorID(), 1, buildId);
            if (build.getCuffieID() != null) addItemToCart(req, build.getCuffieID(), 1, buildId);
            if (build.getTastieraID() != null) addItemToCart(req, build.getTastieraID(), 1, buildId);

            // Reindirizza l'utente alla pagina del carrello per vedere i prodotti aggiunti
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
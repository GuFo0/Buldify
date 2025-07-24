package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.dao.*;
import model.daointerface.CarrelloManager;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final AcquistoDAO acquistoDAO = new AcquistoDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Mostra la pagina di checkout con il riepilogo dell'ordine
        Map<String, Object> cartData = CarrelloManager.getCartDataForView(req);
        req.setAttribute("cartData", cartData);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/checkout.jsp");
        dispatcher.forward(req, resp);
    }

  @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Cliente user = (session != null) ? (Cliente) session.getAttribute("user") : null;

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        Map<String, Object> cartData = CarrelloManager.getCartDataForView(req);
        double total = (double) cartData.get("total");

        List<Map<String, Object>> buildGroups = (List<Map<String, Object>>) cartData.get("buildGroups");
        List<Map<String, Object>> singleItems = (List<Map<String, Object>>) cartData.get("singleItems");
        if (buildGroups.isEmpty() && singleItems.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/cart?error=empty");
            return;
        }

        Ordine ordine = new Ordine();
        ordine.setClienteID(user.getClienteID());
        ordine.setDataOrdine(Timestamp.from(Instant.now()));
        ordine.setStato(Ordine.StatoOrdine.Elaborazione);
        ordine.setTotale(total);
        ordine.setIndirizzoSpedizione(req.getParameter("indirizzo"));
        ordine.setCAPSpedizione(req.getParameter("cap"));
        ordineDAO.doSave(ordine);

        // --- LOGICA DI CREAZIONE ACQUISTO CORRETTA ---

        // Aggiungi i componenti delle build
        for (Map<String, Object> buildGroup : buildGroups) {
            List<Map<String, Object>> components = (List<Map<String, Object>>) buildGroup.get("components");
            for (Map<String, Object> componentMap : components) {
                Prodotto p = (Prodotto) componentMap.get("prodotto");
                // Estrai l'oggetto Carrello e da lì prendi la quantità
                Carrello c = (Carrello) componentMap.get("carrelloItem");
                int q = c.getQuantita();
                creaAcquisto(ordine.getOrdineID(), p, q);
            }
        }

        // Aggiungi i prodotti singoli
        for (Map<String, Object> itemMap : singleItems) {
            Prodotto p = (Prodotto) itemMap.get("prodotto");
            // Estrai l'oggetto Carrello e da lì prendi la quantità
            Carrello c = (Carrello) itemMap.get("carrelloItem");
            int q = c.getQuantita();
            creaAcquisto(ordine.getOrdineID(), p, q);
        }

        CarrelloManager.clearCart(req);

        session.setAttribute("lastOrderId", ordine.getOrdineID());
        resp.sendRedirect(req.getContextPath() + "/order-confirmation");
    }

/**
 * Metodo helper per creare un Acquisto e aggiornare l'inventario.
 * Incapsula la logica duplicata per evitare ripetizioni.
 */
private void creaAcquisto(int ordineId, Prodotto prodotto, int quantita) {
    Acquisto acquisto = new Acquisto();
    acquisto.setOrdineID(ordineId);
    acquisto.setProdottoID(prodotto.getProdottoID());
    acquisto.setQuantita(quantita);
    acquisto.setPrezzoSingolo(prodotto.getPrezzo()); // Salva il prezzo al momento dell'acquisto
    acquistoDAO.doSave(acquisto);

    // Aggiorna la quantità del prodotto in magazzino
    prodotto.setQuantita(prodotto.getQuantita() - quantita);
    prodottoDAO.doUpdate(prodotto);
}




}
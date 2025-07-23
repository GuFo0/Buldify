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
        Map<String, Object> cartData = CarrelloManager.getCartDataForJson(req); // Riusiamo il metodo dell'ApiServlet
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

        // 1. Recupera i dati del carrello usando lo stesso metodo helper della vista
        Map<String, Object> cartData = CarrelloManager.getCartDataForView(req);
        double total = (double) cartData.get("total");

        // Se il carrello è vuoto, non procedere
        List<Map<String, Object>> buildGroups = (List<Map<String, Object>>) cartData.get("buildGroups");
        List<Map<String, Object>> singleItems = (List<Map<String, Object>>) cartData.get("singleItems");
        if (buildGroups.isEmpty() && singleItems.isEmpty()) {
            // Reindirizza al carrello con un messaggio di errore (opzionale)
            resp.sendRedirect(req.getContextPath() + "/cart?error=empty");
            return;
        }

        // 2. Crea l'oggetto Ordine
        Ordine ordine = new Ordine();
        ordine.setClienteID(user.getClienteID());
        ordine.setDataOrdine(Timestamp.from(Instant.now()));
        ordine.setStato(Ordine.StatoOrdine.Elaborazione);
        ordine.setTotale(total);
        ordine.setIndirizzoSpedizione(req.getParameter("indirizzo"));
        ordine.setCAPSpedizione(req.getParameter("cap"));
        ordineDAO.doSave(ordine); // Salva l'ordine e ottiene l'ID

        // 3. Crea gli oggetti Acquisto per ogni item nel carrello, ciclando su entrambe le liste

        // Aggiungi i componenti delle build
        for (Map<String, Object> buildGroup : buildGroups) {
            List<Map<String, Object>> components = (List<Map<String, Object>>) buildGroup.get("components");
            for (Map<String, Object> component : components) {
                Prodotto p = (Prodotto) component.get("prodotto");
                int q = (int) component.get("quantita");
                creaAcquisto(ordine.getOrdineID(), p, q);
            }
        }

        // Aggiungi i prodotti singoli
        for (Map<String, Object> item : singleItems) {
            Prodotto p = (Prodotto) item.get("prodotto");
            int q = (int) item.get("quantita");
            creaAcquisto(ordine.getOrdineID(), p, q);
        }

        // 4. Svuota il carrello dell'utente
        CarrelloManager.clearCart(req);

        // 5. Reindirizza a una pagina di conferma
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
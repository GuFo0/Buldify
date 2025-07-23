package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/order-confirmation")
public class OrderConfirmationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        // Controlla se l'attributo 'lastOrderId' esiste nella sessione.
        // Questo attributo viene impostato solo dal CheckoutServlet dopo un acquisto.
        if (session != null && session.getAttribute("lastOrderId") != null) {

            // Recupera l'ID dell'ordine e lo passa come attributo alla richiesta
            Integer orderId = (Integer) session.getAttribute("lastOrderId");
            req.setAttribute("confirmedOrderId", orderId);

            // Rimuove l'attributo dalla sessione.
            // Questo è FONDAMENTALE per la sicurezza: impedisce all'utente di ricaricare
            // la pagina di conferma più e più volte. La conferma si può vedere una sola volta.
            session.removeAttribute("lastOrderId");

            // Inoltra alla JSP per la visualizzazione
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/order-confirmation.jsp");
            dispatcher.forward(req, resp);

        } else {
            // Se un utente cerca di accedere a questa pagina direttamente senza aver
            // completato un ordine, viene reindirizzato alla home page.
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }
}
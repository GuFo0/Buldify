package controller;

import model.bean.Cliente;
import model.bean.Ordine;
import model.dao.ClienteDAO;
import model.dao.OrdineDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.daointerface.CarrelloManager;
import util.PasswordUtils;

import java.io.IOException;
import java.util.List;

@WebServlet("/account")
public class AccountServlet extends HttpServlet {
    private final OrdineDAO ordineDAO = new OrdineDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Cliente user = (session != null) ? (Cliente) session.getAttribute("user") : null;

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        String action = req.getParameter("action");

        if ("edit".equals(action)) {
            // Mostra il form di modifica
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/editProfile.jsp");
            dispatcher.forward(req, resp);
        } else {
            // Mostra la pagina account normale
            List<Ordine> orders = ordineDAO.doRetrieveByClienteId(user.getClienteID());
            req.setAttribute("orders", orders);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/account.jsp");
            dispatcher.forward(req, resp);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Cliente user = (session != null) ? (Cliente) session.getAttribute("user") : null;

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        String action = req.getParameter("action");

        if ("updateProfile".equals(action)) {
            // Aggiorna i dati del profilo
            user.setNome(req.getParameter("username"));
            user.setCognome(req.getParameter("cognome"));
            user.setEmail(req.getParameter("email"));
            user.setTelefono(req.getParameter("telefono"));
            user.setIndirizzo(req.getParameter("indirizzo"));
            user.setCap(req.getParameter("cap"));

            // Gestione cambio password solo se compilata
            String currentPassword = req.getParameter("currentPassword");
            String newPassword = req.getParameter("newPassword");
            String confirmPassword = req.getParameter("confirmPassword");

            if (currentPassword != null && !currentPassword.isEmpty()
                    && newPassword != null && !newPassword.isEmpty()) {

                if (!PasswordUtils.checkPassword(currentPassword, user.getPasswordHash())) {
                    req.setAttribute("error", "La password attuale non è corretta.");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/editProfile.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }

                if (!newPassword.equals(confirmPassword)) {
                    req.setAttribute("error", "Le nuove password non coincidono.");
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/editProfile.jsp");
                    dispatcher.forward(req, resp);
                    return;
                }

                String hashedPassword = PasswordUtils.hashPassword(newPassword);
                user.setPasswordHash(hashedPassword);
            }

            clienteDAO.doUpdate(user);
            session.setAttribute("user", user);

            resp.sendRedirect(req.getContextPath() + "/account?success=profile");
        }
    }
}
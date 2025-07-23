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

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Cliente user = (session != null) ? (Cliente) session.getAttribute("user") : null;

        if (user == null) {
            // User is not logged in, redirect to login page
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        // User is logged in, fetch their orders
        List<Ordine> orders = ordineDAO.doRetrieveByClienteId(user.getClienteID());
        req.setAttribute("orders", orders);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/account.jsp");
        dispatcher.forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Cliente user = (session != null) ? (Cliente) session.getAttribute("user") : null;

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        String username = req.getParameter("username");
        String cognome = req.getParameter("Cognome");
        String email = req.getParameter("Email");
        String telefono = req.getParameter("Telefono");
        String indirizzo = req.getParameter("Indirizzo");
        String cap = req.getParameter("CAP");

        String oldPassword = req.getParameter("oldPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        if (!oldPassword.equals(confirmPassword)) {
            req.setAttribute("error", "Password non valida.");
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/login.jsp");
            dispatcher.forward(req, resp);
        }

        String hashedPassword = PasswordUtils.hashPassword(newPassword);
        user.setPasswordHash(hashedPassword);

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.doUpdate(user);

        resp.sendRedirect(req.getContextPath() + "/profilo?success=password");
    }
}
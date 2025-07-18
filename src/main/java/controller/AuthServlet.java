package controller;

import model.bean.Carrello;
import model.bean.Cliente;
import model.dao.ClienteDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.daointerface.CarrelloManager;

import java.io.IOException;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession session = req.getSession(false); // Don't create a new session if one doesn't exist
            if (session != null) {
                session.invalidate();
            }
            resp.sendRedirect(req.getContextPath() + "/");
        } else {
            // Show login or registration page
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/login.jsp");
            dispatcher.forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("login".equals(action)) {
            // In a real app, you would retrieve the user by email and then verify the hashed password.
            // This is a simplified example.
            Cliente cliente = clienteDAO.doRetrieveByEmailAndPassword(req.getParameter("email"), req.getParameter("password"));

            // In AuthServlet.java, inside the successful login block

            if (cliente != null) {
                HttpSession session = req.getSession(true);
                session.setAttribute("user", cliente);

                // --- MERGE THE CART HERE ---
                CarrelloManager.mergeGuestCartWithUserCart(session, cliente);

                resp.sendRedirect(req.getContextPath() + "/");
            } else {
                req.setAttribute("error", "Email o password non validi.");
                RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/login.jsp");
                dispatcher.forward(req, resp);
            }
        } else if ("register".equals(action)) {
            // Handle registration logic
            Cliente newCliente = new Cliente();
            newCliente.setNome(req.getParameter("nome"));
            newCliente.setCognome(req.getParameter("cognome"));
            newCliente.setEmail(req.getParameter("email"));
            // IMPORTANT: In a real application, you MUST hash the password before saving!
            newCliente.setPasswordHash(req.getParameter("password"));
            clienteDAO.doSave(newCliente);

            // Automatically log the user in after registration
            HttpSession session = req.getSession(true);
            session.setAttribute("user", newCliente);
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }
}
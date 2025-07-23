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

import javax.crypto.SecretKeyFactory;

import util.PasswordUtils;

import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.net.PasswordAuthentication;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Arrays;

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
            handleLogin(req, resp);
        } else if ("register".equals(action)) {
            handleRegister(req, resp);
        }
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // 1. Retrieve the user by email ONLY.
        Cliente cliente = clienteDAO.doRetrieveByEmail(email); // You will need to create this DAO method

        // 2. Check if user exists AND if the password matches the stored hash.
        if (cliente != null && PasswordUtils.checkPassword(password, cliente.getPasswordHash())) {
            // --- SUCCESSFUL LOGIN ---
            HttpSession session = req.getSession(true);
            session.setAttribute("user", cliente);

            // Merge the guest cart with the user's DB cart
            CarrelloManager.mergeGuestCartWithUserCart(session, cliente);

            resp.sendRedirect(req.getContextPath() + "/");
        } else {
            // --- FAILED LOGIN ---
            req.setAttribute("error", "Email o password non validi.");
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/login.jsp");
            dispatcher.forward(req, resp);
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        Cliente newCliente = new Cliente();
        newCliente.setNome(req.getParameter("nome"));
        newCliente.setCognome(req.getParameter("cognome"));
        newCliente.setEmail(req.getParameter("email"));
        newCliente.setIndirizzo(req.getParameter("indirizzo"));
        newCliente.setCap(req.getParameter("cap"));
        newCliente.setTelefono(req.getParameter("telefono"));

        // --- HASH THE PASSWORD BEFORE SAVING ---
        String plaintextPassword = req.getParameter("password");
        String hashedPassword = PasswordUtils.hashPassword(plaintextPassword);
        newCliente.setPasswordHash(hashedPassword);

        // Check if email already exists
        if (clienteDAO.doRetrieveByEmail(newCliente.getEmail()) != null) {
            req.setAttribute("error", "Un account con questa email esiste già.");
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/login.jsp");
            dispatcher.forward(req, resp);
            return;
        }

        clienteDAO.doSave(newCliente);

        // Automatically log the user in after registration
        HttpSession session = req.getSession(true);
        session.setAttribute("user", newCliente);
        resp.sendRedirect(req.getContextPath() + "/");
    }
}
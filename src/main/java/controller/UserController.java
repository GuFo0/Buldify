
// UserController.java - Manages user authentication and profile
package it.unisa.buildify.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/user/*")
public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private UserDAO userDAO;
       
    public UserController() {
        super();
        userDAO = new UserDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        
        if (path == null) {
            path = "/";
        }
        
        switch (path) {
            case "/login":
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
                break;
            case "/register":
                request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
                break;
            case "/logout":
                HttpSession session = request.getSession(false);
                if (session != null) {
                    session.invalidate();
                }
                response.sendRedirect(request.getContextPath() + "/controller/home");
                break;
            case "/profile":
                HttpSession profileSession = request.getSession(false);
                if (profileSession != null && profileSession.getAttribute("user") != null) {
                    request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/user/login");
                }
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/controller/home");
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        
        if (path == null) {
            path = "/";
        }
        
        switch (path) {
            case "/login":
                loginUser(request, response);
                break;
            case "/register":
                registerUser(request, response);
                break;
            case "/update":
                updateProfile(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/controller/home");
                break;
        }
    }
    
    private void loginUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        User user = userDAO.checkLogin(email, password);
        
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect(request.getContextPath() + "/controller/home");
        } else {
            request.setAttribute("errorMessage", "Invalid email or password");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
    
    private void registerUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
                String nome = request.getParameter("nome");
                String cognome = request.getParameter("cognome");
                String email = request.getParameter("email");
                String indirizzo = request.getParameter("indirizzo");
                String tel = request.getParameter("tel");
                String password = request.getParameter("password");
                String cap = request.getParameter("cap");


                String url = "jdbc:mysql://localhost:3306/loginDB";
                String dbUser = "root";
                String dbPassword = "password";

                response.setContentType("text/html");
                PrintWriter out = response.getWriter();

                try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {

                    String checkQuery = "SELECT 1 FROM Cliente WHERE email = ?";
                    PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
                    checkStmt.setString(1, email);
                    var resultSet = checkStmt.executeQuery();

                    if (resultSet.next()) {
                        response.getWriter().println("<h2>Errore: l'email è già registrata!</h2>");

                    } else {

                        String query = "INSERT INTO Cliente(nome, cognome, email,telefono, password, indirizzo, cap) VALUES (?, ?, ?, ?, ?, ?, ?)";
                        PreparedStatement stmt = conn.prepareStatement(query);
                        stmt.setString(1, nome);
                        stmt.setString(2, cognome);
                        stmt.setString(3, email);
                        stmt.setString(4, tel);
                        stmt.setString(5, password);
                        stmt.setString(6, indirizzo);
                        stmt.setString(7, cap);
                        stmt.executeUpdate();
                        stmt.close();
                        conn.close();

                        response.setContentType("text/html");
                        response.getWriter().println("<h2>Registrazione completata con successo!</h2>");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    response.getWriter().println("<h2>Errore durante la registrazione!</h2>");
                }
            }
        }
    }
    
    private void updateProfile(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }
        
        User currentUser = (User) session.getAttribute("user");
        int userId = currentUser.getId();
        
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String shippingAddress = request.getParameter("shippingAddress");
        
        // Update user
        User updatedUser = userDAO.getUserById(userId);
        updatedUser.setFirstName(firstName);
        updatedUser.setLastName(lastName);
        updatedUser.setShippingAddress(shippingAddress);
        
        userDAO.updateUser(updatedUser);
        
        // Update session
        session.setAttribute("user", updatedUser);
        
        request.setAttribute("successMessage", "Profile updated successfully");
        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
    }
}
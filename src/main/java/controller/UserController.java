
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
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String shippingAddress = request.getParameter("shippingAddress");
        
        // Validate inputs
        if (firstName == null || lastName == null || dateOfBirth == null || 
            email == null || password == null || shippingAddress == null ||
            firstName.trim().isEmpty() || lastName.trim().isEmpty() || dateOfBirth.trim().isEmpty() || 
            email.trim().isEmpty() || password.trim().isEmpty() || shippingAddress.trim().isEmpty()) {
            
            request.setAttribute("errorMessage", "All fields are required");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }
        
        // Check if email already exists
        if (userDAO.getUserByEmail(email) != null) {
            request.setAttribute("errorMessage", "Email already registered");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }
        
        // Create user
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setDateOfBirth(dateOfBirth);
        user.setEmail(email);
        user.setPassword(password); // In a real app, encrypt this
        user.setShippingAddress(shippingAddress);
        
        userDAO.insertUser(user);
        
        // Auto login after registration
        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        response.sendRedirect(request.getContextPath() + "/controller/home");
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
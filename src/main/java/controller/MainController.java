package controller;// MainController.java - The front controller that handles routing


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/controller/*")
public class MainController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public MainController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
    
    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        if (path == null) {
            path = "/";
        }
        
        switch (path) {
            case "/home":
                request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
                break;
            case "/offers":
                request.getRequestDispatcher("/WEB-INF/views/offers.jsp").forward(request, response);
                break;
            case "/configurator":
                request.getRequestDispatcher("/WEB-INF/views/configurator.jsp").forward(request, response);
                break;
            case "/configurations":
                request.getRequestDispatcher("/WEB-INF/views/configurations.jsp").forward(request, response);
                break;
            case "/catalog":
                request.getRequestDispatcher("/WEB-INF/views/catalog.jsp").forward(request, response);
                break;
            case "/support":
                request.getRequestDispatcher("/WEB-INF/views/support.jsp").forward(request, response);
                break;
            case "/cart":
                request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
                break;
            case "/profile":
                request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/controller/home");
                break;
        }
    }
}



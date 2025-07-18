package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.Cliente;

import java.io.IOException;

// This filter protects all URLs starting with /admin/
@WebFilter("/admin/*")
public class AdminFilter implements Filter {

    private static final int ADMIN_USER_ID = 1;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        boolean isAdmin = false;
        if (session != null) {
            Cliente user = (Cliente) session.getAttribute("user");
            if (user != null && user.getClienteID() == ADMIN_USER_ID) {
                isAdmin = true;
            }
        }

        if (isAdmin) {
            // User is an admin, allow the request to proceed to the servlet
            chain.doFilter(request, response);
        } else {
            // User is not an admin or not logged in, redirect to home page or a login page
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Accesso negato.");
        }
    }

    // Other filter methods (init, destroy) can be left empty for this simple case
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void destroy() {}
}
package controller;

import model.bean.Prodotto;
import model.dao.ProdottoDAO;
import model.viewmodel.CartItem; // A simple ViewModel to hold product and quantity

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private static final String CART_COOKIE_NAME = "shoppingCart";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // This method is for VIEWING the cart
        Map<Integer, Integer> cartMap = getCartFromCookies(req);
        List<CartItem> cartItems = new ArrayList<>();
        double total = 0.0;

        if (cartMap != null) {
            for (Map.Entry<Integer, Integer> entry : cartMap.entrySet()) {
                Prodotto prodotto = prodottoDAO.doRetrieveById(entry.getKey());
                if (prodotto != null) {
                    cartItems.add(new CartItem(prodotto, entry.getValue()));
                    total += prodotto.getPrezzo() * entry.getValue();
                }
            }
        }

        req.setAttribute("cartItems", cartItems);
        req.setAttribute("cartTotal", total);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/cart.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // This method is for MODIFYING the cart (add, update, remove)
        String action = req.getParameter("action");
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Azione non specificata");
            return;
        }

        Map<Integer, Integer> cartMap = getCartFromCookies(req);
        if (cartMap == null) {
            cartMap = new HashMap<>();
        }

        try {
            int productId = Integer.parseInt(req.getParameter("productId"));

            switch (action) {
                case "add":
                    int quantity = 1; // Default quantity
                    if (req.getParameter("quantity") != null) {
                        quantity = Integer.parseInt(req.getParameter("quantity"));
                    }
                    cartMap.put(productId, cartMap.getOrDefault(productId, 0) + quantity);
                    break;
                case "update":
                    int newQuantity = Integer.parseInt(req.getParameter("quantity"));
                    if (newQuantity > 0) {
                        cartMap.put(productId, newQuantity);
                    } else {
                        cartMap.remove(productId); // Remove if quantity is 0 or less
                    }
                    break;
                case "remove":
                    cartMap.remove(productId);
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Azione non valida");
                    return;
            }

            saveCartToCookies(resp, cartMap);
            resp.sendRedirect(req.getContextPath() + "/cart"); // Redirect back to the cart view

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Prodotto o quantità non validi");
        }
    }

    private Map<Integer, Integer> getCartFromCookies(HttpServletRequest req) {
        Cookie[] cookies = req.getCookies();
        if (cookies == null) return null;

        for (Cookie cookie : cookies) {
            if (cookie.getName().equals(CART_COOKIE_NAME)) {
                return parseCartCookie(cookie.getValue());
            }
        }
        return null;
    }

    private void saveCartToCookies(HttpServletResponse resp, Map<Integer, Integer> cartMap) {
        String cookieValue = cartMap.entrySet().stream()
                .map(entry -> entry.getKey() + ":" + entry.getValue())
                .collect(Collectors.joining("."));

        Cookie cookie = new Cookie(CART_COOKIE_NAME, cookieValue);
        cookie.setPath("/"); // Make cookie available for the whole application
        cookie.setMaxAge(60 * 60 * 24 * 7); // 7 days
        resp.addCookie(cookie);
    }

    private Map<Integer, Integer> parseCartCookie(String value) {
        Map<Integer, Integer> cartMap = new HashMap<>();
        if (value == null || value.isEmpty()) return cartMap;

        String[] items = value.split("\\.");
        for (String item : items) {
            String[] parts = item.split(":");
            if (parts.length == 2) {
                try {
                    int productId = Integer.parseInt(parts[0]);
                    int quantity = Integer.parseInt(parts[1]);
                    cartMap.put(productId, quantity);
                } catch (NumberFormatException e) {
                    // Ignore malformed parts of the cookie
                }
            }
        }
        return cartMap;
    }
}
// CartController.java - Manages shopping cart
package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.CartItem;
import model.Configuration;
import model.Product;
import model.dao.ConfigurationDAO;
import model.dao.ProductDAO;

@WebServlet("/cart/*")
public class CartController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private ProductDAO productDAO;
    private ConfigurationDAO configurationDAO;
       
    public CartController() {
        super();
        productDAO = new ProductDAO();
        configurationDAO = new ConfigurationDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        
        if (path == null) {
            path = "/";
        }
        
        switch (path) {
            case "/view":
                viewCart(request, response);
                break;
            case "/checkout":
                checkout(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/cart/view");
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        
        if (path == null) {
            path = "/";
        }
        
        switch (path) {
            case "/add":
                addToCart(request, response);
                break;
            case "/update":
                updateCart(request, response);
                break;
            case "/remove":
                removeFromCart(request, response);
                break;
            case "/process-payment":
                processPayment(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/cart/view");
                break;
        }
    }
    
    private void viewCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        // Get product cart
        Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
        if (productCart == null) {
            productCart = new HashMap<>();
            session.setAttribute("productCart", productCart);
        }
        
        // Get config cart
        Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
        if (configCart == null) {
            configCart = new HashMap<>();
            session.setAttribute("configCart", configCart);
        }
        
        // Prepare cart items for display
        List<CartItem> cartItems = new ArrayList<>();
        double totalPrice = 0.0;
        
        // Add products to cart items
        for (Map.Entry<Integer, Integer> entry : productCart.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();
            
            Product product = productDAO.getProductById(productId);
            if (product != null) {
                CartItem item = new CartItem();
                item.setId(productId);
                item.setType("product");
                item.setName(product.getName());
                item.setPrice(product.getPrice());
                item.setQuantity(quantity);
                item.setSubtotal(product.getPrice() * quantity);
                
                cartItems.add(item);
                totalPrice += item.getSubtotal();
            }
        }
        
        // Add configurations to cart items
        for (Map.Entry<Integer, Integer> entry : configCart.entrySet()) {
            int configId = entry.getKey();
            int quantity = entry.getValue();
            
            Configuration config = configurationDAO.getConfigurationById(configId);
            if (config != null) {
                CartItem item = new CartItem();
                item.setId(configId);
                item.setType("config");
                item.setName(config.getName());
                item.setPrice(config.getTotalPrice());
                item.setQuantity(quantity);
                item.setSubtotal(config.getTotalPrice() * quantity);
                
                cartItems.add(item);
                totalPrice += item.getSubtotal();
            }
        }
        
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("totalPrice", totalPrice);
        
        request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
    }
    
    private void addToCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String type = request.getParameter("type");
        String idParam = request.getParameter("id");
        String quantityParam = request.getParameter("quantity");
        
        if (type == null || idParam == null) {
            response.sendRedirect(request.getContextPath() + "/cart/view");
            return;
        }
        
        int id, quantity = 1;
        try {
            id = Integer.parseInt(idParam);
            if (quantityParam != null && !quantityParam.trim().isEmpty()) {
                quantity = Integer.parseInt(quantityParam);
                if (quantity < 1) {
                    quantity = 1;
                }
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/cart/view");
            return;
        }
        
        HttpSession session = request.getSession();
        
        if ("product".equals(type)) {
            Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
            if (productCart == null) {
                productCart = new HashMap<>();
            }
            
            Integer currentQuantity = productCart.getOrDefault(id, 0);
            productCart.put(id, currentQuantity + quantity);
            
            session.setAttribute("productCart", productCart);
        } else if ("config".equals(type)) {
            Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
            if (configCart == null) {
                configCart = new HashMap<>();
            }
            
            Integer currentQuantity = configCart.getOrDefault(id, 0);
            configCart.put(id, currentQuantity + quantity);
            
            session.setAttribute("configCart", configCart);
        }
        
        response.sendRedirect(request.getContextPath() + "/cart/view");
    }
    
    private void updateCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String type = request.getParameter("type");
        String idParam = request.getParameter("id");
        String quantityParam = request.getParameter("quantity");
        
        if (type == null || idParam == null || quantityParam == null) {
            response.sendRedirect(request.getContextPath() + "/cart/view");
            return;
        }
        
        int id, quantity;
        try {
            id = Integer.parseInt(idParam);
            quantity = Integer.parseInt(quantityParam);
            if (quantity < 1) {
                quantity = 1;
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/cart/view");
            return;
        }
        
        HttpSession session = request.getSession();
        
        if ("product".equals(type)) {
            Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
            if (productCart != null && productCart.containsKey(id)) {
                productCart.put(id, quantity);
            }
        } else if ("config".equals(type)) {
            Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
            if (configCart != null && configCart.containsKey(id)) {
                configCart.put(id, quantity);
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/cart/view");
    }
    
    private void removeFromCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String type = request.getParameter("type");
        String idParam = request.getParameter("id");
        
        if (type == null || idParam == null) {
            response.sendRedirect(request.getContextPath() + "/cart/view");
            return;
        }
        
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/cart/view");
            return;
        }
        
        HttpSession session = request.getSession();
        
        if ("product".equals(type)) {
            Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
            if (productCart != null) {
                productCart.remove(id);
            }
        } else if ("config".equals(type)) {
            Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
            if (configCart != null) {
                configCart.remove(id);
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/cart/view");
    }
    
    private void checkout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }
        
        // Check if cart is empty
        Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
        Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
        
        if ((productCart == null || productCart.isEmpty()) && (configCart == null || configCart.isEmpty())) {
            request.setAttribute("errorMessage", "Your cart is empty");
            viewCart(request, response);
            return;
        }
        
        // Calculate total price
        double totalPrice = calculateTotalCartPrice(session);
        request.setAttribute("totalPrice", totalPrice);
        
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }
    
    private double calculateTotalCartPrice(HttpSession session) {
        double totalPrice = 0.0;
        
        // Add product prices
        Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
        if (productCart != null) {
            for (Map.Entry<Integer, Integer> entry : productCart.entrySet()) {
                int productId = entry.getKey();
                int quantity = entry.getValue();
                
                Product product = productDAO.getProductById(productId);
                if (product != null) {
                    totalPrice += product.getPrice() * quantity;
                }
            }
        }
        
        // Add configuration prices
        Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
        if (configCart != null) {
            for (Map.Entry<Integer, Integer> entry : configCart.entrySet()) {
                int configId = entry.getKey();
                int quantity = entry.getValue();
                
                Configuration config = configurationDAO.getConfigurationById(configId);
                if (config != null) {
                    totalPrice += config.getTotalPrice() * quantity;
                }
            }
        }
        
        return totalPrice;
    }
    
    private void processPayment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }
        
        String paymentMethod = request.getParameter("paymentMethod");
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Please select a payment method");
            checkout(request, response);
            return;
        }
        
        // Process different payment methods
        switch (paymentMethod) {
            case "creditCard":
                processCreditCardPayment(request, response);
                break;
            case "cashOnDelivery":
                processCashOnDeliveryPayment(request, response);
                break;
            case "installment":
                processInstallmentPayment(request, response);
                break;
            default:
                request.setAttribute("errorMessage", "Invalid payment method");
                checkout(request, response);
        }
    }
    
    private void processCreditCardPayment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Validate card information
        String cardNumber = request.getParameter("cardNumber");
        String cardHolder = request.getParameter("cardHolder");
        String expiryDate = request.getParameter("expiryDate");
        String cvv = request.getParameter("cvv");
        
        if (cardNumber == null || cardHolder == null || expiryDate == null || cvv == null ||
            cardNumber.trim().isEmpty() || cardHolder.trim().isEmpty() || expiryDate.trim().isEmpty() || cvv.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All card details are required");
            checkout(request, response);
            return;
        }
        
        // Process payment (in a real app, this would integrate with a payment gateway)
        // For now, just create the order
        createOrder(request, response);
    }
    
    private void processCashOnDeliveryPayment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        double totalPrice = calculateTotalCartPrice(session);
        
        // Check if order exceeds COD limit
        if (totalPrice > 300.0) {
            request.setAttribute("errorMessage", "Cash on delivery is only available for orders under €300");
            checkout(request, response);
            return;
        }
        
        // Create order
        createOrder(request, response);
    }
    
    private void processInstallmentPayment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String installmentPlan = request.getParameter("installmentPlan");
        if (installmentPlan == null || !(installmentPlan.equals("3") || installmentPlan.equals("6"))) {
            request.setAttribute("errorMessage", "Please select a valid installment plan");
            checkout(request, response);
            return;
        }
        
        // Validate card information
        String cardNumber = request.getParameter("cardNumber");
        String cardHolder = request.getParameter("cardHolder");
        String expiryDate = request.getParameter("expiryDate");
        String cvv = request.getParameter("cvv");
        
        if (cardNumber == null || cardHolder == null || expiryDate == null || cvv == null ||
            cardNumber.trim().isEmpty() || cardHolder.trim().isEmpty() || expiryDate.trim().isEmpty() || cvv.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All card details are required");
            checkout(request, response);
            return;
        }
        
        // Create order with installment plan
        createOrder(request, response);
    }
    
    private void createOrder(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        // In a real app, this would create the order in the database
        // and connect to the OrderController to handle order creation
        
        // Clear cart after successful order
        session.removeAttribute("productCart");
        session.removeAttribute("configCart");
        
        // Redirect to order confirmation
        session.setAttribute("orderSuccess", true);
        response.sendRedirect(request.getContextPath() + "/order/confirmation");
    }
}
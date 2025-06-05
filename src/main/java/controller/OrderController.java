package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/order/*")
public class OrderController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO;

    public OrderController() {
        super();
        orderDAO = new OrderDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();

        if (path == null) {
            path = "/";
        }

        switch (path) {
            case "/confirmation":
                showOrderConfirmation(request, response);
                break;
            case "/history":
                showOrderHistory(request, response);
                break;
            case "/details":
                showOrderDetails(request, response);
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
            case "/create":
                createOrder(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/controller/home");
                break;
        }
    }

    private void showOrderConfirmation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !Boolean.TRUE.equals(session.getAttribute("orderSuccess"))) {
            response.sendRedirect(request.getContextPath() + "/controller/home");
            return;
        }

        // Clear the orderSuccess flag
        session.removeAttribute("orderSuccess");

        request.getRequestDispatcher("/WEB-INF/views/order-confirmation.jsp").forward(request, response);
    }

    private void showOrderHistory(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        List<Order> orders = orderDAO.getOrdersByUserId(user.getId());

        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/WEB-INF/views/order-history.jsp").forward(request, response);
    }

    private void showOrderDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        String orderIdParam = request.getParameter("id");
        if (orderIdParam == null || orderIdParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/order/history");
            return;
        }

        try {
            int orderId = Integer.parseInt(orderIdParam);
            Order order = orderDAO.getOrderById(orderId);

            if (order == null) {
                response.sendRedirect(request.getContextPath() + "/order/history");
                return;
            }

            // Verify the order belongs to the current user
            User user = (User) session.getAttribute("user");
            if (order.getUserId() != user.getId()) {
                response.sendRedirect(request.getContextPath() + "/order/history");
                return;
            }

            request.setAttribute("order", order);
            request.getRequestDispatcher("/WEB-INF/views/order-details.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/order/history");
        }
    }

    private void createOrder(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        String paymentMethod = request.getParameter("paymentMethod");
        String shippingAddress = request.getParameter("shippingAddress");

        if (paymentMethod == null || shippingAddress == null ||
                paymentMethod.trim().isEmpty() || shippingAddress.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Payment method and shipping address are required");
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
            return;
        }

        // Create order
        Order order = new Order();
        order.setUserId(user.getId());
        order.setOrderDate(new Date());
        order.setPaymentMethod(paymentMethod);
        order.setShippingAddress(shippingAddress);
        order.setStatus("Processing");

        // Add items from cart
        List<OrderItem> orderItems = new ArrayList<>();

        // Add products
        Map<Integer, Integer> productCart = (Map<Integer, Integer>) session.getAttribute("productCart");
        if (productCart != null) {
            for (Map.Entry<Integer, Integer> entry : productCart.entrySet()) {
                OrderItem item = new OrderItem();
                item.setProductId(entry.getKey());
                item.setQuantity(entry.getValue());
                item.setType("product");
                orderItems.add(item);
            }
        }

        // Add configurations
        Map<Integer, Integer> configCart = (Map<Integer, Integer>) session.getAttribute("configCart");
        if (configCart != null) {
            for (Map.Entry<Integer, Integer> entry : configCart.entrySet()) {
                OrderItem item = new OrderItem();
                item.setProductId(entry.getKey());
                item.setQuantity(entry.getValue());
                item.setType("config");
                orderItems.add(item);
            }
        }

        order.setItems(orderItems);

        // Calculate total
        Double totalPrice = (Double) request.getAttribute("totalPrice");
        if (totalPrice == null) {
            // Recalculate if not available
            CartController cartController = new CartController();
            totalPrice = cartController.calculateTotalCartPrice(session);
        }
        order.setTotalAmount(totalPrice);

        // Process installment if selected
        if ("installment".equals(paymentMethod)) {
            String installmentPlan = request.getParameter("installmentPlan");
            int numberOfInstallments = Integer.parseInt(installmentPlan);
            order.setInstallmentPlan(numberOfInstallments);
        }

        // Save order
        int orderId = orderDAO.saveOrder(order);

        // Clear cart
        session.removeAttribute("productCart");
        session.removeAttribute("configCart");

        // Set success flag
        session.setAttribute("orderSuccess", true);
        response.sendRedirect(request.getContextPath() + "/order/confirmation");
    }
}

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/configurator/*")
public class ConfiguratorController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ComponentDAO componentDAO;
    private ConfigurationDAO configurationDAO;

    public ConfiguratorController() {
        super();
        componentDAO = new ComponentDAO();
        configurationDAO = new ConfigurationDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();

        if (path == null) {
            path = "/";
        }

        switch (path) {
            case "/builder":
                showPCBuilder(request, response);
                break;
            case "/presets":
                showPresets(request, response);
                break;
            case "/preset-details":
                showPresetDetails(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/controller/configurator");
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();

        if (path == null) {
            path = "/";
        }

        switch (path) {
            case "/update-component":
                updateComponent(request, response);
                break;
            case "/save-configuration":
                saveConfiguration(request, response);
                break;
            case "/add-preset-to-cart":
                addPresetToCart(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/configurator/builder");
                break;
        }
    }

    private void showPCBuilder(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get components by type
        Map<String, List<Component>> componentsByType = new HashMap<>();
        componentsByType.put("CPU", componentDAO.getComponentsByType("CPU"));
        componentsByType.put("Motherboard", componentDAO.getComponentsByType("Motherboard"));
        componentsByType.put("RAM", componentDAO.getComponentsByType("RAM"));
        componentsByType.put("GPU", componentDAO.getComponentsByType("GPU"));
        componentsByType.put("Storage", componentDAO.getComponentsByType("Storage"));
        componentsByType.put("PSU", componentDAO.getComponentsByType("PSU"));
        componentsByType.put("Case", componentDAO.getComponentsByType("Case"));
        componentsByType.put("Cooling", componentDAO.getComponentsByType("Cooling"));

        request.setAttribute("componentsByType", componentsByType);

        // Get current configuration from session
        HttpSession session = request.getSession();
        Map<String, Component> currentConfig = (Map<String, Component>) session.getAttribute("currentConfig");

        if (currentConfig == null) {
            currentConfig = new HashMap<>();
            session.setAttribute("currentConfig", currentConfig);
        }

        request.getRequestDispatcher("/WEB-INF/views/configurator.jsp").forward(request, response);
    }

    private void updateComponent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String componentType = request.getParameter("type");
        String componentIdParam = request.getParameter("componentId");

        if (componentType == null || componentIdParam == null) {
            response.setContentType("application/json");
            response.getWriter().write("{\"success\": false, \"message\": \"Missing parameters\"}");
            return;
        }

        try {
            int componentId = Integer.parseInt(componentIdParam);
            Component component = componentDAO.getComponentById(componentId);

            if (component == null) {
                response.setContentType("application/json");
                response.getWriter().write("{\"success\": false, \"message\": \"Component not found\"}");
                return;
            }

            // Update session
            HttpSession session = request.getSession();
            Map<String, Component> currentConfig = (Map<String, Component>) session.getAttribute("currentConfig");

            if (currentConfig == null) {
                currentConfig = new HashMap<>();
            }

            currentConfig.put(componentType, component);
            session.setAttribute("currentConfig", currentConfig);

            // Check compatibility
            boolean isCompatible = checkCompatibility(currentConfig);

            // Calculate total price
            double totalPrice = calculateTotalPrice(currentConfig);

            response.setContentType("application/json");
            response.getWriter().write("{\"success\": true, \"isCompatible\": " + isCompatible + ", \"totalPrice\": " + totalPrice + "}");

        } catch (NumberFormatException e) {
            response.setContentType("application/json");
            response.getWriter().write("{\"success\": false, \"message\": \"Invalid component ID\"}");
        }
    }

    private boolean checkCompatibility(Map<String, Component> config) {
        // In a real app, implement compatibility logic here
        // For now, return true as a placeholder
        return true;
    }

    private double calculateTotalPrice(Map<String, Component> config) {
        double total = 0.0;
        for (Component component : config.values()) {
            total += component.getPrice();
        }
        return total;
    }

    private void saveConfiguration(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        Map<String, Component> currentConfig = (Map<String, Component>) session.getAttribute("currentConfig");
        if (currentConfig == null || currentConfig.isEmpty()) {
            request.setAttribute("errorMessage", "No configuration to save");
            showPCBuilder(request, response);
            return;
        }

        String configName = request.getParameter("configName");
        if (configName == null || configName.trim().isEmpty()) {
            configName = "My Configuration";
        }

        // Create configuration
        Configuration config = new Configuration();
        config.setName(configName);
        config.setComponents(currentConfig);
        config.setTotalPrice(calculateTotalPrice(currentConfig));

        configurationDAO.saveConfiguration(config);

        // Clear current configuration
        session.removeAttribute("currentConfig");

        request.setAttribute("successMessage", "Configuration saved successfully");
        response.sendRedirect(request.getContextPath() + "/configurator/presets");
    }

    private void showPresets(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Configuration> presets = configurationDAO.getAllConfigurations();
        request.setAttribute("presets", presets);
        request.getRequestDispatcher("/WEB-INF/views/configurations.jsp").forward(request, response);
    }

    private void showPresetDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String presetIdParam = request.getParameter("id");

        if (presetIdParam == null || presetIdParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/configurator/presets");
            return;
        }

        try {
            int presetId = Integer.parseInt(presetIdParam);
            Configuration preset = configurationDAO.getConfigurationById(presetId);

            if (preset == null) {
                response.sendRedirect(request.getContextPath() + "/configurator/presets");
                return;
            }

            request.setAttribute("preset", preset);
            request.getRequestDispatcher("/WEB-INF/views/preset-details.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/configurator/presets");
        }
    }

    private void addPresetToCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String presetIdParam = request.getParameter("id");

        if (presetIdParam == null || presetIdParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/configurator/presets");
            return;
        }

        try {
            int presetId = Integer.parseInt(presetIdParam);
            Configuration preset = configurationDAO.getConfigurationById(presetId);

            if (preset == null) {
                response.sendRedirect(request.getContextPath() + "/configurator/presets");
                return;
            }

            // Add to cart
            HttpSession session = request.getSession();
            Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

            if (cart == null) {
                cart = new HashMap<>();
            }

            // Add configuration ID with quantity 1
            Integer quantity = cart.getOrDefault(presetId, 0);
            cart.put(presetId, quantity + 1);

            session.setAttribute("cart", cart);

            response.sendRedirect(request.getContextPath() + "/cart/view");
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/configurator/presets");
        }
    }
}

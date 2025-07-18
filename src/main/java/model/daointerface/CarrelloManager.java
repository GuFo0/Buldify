package model.daointerface;

import model.bean.Carrello;
import model.bean.Cliente;
import model.bean.Prodotto;
import model.dao.CarrelloDAO;
import model.dao.ProdottoDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * A utility class to manage shopping cart logic for both guests and logged-in users.
 * Guest carts are stored in the HttpSession.
 * Logged-in user carts are stored in the database via the CarrelloDAO.
 */
public final class CarrelloManager {

    private static final String GUEST_CART_SESSION_KEY = "guestCart";

    // Private constructor to prevent instantiation
    private CarrelloManager() {}

    /**
     * Adds a specified quantity of a product to the cart.
     * Handles both guest (session) and logged-in (database) users.
     * If the item already exists, the quantity is increased.
     *
     * @param request The current HttpServletRequest.
     * @param productId The ID of the product to add.
     * @param quantity The quantity to add.
     */
    public static void addItem(HttpServletRequest request, int productId, int quantity) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            // --- LOGGED-IN USER ---
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            // Check if the item already exists in the user's DB cart
            Carrello existingItem = carrelloDAO.doRetrieveByIds(user.getClienteID(), productId);

            if (existingItem != null) {
                // Item exists, so update the quantity
                existingItem.setQuantita(existingItem.getQuantita() + quantity);
                carrelloDAO.doUpdate(existingItem);
            } else {
                // Item does not exist, create a new one
                Carrello newItem = new Carrello();
                newItem.setClienteID(user.getClienteID());
                newItem.setProdottoID(productId);
                newItem.setQuantita(quantity);
                carrelloDAO.doSave(newItem);
            }
        } else {
            // --- GUEST USER ---
            Map<Integer, Integer> guestCart = getGuestCart(session);
            // Add quantity to existing, or set new quantity
            guestCart.put(productId, guestCart.getOrDefault(productId, 0) + quantity);
        }
    }

    /**
     * Updates the quantity of a specific product in the cart.
     * If quantity is less than 1, the item is removed.
     *
     * @param request The current HttpServletRequest.
     * @param productId The ID of the product to update.
     * @param quantity The new quantity.
     */
    public static void updateItemQuantity(HttpServletRequest request, int productId, int quantity) {
        if (quantity < 1) {
            deleteItem(request, productId);
            return;
        }

        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            // --- LOGGED-IN USER ---
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            Carrello item = carrelloDAO.doRetrieveByIds(user.getClienteID(), productId);
            if (item != null) {
                item.setQuantita(quantity);
                carrelloDAO.doUpdate(item);
            }
        } else {
            // --- GUEST USER ---
            Map<Integer, Integer> guestCart = getGuestCart(session);
            if (guestCart.containsKey(productId)) {
                guestCart.put(productId, quantity);
            }
        }
    }

    /**
     * Deletes a product from the cart.
     *
     * @param request The current HttpServletRequest.
     * @param productId The ID of the product to delete.
     */
    public static void deleteItem(HttpServletRequest request, int productId) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            // --- LOGGED-IN USER ---
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            carrelloDAO.doDelete(user.getClienteID(), productId);
        } else {
            // --- GUEST USER ---
            Map<Integer, Integer> guestCart = getGuestCart(session);
            guestCart.remove(productId);
        }
    }

    /**
     * Retrieves the full cart details, linking cart items with their product information.
     * This is the primary method for displaying the cart page.
     *
     * @param request The current HttpServletRequest.
     * @return A Map where each key is a Carrello bean (containing quantity) and the value is the corresponding Prodotto bean.
     */
    public static Map<Carrello, Prodotto> getCartWithDetails(HttpServletRequest request) {
        ProdottoDAO prodottoDAO = new ProdottoDAO();
        List<Carrello> cartItems = getCartItems(request);
        Map<Carrello, Prodotto> detailedCart = new LinkedHashMap<>(); // Use LinkedHashMap to preserve order

        for (Carrello item : cartItems) {
            Prodotto prodotto = prodottoDAO.doRetrieveById(item.getProdottoID());
            if (prodotto != null) {
                detailedCart.put(item, prodotto);
            }
        }
        return detailedCart;
    }

    /**
     * Merges the guest's session cart with the user's database cart upon login.
     * This should be called from the AuthServlet immediately after a successful login.
     *
     * @param session The current HttpSession.
     * @param user The newly logged-in Cliente object.
     */
    public static void mergeGuestCartWithUserCart(HttpSession session, Cliente user) {
        Map<Integer, Integer> guestCart = getGuestCart(session);
        if (guestCart.isEmpty()) {
            return; // Nothing to merge
        }

        CarrelloDAO carrelloDAO = new CarrelloDAO();
        // Get the user's current DB cart items and put them in a map for easy lookup
        List<Carrello> dbItems = carrelloDAO.doRetrieveByClienteId(user.getClienteID());
        Map<Integer, Carrello> dbItemsMap = dbItems.stream()
                .collect(Collectors.toMap(Carrello::getProdottoID, Function.identity()));

        for (Map.Entry<Integer, Integer> guestEntry : guestCart.entrySet()) {
            int productId = guestEntry.getKey();
            int guestQuantity = guestEntry.getValue();
            Carrello existingDbItem = dbItemsMap.get(productId);

            if (existingDbItem != null) {
                // Item already exists in DB cart, add quantities
                existingDbItem.setQuantita(existingDbItem.getQuantita() + guestQuantity);
                carrelloDAO.doUpdate(existingDbItem);
            } else {
                // Item is new for this user, save it to DB
                Carrello newItem = new Carrello();
                newItem.setClienteID(user.getClienteID());
                newItem.setProdottoID(productId);
                newItem.setQuantita(guestQuantity);
                carrelloDAO.doSave(newItem);
            }
        }
        // Clear the guest cart from the session after merging
        session.removeAttribute(GUEST_CART_SESSION_KEY);
    }

    /**
     * Retrieves the raw list of Carrello items, abstracting away the source (session or DB).
     *
     * @param request The current HttpServletRequest.
     * @return A List of Carrello beans.
     */
    private static List<Carrello> getCartItems(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            // --- LOGGED-IN USER ---
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            return carrelloDAO.doRetrieveByClienteId(user.getClienteID());
        } else {
            // --- GUEST USER ---
            Map<Integer, Integer> guestCartMap = getGuestCart(session);
            List<Carrello> guestCartItems = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : guestCartMap.entrySet()) {
                Carrello item = new Carrello();
                item.setProdottoID(entry.getKey());
                item.setQuantita(entry.getValue());
                // Note: ClienteID is not set for guests
                guestCartItems.add(item);
            }
            return guestCartItems;
        }
    }

    /**
     * A private helper to safely get the guest cart map from the session, creating it if it doesn't exist.
     *
     * @param session The current HttpSession.
     * @return A Map of [ProductId, Quantity]. Never null.
     */
    private static Map<Integer, Integer> getGuestCart(HttpSession session) {
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> guestCart = (Map<Integer, Integer>) session.getAttribute(GUEST_CART_SESSION_KEY);
        if (guestCart == null) {
            guestCart = new HashMap<>();
            session.setAttribute(GUEST_CART_SESSION_KEY, guestCart);
        }
        return guestCart;
    }
}
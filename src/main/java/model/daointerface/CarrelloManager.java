package  model.daointerface;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.dao.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class CarrelloManager {

    private static final String GUEST_CART_SESSION_KEY = "guestCart";

    private CarrelloManager() {}

    // --- METODI DI MODIFICA DEL CARRELLO ---

    public static void addItem(HttpServletRequest request, Carrello itemToAdd) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            itemToAdd.setClienteID(user.getClienteID());
            Carrello existingItem = carrelloDAO.doRetrieveByContext(user.getClienteID(), itemToAdd.getProdottoID(), itemToAdd.getBuildID());

            if (existingItem != null) {
                existingItem.setQuantita(existingItem.getQuantita() + itemToAdd.getQuantita());
                carrelloDAO.doUpdate(existingItem);
            } else {
                carrelloDAO.doSave(itemToAdd);
            }
        } else {
            Map<Integer, Integer> guestCart = getGuestCart(session);
            guestCart.put(itemToAdd.getProdottoID(), guestCart.getOrDefault(itemToAdd.getProdottoID(), 0) + itemToAdd.getQuantita());
        }
    }

    public static void addBuildToCart(HttpServletRequest request, Build build) {
        for (Integer productId : build.getComponentIds()) {
            Carrello item = new Carrello();
            item.setProdottoID(productId);
            item.setQuantita(1);
            item.setBuildID(build.getBuildID());
            addItem(request, item);
        }
    }

    public static void updateItemQuantity(HttpServletRequest request, int id, int quantity) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");
        if (user != null) {
            if (quantity < 1) {
                deleteItem(request, id);
                return;
            }
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            Carrello item = new Carrello();
            item.setCarrelloItemID(id);
            item.setQuantita(quantity);
            carrelloDAO.doUpdate(item);
        } else {
            if (quantity < 1) {
                deleteItem(request, id);
                return;
            }
            Map<Integer, Integer> guestCart = getGuestCart(session);
            if (guestCart.containsKey(id)) {
                guestCart.put(id, quantity);
            }
        }
    }

    public static void deleteItem(HttpServletRequest request, int id) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");
        if (user != null) {
            // L'utente è loggato, 'id' è il carrelloItemID
            new CarrelloDAO().doDelete(id);
        } else {
            // L'utente è un guest, 'id' è il prodottoID
            getGuestCart(session).remove(id);
        }
    }

    public static void deleteBuild(HttpServletRequest request, int buildId) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");
        if (user != null) {
            new CarrelloDAO().doDeleteByBuildId(user.getClienteID(), buildId);
        }
    }

    public static void clearCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");
        if (user != null) {
            new CarrelloDAO().doDeleteByClienteId(user.getClienteID());
        } else {
            session.removeAttribute(GUEST_CART_SESSION_KEY);
        }
    }

    public static void mergeGuestCartWithUserCart(HttpSession session, Cliente user) {
        Map<Integer, Integer> guestCart = getGuestCart(session);
        if (guestCart.isEmpty()) return;

        CarrelloDAO carrelloDAO = new CarrelloDAO();
        for (Map.Entry<Integer, Integer> guestEntry : guestCart.entrySet()) {
            int productId = guestEntry.getKey();
            int guestQuantity = guestEntry.getValue();

            Carrello item = new Carrello();
            item.setClienteID(user.getClienteID());
            item.setProdottoID(productId);
            item.setQuantita(guestQuantity);
            item.setBuildID(null); // I guest item sono sempre singoli

            Carrello existingItem = carrelloDAO.doRetrieveByContext(user.getClienteID(), productId, null);
            if (existingItem != null) {
                existingItem.setQuantita(existingItem.getQuantita() + guestQuantity);
                carrelloDAO.doUpdate(existingItem);
            } else {
                carrelloDAO.doSave(item);
            }
        }
        session.removeAttribute(GUEST_CART_SESSION_KEY);
    }

    // --- METODI DI RECUPERO E PREPARAZIONE DATI ---

    // In CarrelloManager.java
    public static List<Carrello> getCartItems(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");
        if (user != null) {
            return new CarrelloDAO().doRetrieveByClienteId(user.getClienteID());
        } else {
            // --- LOGICA SEMPLIFICATA PER I GUEST ---
            Map<Integer, Integer> guestCartMap = getGuestCart(session);
            List<Carrello> guestCartItems = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : guestCartMap.entrySet()) {
                Carrello item = new Carrello();
                // NON impostiamo più un carrelloItemID fittizio
                item.setProdottoID(entry.getKey());
                item.setQuantita(entry.getValue());
                item.setBuildID(null);
                guestCartItems.add(item);
            }
            return guestCartItems;
        }
}

   /**
     * Metodo centrale per preparare i dati del carrello per la visualizzazione (sia per JSP che per JSON).
     * Calcola totali, sconti e raggruppa le build.
     *
     * @param req L'HttpServletRequest corrente.
     * @return Una mappa contenente i dati del carrello pronti per essere visualizzati o serializzati.
     */

public static Map<String, Object> getCartDataForView(HttpServletRequest req) {
    ProdottoDAO prodottoDAO = new ProdottoDAO();
    BuildDAO buildDAO = new BuildDAO();
    BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();

    List<Carrello> cartItems = getCartItems(req);

    List<Map<String, Object>> buildGroups = new ArrayList<>();
    List<Map<String, Object>> singleItemsList = new ArrayList<>();
    double subtotal = 0;
    double totalDiscount = 0;

    Map<Integer, List<Carrello>> itemsByBuildId = cartItems.stream()
            .filter(item -> item.getBuildID() != null && item.getBuildID() > 0)
            .collect(Collectors.groupingBy(Carrello::getBuildID));

    // 3. Elabora ogni gruppo di build
    for (Map.Entry<Integer, List<Carrello>> buildEntry : itemsByBuildId.entrySet()) {
        Integer buildId = buildEntry.getKey();
        List<Carrello> itemsInBuild = buildEntry.getValue();
        Build build = buildDAO.doRetrieveById(buildId);
        if (build == null) continue;

        Map<String, Object> buildGroup = new HashMap<>();
        List<Map<String, Object>> componentList = new ArrayList<>();
        double buildSubtotal = 0;

        for (Carrello item : itemsInBuild) { // 'item' qui è l'oggetto Carrello
            Prodotto p = prodottoDAO.doRetrieveById(item.getProdottoID());
            if (p == null) continue;
            buildSubtotal += p.getPrezzo() * item.getQuantita();

            Map<String, Object> component = new HashMap<>();
            // --- MODIFICA CHIAVE: Includiamo sia il prodotto che l'item del carrello ---
            component.put("prodotto", p);
            component.put("carrelloItem", item); // <-- Passa l'oggetto Carrello intero!

            componentList.add(component);
        }

        BuildPubblica buildPubblica = buildPubblicaDAO.doRetrieveById(buildId);
        double buildDiscountAmount = 0;
        double buildDiscountPercentage = 0;
        if (buildPubblica != null && buildPubblica.getSconto() > 0) {
            buildDiscountPercentage = buildPubblica.getSconto();
            buildDiscountAmount = buildSubtotal * (buildDiscountPercentage / 100.0);
        }

        buildGroup.put("buildInfo", build);
        buildGroup.put("components", componentList);
        buildGroup.put("buildSubtotal", buildSubtotal);
        buildGroup.put("buildDiscount", buildDiscountAmount);
        buildGroup.put("buildDiscountPercentage", buildDiscountPercentage);
        buildGroups.add(buildGroup);

        subtotal += buildSubtotal;
        totalDiscount += buildDiscountAmount;
    }

    // 4. Elabora i prodotti singoli (questa parte è già corretta)
    List<Carrello> singleItems = cartItems.stream()
            .filter(item -> item.getBuildID() == null)
            .collect(Collectors.toList());

    for (Carrello item : singleItems) {
        Prodotto p = prodottoDAO.doRetrieveById(item.getProdottoID());
        if (p == null) continue;

        double itemSubtotal = p.getPrezzo() * item.getQuantita();
        double itemDiscount = (p.getPrezzo() * (p.getSconto() / 100.0)) * item.getQuantita();
        subtotal += itemSubtotal;
        totalDiscount += itemDiscount;

        Map<String, Object> singleItemMap = new HashMap<>();
        singleItemMap.put("prodotto", p);
        singleItemMap.put("carrelloItem", item);
        singleItemMap.put("itemSubtotal", itemSubtotal);
        singleItemMap.put("itemDiscount", itemDiscount);
        singleItemsList.add(singleItemMap);
    }

    // 5. Costruisce la mappa di risposta finale
    Map<String, Object> responseData = new HashMap<>();
    responseData.put("buildGroups", buildGroups);
    responseData.put("singleItems", singleItemsList);
    responseData.put("subtotal", subtotal);
    responseData.put("totalDiscount", totalDiscount);
    responseData.put("total", subtotal - totalDiscount);

    return responseData;
}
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
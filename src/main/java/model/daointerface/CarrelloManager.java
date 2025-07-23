package model.daointerface;

import model.bean.*;
import model.dao.BuildDAO;
import model.dao.BuildPubblicaDAO;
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
     * Aggiunge un singolo prodotto al carrello.
     * Se il prodotto è già presente, ne aumenta la quantità.
     *
     * @param request Il request corrente.
     * @param productId L'ID del prodotto da aggiungere.
     * @param quantity La quantità da aggiungere.
     */
    public static void addItem(HttpServletRequest request, int productId, int quantity) {
        Carrello item = new Carrello();
        item.setProdottoID(productId);
        item.setQuantita(quantity);
        // Il BuildID è null perché è un prodotto singolo
        item.setBuildID(null);

        addItem(request, item);
    }

    /**
     * Metodo principale per aggiungere un item (prodotto singolo o parte di una build) al carrello.
     *
     * @param request Il request corrente.
     * @param itemToAdd L'oggetto Carrello da aggiungere. Deve avere ProdottoID e Quantita.
     *                  Può avere BuildID se fa parte di una build.
     */
    public static void addItem(HttpServletRequest request, Carrello itemToAdd) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            // --- UTENTE LOGGATO (DATABASE) ---
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            itemToAdd.setClienteID(user.getClienteID());

            Carrello existingItem = carrelloDAO.doRetrieveByIds(user.getClienteID(), itemToAdd.getProdottoID());

            if (existingItem != null) {
                // Se l'item esiste, aumenta la quantità.
                // Nota: non sovrascriviamo il BuildID, un prodotto aggiunto singolarmente rimane tale.
                existingItem.setQuantita(existingItem.getQuantita() + itemToAdd.getQuantita());
                carrelloDAO.doUpdate(existingItem);
            } else {
                // Altrimenti, salva il nuovo item.
                carrelloDAO.doSave(itemToAdd);
            }
        } else {
            // --- UTENTE GUEST (SESSIONE) ---
            // La sessione per i guest non supporta il raggruppamento per build, solo prodotti singoli.
            Map<Integer, Integer> guestCart = getGuestCart(session);
            guestCart.put(itemToAdd.getProdottoID(), guestCart.getOrDefault(itemToAdd.getProdottoID(), 0) + itemToAdd.getQuantita());
        }
    }

    /**
     * Recupera il carrello con tutti i dettagli dei prodotti.
     *
     * @param request Il request corrente.
     * @return Una mappa che collega ogni item del carrello al suo prodotto.
     */
    public static Map<Carrello, Prodotto> getCartWithDetails(HttpServletRequest request) {
        ProdottoDAO prodottoDAO = new ProdottoDAO();
        List<Carrello> cartItems = getCartItems(request);
        Map<Carrello, Prodotto> detailedCart = new HashMap<>();

        for (Carrello item : cartItems) {
            Prodotto prodotto = prodottoDAO.doRetrieveById(item.getProdottoID());
            if (prodotto != null) {
                detailedCart.put(item, prodotto);
            }
        }
        return detailedCart;
    }

    /**
     * Svuota il carrello di un utente.
     *
     * @param request Il request corrente.
     */
    public static void clearCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            carrelloDAO.doDeleteByClienteId(user.getClienteID());
        } else {
            session.removeAttribute(GUEST_CART_SESSION_KEY);
        }
    }



    /**
     * Adds a specified quantity of a product to the cart.
     * Handles both guest (session) and logged-in (database) users.
     * If the item already exists, the quantity is increased.
     *
     * @param request The current HttpServletRequest.
     * @param productId The ID of the product to add.
     * @param quantity The quantity to add.
     */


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


    public static List<Carrello> getCartItems(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user != null) {
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            return carrelloDAO.doRetrieveByClienteId(user.getClienteID());
        } else {
            Map<Integer, Integer> guestCartMap = getGuestCart(session);
            List<Carrello> guestCartItems = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : guestCartMap.entrySet()) {
                Carrello item = new Carrello();
                item.setProdottoID(entry.getKey());
                item.setQuantita(entry.getValue());
                guestCartItems.add(item);
            }
            return guestCartItems;
        }
    }

    /**
     * Helper per ottenere il carrello guest dalla sessione.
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

    public static Map<String, Object> getCartDataForJson(HttpServletRequest req) {
    // DAOs necessari per questo metodo
    BuildDAO buildDAO = new BuildDAO();
    BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();
    ProdottoDAO prodottoDAO = new ProdottoDAO(); // Assumendo che sia già un'istanza di classe

    // 1. Recupera gli item del carrello dal manager
    List<Carrello> cartItems = CarrelloManager.getCartItems(req); // Usa il metodo che restituisce List<Carrello>

    // Strutture dati per la risposta JSON
    List<Map<String, Object>> buildGroups = new ArrayList<>();
    List<Map<String, Object>> singleItemsJson = new ArrayList<>();

    double subtotal = 0;
    double totalDiscount = 0;

    // 2. Raggruppa gli item per BuildID
    Map<Integer, List<Carrello>> itemsByBuildId = cartItems.stream()
            .filter(item -> item.getBuildID() != null)
            .collect(Collectors.groupingBy(Carrello::getBuildID));

    // 3. Elabora ogni gruppo di build
    for (Map.Entry<Integer, List<Carrello>> buildEntry : itemsByBuildId.entrySet()) {
        Integer buildId = buildEntry.getKey();
        List<Carrello> itemsInBuild = buildEntry.getValue();

        Build build = buildDAO.doRetrieveById(buildId);
        if (build == null) continue; // Salta se la build non esiste più

        Map<String, Object> buildGroup = new HashMap<>();
        List<Map<String, Object>> componentJsonList = new ArrayList<>();
        double buildSubtotal = 0;

        for (Carrello item : itemsInBuild) {
            Prodotto p = prodottoDAO.doRetrieveById(item.getProdottoID());
            if (p == null) continue;

            buildSubtotal += p.getPrezzo() * item.getQuantita();

            // Crea un oggetto JSON per il componente
            Map<String, Object> componentJson = new HashMap<>();
            componentJson.put("prodotto", p);
            componentJson.put("quantita", item.getQuantita());
            componentJsonList.add(componentJson);
        }

        BuildPubblica buildPubblica = buildPubblicaDAO.doRetrieveById(buildId);
        double buildDiscount = 0;
        if (buildPubblica != null && buildPubblica.getSconto() > 0) {
            buildDiscount = buildSubtotal * (buildPubblica.getSconto() / 100.0);
        }

        buildGroup.put("buildInfo", build);
        buildGroup.put("components", componentJsonList);
        buildGroup.put("buildSubtotal", buildSubtotal);
        buildGroup.put("buildDiscount", buildDiscount);
        buildGroups.add(buildGroup);

        subtotal += buildSubtotal;
        totalDiscount += buildDiscount;
    }

    // 4. Elabora i prodotti singoli (quelli con BuildID == null)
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

        Map<String, Object> singleItemJson = new HashMap<>();
        singleItemJson.put("prodotto", p);
        singleItemJson.put("quantita", item.getQuantita());
        singleItemJson.put("itemSubtotal", itemSubtotal);
        singleItemJson.put("itemDiscount", itemDiscount);
        singleItemsJson.add(singleItemJson);
    }

    // 5. Costruisce l'oggetto di risposta finale
    Map<String, Object> responseData = new HashMap<>();
    responseData.put("buildGroups", buildGroups);
    responseData.put("singleItems", singleItemsJson);
    responseData.put("subtotal", subtotal);
    responseData.put("totalDiscount", totalDiscount);
    responseData.put("total", subtotal - totalDiscount);

    return responseData;
}

public static void updateItemQuantity(HttpServletRequest request, int productId, int quantity) {
    if (quantity < 1) {
        deleteItem(request, productId);
        return;
    }
    HttpSession session = request.getSession();
    Cliente user = (Cliente) session.getAttribute("user");
    if (user != null) {
        CarrelloDAO carrelloDAO = new CarrelloDAO();
        Carrello item = carrelloDAO.doRetrieveByIds(user.getClienteID(), productId);
        if (item != null && item.getBuildID() == null) { // Modifica solo i prodotti singoli
            item.setQuantita(quantity);
            carrelloDAO.doUpdate(item);
        }
    } else {
        Map<Integer, Integer> guestCart = getGuestCart(session);
        if (guestCart.containsKey(productId)) {
            guestCart.put(productId, quantity);
        }
    }
}

public static void deleteItem(HttpServletRequest request, int productId) {
    HttpSession session = request.getSession();
    Cliente user = (Cliente) session.getAttribute("user");
    if (user != null) {
        CarrelloDAO carrelloDAO = new CarrelloDAO();
        carrelloDAO.doDelete(user.getClienteID(), productId);
    } else {
        Map<Integer, Integer> guestCart = getGuestCart(session);
        guestCart.remove(productId);
    }
}

// --- NUOVO METODO PER RIMUOVERE UNA BUILD INTERA ---
public static void deleteBuild(HttpServletRequest request, int buildId) {
    HttpSession session = request.getSession();
    Cliente user = (Cliente) session.getAttribute("user");
    if (user != null) {
        CarrelloDAO carrelloDAO = new CarrelloDAO();
        // Dovrai creare questo nuovo metodo nel DAO
        carrelloDAO.doDeleteByBuildId(user.getClienteID(), buildId);
    }
    // La rimozione di build per i guest non è supportata in questa logica
}

     public static Map<String, Object> getCartDataForView(HttpServletRequest req) {
        // Istanzia tutti i DAO necessari all'inizio
        ProdottoDAO prodottoDAO = new ProdottoDAO();
        BuildDAO buildDAO = new BuildDAO();
        BuildPubblicaDAO buildPubblicaDAO = new BuildPubblicaDAO();

        // 1. Recupera la lista base di item dal CarrelloManager
        List<Carrello> cartItems = CarrelloManager.getCartItems(req);

        // Strutture dati per costruire la risposta
        List<Map<String, Object>> buildGroups = new ArrayList<>();
        List<Map<String, Object>> singleItemsList = new ArrayList<>();
        double subtotal = 0;
        double totalDiscount = 0;

        // 2. Raggruppa gli item per BuildID
        Map<Integer, List<Carrello>> itemsByBuildId = cartItems.stream()
                .filter(item -> item.getBuildID() != null && item.getBuildID() > 0) // Assicurati che BuildID sia valido
                .collect(Collectors.groupingBy(Carrello::getBuildID));

        // 3. Elabora ogni gruppo di build
        for (Map.Entry<Integer, List<Carrello>> buildEntry : itemsByBuildId.entrySet()) {
            Integer buildId = buildEntry.getKey();
            List<Carrello> itemsInBuild = buildEntry.getValue();

            Build build = buildDAO.doRetrieveById(buildId);
            if (build == null) {
                System.err.println("Attenzione: Trovati item nel carrello per una BuildID inesistente: " + buildId);
                continue; // Salta questo gruppo se la build è stata eliminata
            }

            Map<String, Object> buildGroup = new HashMap<>();
            List<Map<String, Object>> componentList = new ArrayList<>();
            double buildSubtotal = 0;

            for (Carrello item : itemsInBuild) {
                Prodotto p = prodottoDAO.doRetrieveById(item.getProdottoID());
                if (p == null) continue;
                buildSubtotal += p.getPrezzo() * item.getQuantita();
                Map<String, Object> component = new HashMap<>();
                component.put("prodotto", p);
                component.put("quantita", item.getQuantita());
                componentList.add(component);
            }

            // --- LOGICA CHIAVE PER LO SCONTO ---
            // Controlla se questa build è una BuildPubblica per trovare lo sconto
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
            buildGroup.put("buildDiscount", buildDiscountAmount); // Passa l'importo dello sconto
            buildGroup.put("buildDiscountPercentage", buildDiscountPercentage); // Passa anche la percentuale

            buildGroups.add(buildGroup);

            subtotal += buildSubtotal;
            totalDiscount += buildDiscountAmount;
        }

        // 4. Elabora i prodotti singoli (quelli con BuildID == null)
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
            Map<String, Object> singleItem = new HashMap<>();
            singleItem.put("prodotto", p);
            singleItem.put("quantita", item.getQuantita());
            singleItem.put("itemSubtotal", itemSubtotal);
            singleItem.put("itemDiscount", itemDiscount);
            singleItemsList.add(singleItem);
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

    /**
     * Aggiunge un'intera build al carrello di un utente.
     * Per ogni componente, se è già presente come articolo singolo, lo "converte"
     * legandolo alla build. Se è già presente come parte di un'altra build, ne aumenta solo la quantità.
     *
     * @param request Il request corrente.
     * @param build La build da aggiungere.
     */
    public static void addBuildToCart(HttpServletRequest request, Build build) {
        HttpSession session = request.getSession();
        Cliente user = (Cliente) session.getAttribute("user");

        if (user == null) {
            // Per i guest, aggiungiamo semplicemente i componenti come prodotti singoli
            // (la logica di raggruppamento per build è solo per utenti loggati)
            build.getComponentIds().forEach(productId -> {
                Map<Integer, Integer> guestCart = getGuestCart(session);
                guestCart.put(productId, guestCart.getOrDefault(productId, 0) + 1);
            });
            return;
        }

        // --- Logica per Utenti Loggati ---
        CarrelloDAO carrelloDAO = new CarrelloDAO();
        List<Integer> componentIds = build.getComponentIds(); // Usa un metodo helper nel bean Build

        // Recupera in una sola volta tutti gli item già presenti nel carrello dell'utente
        List<Carrello> existingItems = carrelloDAO.doRetrieveByClienteId(user.getClienteID());
        Map<Integer, Carrello> existingItemsMap = existingItems.stream()
                .collect(Collectors.toMap(Carrello::getProdottoID, item -> item));

        for (Integer productId : componentIds) {
            Carrello existingItem = existingItemsMap.get(productId);

            if (existingItem != null) {
                // L'item esiste già
                existingItem.setQuantita(existingItem.getQuantita() + 1);
                // Se non era legato a una build, ora lo leghiamo a questa.
                if (existingItem.getBuildID() == null) {
                    existingItem.setBuildID(build.getBuildID());
                }
                carrelloDAO.doUpdate(existingItem);
            } else {
                // L'item è completamente nuovo
                Carrello newItem = new Carrello();
                newItem.setClienteID(user.getClienteID());
                newItem.setProdottoID(productId);
                newItem.setQuantita(1);
                newItem.setBuildID(build.getBuildID());
                carrelloDAO.doSave(newItem);
            }
        }
    }
}
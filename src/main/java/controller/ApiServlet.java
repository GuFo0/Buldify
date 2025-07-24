package controller;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.*;
import model.dao.BuildDAO;
import model.dao.BuildPubblicaDAO;
import model.dao.ProdottoDAO;
import model.dao.ProdottoDettagliatoDAO;
import model.daointerface.CarrelloManager;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;

@WebServlet("/api/*")
public class ApiServlet extends HttpServlet {
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final ProdottoDettagliatoDAO prodottoDettagliatoDAO = new ProdottoDettagliatoDAO();
    private final BuildDAO buildDAO = new BuildDAO();


    private final Gson gson = new Gson(); // Libreria per convertire oggetti Java in JSON

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        // Imposta la risposta per restituire JSON in UTF-8
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        switch (path) {
            case "/compatible-mobos":
                handleCompatibleMotherboards(req, out);
                break;
            case "/compatible-cases":
                handleCompatibleCases(req, out);
                break;
            case "/filter-builds": // <-- ENDPOINT PER LO SLIDER
                handleFilterBuilds(req, resp, out);
                break;
            case "/product-search": // <-- NUOVO ENDPOINT
                handleProductSearch(req, out);
            break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }

        out.flush();
    }

    // --- METODO doPost CORRETTO E IMPLEMENTATO ---
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        // Lo switch ora gestisce i diversi endpoint POST
        switch (path) {
            case "/update-cart":
                handleUpdateCart(req, resp, out);
                break;
            // Aggiungi qui altri endpoint POST futuri
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }

        out.flush();
    }

    private void handleCompatibleMotherboards(HttpServletRequest req, PrintWriter out) {
        String socket = req.getParameter("socket");
        if (socket == null || socket.trim().isEmpty()) {
            // Se non viene fornito un socket, restituisci una lista vuota
            out.print(gson.toJson(Collections.emptyList()));
            return;
        }
        // Recupera le schede madri compatibili dal DAO
        List<ProdottoDettagliato> motherboards = prodottoDettagliatoDAO.doRetrieveMotherboardsBySocket(socket.trim());
        // Converte la lista in JSON e la invia come risposta
        out.print(gson.toJson(motherboards));
    }

    private void handleCompatibleCases(HttpServletRequest req, PrintWriter out) {
        String formato = req.getParameter("formato");
        if (formato == null || formato.trim().isEmpty()) {
            out.print(gson.toJson(Collections.emptyList()));
            return;
        }
        // Recupera i case compatibili dal DAO
        List<ProdottoDettagliato> cases = prodottoDettagliatoDAO.doRetrieveCasesByFormato(formato);
        // Converte la lista in JSON e la invia come risposta
        out.print(gson.toJson(cases));
    }


    private void handleFilterBuilds(HttpServletRequest req, HttpServletResponse resp, PrintWriter out) {
        Double minPrice = null;
        Double maxPrice = null;
        try {
            if (req.getParameter("minPrice") != null) {
                minPrice = Double.parseDouble(req.getParameter("minPrice"));
            }
            if (req.getParameter("maxPrice") != null) {
                maxPrice = Double.parseDouble(req.getParameter("maxPrice"));
            }
        } catch (NumberFormatException e) {
            // Ignora i parametri non validi
        }

        Cliente user = (Cliente) req.getSession().getAttribute("user");
        Integer clienteId = (user != null) ? user.getClienteID() : null;

        List<Build> filteredBuilds = buildDAO.doRetrieveFiltered(minPrice, maxPrice, clienteId);

        Map<Integer, String> caseImagePaths = new HashMap<>();
        for (Build build : filteredBuilds) {
            Prodotto caseProduct = prodottoDAO.doRetrieveById(build.getCasePcID());
            if (caseProduct != null) {
                caseImagePaths.put(build.getBuildID(), caseProduct.getImmaginePath());
            }
        }

        // --- NUOVA LOGICA: Identifichiamo le build private dell'utente ---
        Set<Integer> privateBuildIds = new HashSet<>();
        if (user != null) {
            // Recuperiamo le build private dell'utente per sapere quali etichettare
            List<Build> privateBuilds = buildDAO.doRetrievePrivateByClienteId(user.getClienteID());
            for (Build b : privateBuilds) {
                privateBuildIds.add(b.getBuildID());
            }
        }

        // Creiamo un oggetto contenitore per una risposta JSON pulita e completa
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("builds", filteredBuilds);
        responseData.put("caseImagePaths", caseImagePaths);
        responseData.put("privateBuildIds", privateBuildIds); // <-- Aggiungiamo il set di ID alla risposta

        out.print(gson.toJson(responseData));
    }

    private void handleProductSearch(HttpServletRequest req, PrintWriter out) {
        String query = req.getParameter("q");
        if (query != null && !query.trim().isEmpty() && query.length() >= 2) { // Cerca solo se ci sono almeno 2 caratteri
            // Chiama il nuovo metodo DAO, limitando i risultati a 5 per non affollare il menu
            List<Prodotto> results = prodottoDAO.doRetrieveByTextSearch(query, 5);
            out.print(gson.toJson(results));
        } else {
            // Se la query è troppo corta o vuota, restituisci un array vuoto
            out.print(gson.toJson(Collections.emptyList()));
        }
    }

private void handleUpdateCart(HttpServletRequest req, HttpServletResponse resp, PrintWriter out) {
    try {
        String action = req.getParameter("action");
        if (action == null) throw new IllegalArgumentException("Azione non specificata");

        Cliente user = (Cliente) req.getSession().getAttribute("user");


        switch (action) {
            case "update": {
                int quantity = Integer.parseInt(req.getParameter("quantity"));
                if (user != null) {
                    int carrelloItemId = Integer.parseInt(req.getParameter("carrelloItemId"));
                    CarrelloManager.updateItemQuantity(req, carrelloItemId, quantity);
                } else {
                    int productId = Integer.parseInt(req.getParameter("productId"));
                    CarrelloManager.updateItemQuantity(req, productId, quantity);
                }
                break;
            }
            case "remove": {
                if (user != null) {
                    int carrelloItemId = Integer.parseInt(req.getParameter("carrelloItemId"));
                    CarrelloManager.deleteItem(req, carrelloItemId);
                } else {
                    int productId = Integer.parseInt(req.getParameter("productId"));
                    CarrelloManager.deleteItem(req, productId);
                }
                break;
            }
            case "removeBuild": {
                int buildId = Integer.parseInt(req.getParameter("buildId"));
                CarrelloManager.deleteBuild(req, buildId);
                break;
            }
            default:
                throw new IllegalArgumentException("Azione non valida: " + action);
        }

        Map<String, Object> cartData = CarrelloManager.getCartDataForView(req);
        out.print(gson.toJson(cartData));

    } catch (Exception e) {
        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        out.print(gson.toJson(Map.of("error", "Richiesta non valida: " + e.getMessage())));
        e.printStackTrace();
    }
}




}
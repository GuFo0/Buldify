package controller;

import model.bean.Prodotto;
import model.bean.ProdottoDettagliato;
import model.dao.ProdottoDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.ProdottoDettagliatoDAO;

import java.io.IOException;
import java.util.*;

@WebServlet(name = "ProductServlet", value = {"/products", "/product-details"})
public class ProductServlet extends HttpServlet {
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final ProdottoDettagliatoDAO prodottoDettagliatoDAO = new ProdottoDettagliatoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if (path.equals("/products")) {
            // 1. Get raw parameters from the request
            String[] prodottoParams = req.getParameterValues("cat_prodotto");
            String[] hardwareParams = req.getParameterValues("cat_hardware");
            String[] perifericaParams = req.getParameterValues("cat_periferica");
            String[] archiviazioneParams = req.getParameterValues("cat_archiviazione");

            // 2. Create Sets for easy checking in the JSP. This is the key to keeping the JSP clean.
            Set<String> prodottoSet = (prodottoParams != null) ? new HashSet<>(Arrays.asList(prodottoParams)) : Collections.emptySet();
            Set<String> hardwareSet = (hardwareParams != null) ? new HashSet<>(Arrays.asList(hardwareParams)) : Collections.emptySet();
            Set<String> perifericaSet = (perifericaParams != null) ? new HashSet<>(Arrays.asList(perifericaParams)) : Collections.emptySet();
            Set<String> archiviazioneSet = (archiviazioneParams != null) ? new HashSet<>(Arrays.asList(archiviazioneParams)) : Collections.emptySet();

            // 3. Build the filter map for the DAO, applying the intelligent logic
            Map<String, List<String>> filtersForDAO = new HashMap<>();
            boolean isFilterActive = false;

            if (!prodottoSet.isEmpty()) {
                filtersForDAO.put("prodotto", new ArrayList<>(prodottoSet));
                isFilterActive = true;
            }
            // Only add hardware sub-filters IF the main "Hardware" category is NOT selected.
            if (!prodottoSet.contains("Hardware") && !hardwareSet.isEmpty()) {
                filtersForDAO.put("hardware", new ArrayList<>(hardwareSet));
                isFilterActive = true;
                // Only add storage sub-filters IF the main "Archiviazione" category is NOT selected.
                if (!hardwareSet.contains("Archiviazione") && !archiviazioneSet.isEmpty()) {
                    filtersForDAO.put("archiviazione", new ArrayList<>(archiviazioneSet));
                }
            }
            // Only add periferica sub-filters IF the main "Periferica" category is NOT selected.
            if (!prodottoSet.contains("Periferica") && !perifericaSet.isEmpty()) {
                filtersForDAO.put("periferica", new ArrayList<>(perifericaSet));
                isFilterActive = true;
            }

            // 4. Fetch products from the DAO
            List<Prodotto> products;
            if (isFilterActive) {
                products = prodottoDAO.doRetrieveByCategories(filtersForDAO);
            } else {
                products = prodottoDAO.doRetrieveAll();
            }

            // 5. Set attributes for the JSP
            req.setAttribute("products", products);
            // Pass the SETS to the JSP for easy checking
            req.setAttribute("prodottoSet", prodottoSet);
            req.setAttribute("hardwareSet", hardwareSet);
            req.setAttribute("perifericaSet", perifericaSet);
            req.setAttribute("archiviazioneSet", archiviazioneSet);

            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/products.jsp");
            dispatcher.forward(req, resp);

        } else if (path.equals("/product-details")) {
            // Display details for a single product
            try {
                int id = Integer.parseInt(req.getParameter("id"));

                ProdottoDettagliato productDetails = prodottoDettagliatoDAO.doRetrieveByIdWithDetails(id);
                if (productDetails == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Prodotto non trovato");
                    return;
                }
                req.setAttribute("product", productDetails);

                RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/product-details.jsp");
                dispatcher.forward(req, resp);
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Prodotto non valido");
            }
        }
    }
}
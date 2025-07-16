package controller;

import model.bean.Prodotto;
import model.dao.ProdottoDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductServlet", value = {"/products", "/product-details"})
public class ProductServlet extends HttpServlet {
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if (path.equals("/products")) {
            // Display all products
            List<Prodotto> products = prodottoDAO.doRetrieveAll();
            req.setAttribute("products", products);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/products.jsp");
            dispatcher.forward(req, resp);

        } else if (path.equals("/product-details")) {
            // Display details for a single product
            try {
                int id = Integer.parseInt(req.getParameter("id"));
                Prodotto product = prodottoDAO.doRetrieveById(id);
                if (product == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Prodotto non trovato");
                    return;
                }
                req.setAttribute("product", product);
                RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/product-details.jsp");
                dispatcher.forward(req, resp);
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Prodotto non valido");
            }
        }
    }
}
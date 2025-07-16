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
import java.util.stream.Collectors;

@WebServlet("") // Maps to the root URL
public class HomeServlet extends HttpServlet {
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Fetch all products and take the first 4 as "featured"
        List<Prodotto> allProducts = prodottoDAO.doRetrieveAll();
        List<Prodotto> featuredProducts = allProducts.stream().limit(4).collect(Collectors.toList());

        req.setAttribute("featuredProducts", featuredProducts);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/home.jsp");
        dispatcher.forward(req, resp);
    }
}
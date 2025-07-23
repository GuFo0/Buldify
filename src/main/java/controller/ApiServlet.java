package controller;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Prodotto;
import model.bean.ProdottoDettagliato;
import model.dao.ProdottoDAO;
import model.dao.ProdottoDettagliatoDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;

@WebServlet("/api/*")
public class ApiServlet extends HttpServlet {
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final ProdottoDettagliatoDAO prodottoDettagliatoDAO = new ProdottoDettagliatoDAO();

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
            // Aggiungi qui altri endpoint API futuri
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

        // --- AGGIUNGI QUESTO BLOCCO DI DEBUG ---
        System.out.println("DAO ha restituito " + motherboards.size() + " schede madri per il socket " + socket);
        if (!motherboards.isEmpty()) {
            System.out.println("Prima scheda madre: " + motherboards.get(0).getNome());
        }
        // --- FINE BLOCCO DI DEBUG ---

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
}
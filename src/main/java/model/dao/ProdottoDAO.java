package model.dao;

import model.bean.Hardware;
import model.bean.Periferica;
import model.bean.Prodotto;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ProdottoDAO {

    Prodotto extractFromResultSet(ResultSet rs) throws SQLException {
        Prodotto prodotto = new Prodotto();
        prodotto.setProdottoID(rs.getInt("ProdottoID"));
        prodotto.setNome(rs.getString("Nome"));
        prodotto.setDescrizione(rs.getString("Descrizione"));
        prodotto.setPrezzo(rs.getDouble("Prezzo"));
        prodotto.setMarca(rs.getString("Marca"));
        prodotto.setQuantita(rs.getInt("Quantita"));
        prodotto.setSconto(rs.getDouble("Sconto"));
        prodotto.setImmaginePath(rs.getString("ImmaginePath"));
        prodotto.setCategoriaProdotto(model.bean.Prodotto.CategoriaProdotto.valueOf(rs.getString("CategoriaProdotto").trim()));
        return prodotto;
    }

    public List<Prodotto> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Prodotto");
            ResultSet rs = ps.executeQuery();
            List<Prodotto> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Prodotto doRetrieveById(int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Prodotto WHERE ProdottoID=?");
            ps.setInt(1, prodottoID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Prodotto prodotto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Prodotto (Nome, Descrizione, Prezzo, Marca, Quantita, Sconto, ImmaginePath, CategoriaProdotto) VALUES(?, ?, ?, ?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setObject(1, prodotto.getNome());
            ps.setObject(2, prodotto.getDescrizione());
            ps.setObject(3, prodotto.getPrezzo());
            ps.setObject(4, prodotto.getMarca());
            ps.setObject(5, prodotto.getQuantita());
            ps.setObject(6, prodotto.getSconto());
            ps.setObject(7, prodotto.getImmaginePath());
            ps.setObject(8, prodotto.getCategoriaProdotto().name());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            prodotto.setProdottoID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Prodotto prodotto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Prodotto SET Nome=?, Descrizione=?, Prezzo=?, Marca=?, Quantita=?, Sconto=?, ImmaginePath=?, CategoriaProdotto=? WHERE ProdottoID = ?"
            );
            ps.setObject(1, prodotto.getNome());
            ps.setObject(2, prodotto.getDescrizione());
            ps.setObject(3, prodotto.getPrezzo());
            ps.setObject(4, prodotto.getMarca());
            ps.setObject(5, prodotto.getQuantita());
            ps.setObject(6, prodotto.getSconto());
            ps.setObject(7, prodotto.getImmaginePath());
            ps.setObject(8, prodotto.getCategoriaProdotto().name());
            ps.setObject(9, prodotto.getProdottoID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Prodotto WHERE ProdottoID=?");
            ps.setInt(1, prodottoID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Retrieves products filtered by multiple categories at different hierarchical levels.
     *
     * @param categories A map where the key is the hierarchy level ("prodotto", "hardware", "periferica")
     *                   and the value is a list of selected category names for that level.
     * @return A list of filtered products.
     */
    public List<Prodotto> doRetrieveByCategories(Map<String, List<String>> categories) {
        // Base query that joins all necessary tables for filtering
        String baseQuery = "SELECT p.* FROM Prodotto p " +
                "LEFT JOIN Hardware h ON p.ProdottoID = h.HardwareID " +
                "LEFT JOIN Periferica pe ON p.ProdottoID = pe.PerifericaID " +
                "LEFT JOIN Archiviazione a ON h.HardwareID = a.ArchiviazioneID ";

        StringBuilder whereClause = new StringBuilder();
        List<String> params = new ArrayList<>();

        // Build the WHERE clause dynamically
        List<String> conditions = new ArrayList<>();

        // Level 1: Prodotto category (Hardware, Periferica)
        if (categories.containsKey("prodotto") && !categories.get("prodotto").isEmpty()) {
            List<String> productCats = categories.get("prodotto");
            conditions.add("p.CategoriaProdotto IN (" + String.join(",", Collections.nCopies(productCats.size(), "?")) + ")");
            params.addAll(productCats);
        }

        // Level 2: Hardware category (CPU, GPU, etc.)
        if (categories.containsKey("hardware") && !categories.get("hardware").isEmpty()) {
            List<String> hardwareCats = categories.get("hardware");
            conditions.add("h.CategoriaHardware IN (" + String.join(",", Collections.nCopies(hardwareCats.size(), "?")) + ")");
            params.addAll(hardwareCats);
        }

        // Level 2: Periferica category (Mouse, Tastiera, etc.)
        if (categories.containsKey("periferica") && !categories.get("periferica").isEmpty()) {
            List<String> perifericaCats = categories.get("periferica");
            conditions.add("pe.CategoriaPeriferica IN (" + String.join(",", Collections.nCopies(perifericaCats.size(), "?")) + ")");
            params.addAll(perifericaCats);
        }

        if (categories.containsKey("archiviazione") && !categories.get("archiviazione").isEmpty()) {
            List<String> archiviazioneCats = categories.get("archiviazione");
            conditions.add("a.Tipo IN (" + String.join(",", Collections.nCopies(archiviazioneCats.size(), "?")) + ")");
            params.addAll(archiviazioneCats);
        }

        // Combine all conditions with OR, as a product can match any of the selected filters
        if (!conditions.isEmpty()) {
            whereClause.append(" WHERE (").append(String.join(" OR ", conditions)).append(")");
        }

        String finalQuery = baseQuery + whereClause.toString();
        List<Prodotto> products = new ArrayList<>();

        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(finalQuery);

            // Set the parameters for the prepared statement
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                products.add(extractFromResultSet(rs)); // Use your existing helper
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return products;
    }

    /**
     * Retrieves all products belonging to a specific hardware category (e.g., all CPUs).
     *
     * @param category The CategoriaHardware enum value.
     * @return A list of products.
     */
    public List<Prodotto> doRetrieveByHardwareCategory(Hardware.CategoriaHardware category) {
        List<Prodotto> products = new ArrayList<>();
        String query = "SELECT p.* FROM Prodotto p JOIN Hardware h ON p.ProdottoID = h.HardwareID " +
                "WHERE h.CategoriaHardware = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, category.name());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                products.add(extractFromResultSet(rs)); // Use your existing helper
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    /**
     * Retrieves all products belonging to a specific hardware category (e.g., all CPUs).
     *
     * @param category The CategoriaPeriferica enum value.
     * @return A list of products.
     */
    public List<Prodotto> doRetrieveByPerifericaCategory(Periferica.CategoriaPeriferica category) {
        List<Prodotto> products = new ArrayList<>();
        String query = "SELECT p.* FROM Prodotto p JOIN Periferica h ON p.ProdottoID = h.PerifericaID " +
                "WHERE h.CategoriaPeriferica = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, category.name());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                products.add(extractFromResultSet(rs)); // Use your existing helper
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    /**
     * Recupera una lista di prodotti che corrispondono a un termine di ricerca
     * nelle colonne Nome, Marca o Descrizione.
     *
     * @param searchTerm La stringa da cercare.
     * @param limit Il numero massimo di risultati da restituire.
     * @return Una lista di prodotti corrispondenti.
     */
    public List<Prodotto> doRetrieveByTextSearch(String searchTerm, int limit) {
        List<Prodotto> products = new ArrayList<>();
        // La query usa CONCAT per cercare in più colonne e LIKE con '%' per la corrispondenza parziale.
        // L'operatore OR assicura che la corrispondenza in una qualsiasi delle colonne sia sufficiente.
        String query = "SELECT * FROM Prodotto WHERE Nome LIKE ? OR Marca LIKE ? OR Descrizione LIKE ? LIMIT ?";

        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(query);
            String searchPattern = "%" + searchTerm + "%"; // Aggiunge i wildcard per la ricerca parziale
            ps.setString(1, searchPattern);
            ps.setString(2, searchPattern);
            ps.setString(3, searchPattern);
            ps.setInt(4, limit);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                products.add(extractFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }
}


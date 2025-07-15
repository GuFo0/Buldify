package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdottoDAO {

    protected void doSave(Prodotto prodotto) throws SQLException {
        String sql = "INSERT INTO Prodotto (nome, descrizione, prezzo, marca, quantita, sconto, immaginePath, categoriaProdotto) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, prodotto.getNome());
            stmt.setString(2, prodotto.getDescrizione());
            stmt.setDouble(3, prodotto.getPrezzo());
            stmt.setString(4, prodotto.getMarca());
            stmt.setInt(5, prodotto.getQuantita());
            stmt.setDouble(6, prodotto.getSconto());
            stmt.setString(7, prodotto.getImmagine());
            stmt.setString(8, prodotto.getCategoriaProdotto().name());

            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    prodotto.setId(generatedKeys.getInt(1)); // Imposta l'ID generato
                }
            }
        }
    }

    protected void doUpdate(Prodotto prodotto) throws SQLException {
        String sql = "UPDATE Prodotto SET nome = ?, descrizione = ?, prezzo = ?, marca = ?, quantita = ?, sconto = ?, immaginePath = ?, categoriaProdotto = ? " +
                "WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, prodotto.getNome());
            stmt.setString(2, prodotto.getDescrizione());
            stmt.setDouble(3, prodotto.getPrezzo());
            stmt.setString(4, prodotto.getMarca());
            stmt.setInt(5, prodotto.getQuantita());
            stmt.setString(6, prodotto.getImmagine());
            stmt.setString(7, prodotto.getImmagine());
            stmt.setString(8, prodotto.getCategoriaProdotto().name());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Prodotto WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected Prodotto doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM Prodotto WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Prodotto prodotto = new Prodotto();
                    prodotto.setId(rs.getInt("id"));
                    prodotto.setNome(rs.getString("nome"));
                    prodotto.setDescrizione(rs.getString("descrizione"));
                    prodotto.setPrezzo(rs.getDouble("prezzo"));
                    prodotto.setMarca(rs.getString("marca"));
                    prodotto.setQuantita(rs.getInt("quantita"));
                    prodotto.setImmagine(rs.getString("immagine"));
                    prodotto.setSconto(rs.getDouble("sconto"));
                    prodotto.setCategoriaProdotto(Prodotto.CategoriaProdotto.valueOf(rs.getString("CategoriaProdotto")));
                    return prodotto;
                }
            }
        }
        return null;
    }

    public List<Prodotto> doRetriveAll() throws SQLException {
        List<Prodotto> prodotti = new ArrayList<>();
        String sql = "SELECT * FROM Prodotto";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Prodotto prodotto = new Prodotto();
                prodotto.setId(rs.getInt("id"));
                prodotto.setNome(rs.getString("nome"));
                prodotto.setDescrizione(rs.getString("descrizione"));
                prodotto.setPrezzo(rs.getDouble("prezzo"));
                prodotto.setMarca(rs.getString("marca"));
                prodotto.setQuantita(rs.getInt("quantita"));
                prodotto.setImmagine(rs.getString("immagine"));
                prodotto.setSconto(rs.getDouble("sconto"));
                prodotto.setCategoriaProdotto(Prodotto.CategoriaProdotto.valueOf(rs.getString("CategoriaProdotto")));
                prodotti.add(prodotto);
            }
        }
        return prodotti;

    }

}

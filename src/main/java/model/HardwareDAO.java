package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HardwareDAO {

    protected void doSave(Hardware hardware) throws SQLException {
        String sql = "INSERT INTO Hardware (HardwareID, categoriaHardware) " +
                "VALUES (?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, hardware.getId());
            stmt.setString(1, hardware.getCategoriaHardware().name());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(Hardware hardware) throws SQLException {
        String sql = "UPDATE Hardware SET categoriaHardware = ?" +
                "WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, hardware.getNome());
            stmt.setString(2, hardware.getDescrizione());
            stmt.setDouble(3, hardware.getPrezzo());
            stmt.setString(4, hardware.getMarca());
            stmt.setInt(5, hardware.getQuantita());
            stmt.setString(6, hardware.getImmagine());
            stmt.setString(7, hardware.getImmagine());
            stmt.setString(8, hardware.getCategoriaHardware().name());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Hardware WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected Prodotto doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM CPU WHERE id = ?";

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
    public List<Prodotto> doRetriveAll() throws SQLException{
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

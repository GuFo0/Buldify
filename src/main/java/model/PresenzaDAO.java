package model;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class PresenzaDAO {

    public void inserisciPresenza(Presenza presenza) throws SQLException {
        String sql = "INSERT INTO Presenza (carrelloId, prodottoId, quantita, tipoProdotto) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, presenza.getCarrelloId());
            stmt.setInt(2, presenza.getProdottoId());
            stmt.setInt(3, presenza.getQuantita());
            stmt.setString(4, presenza.getTipoProdotto());

            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    presenza.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public List<Presenza> trovaPresenzePerCarrello(int carrelloId) throws SQLException {
        List<Presenza> presenze = new ArrayList<>();
        String sql = "SELECT * FROM Presenza WHERE carrelloId = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, carrelloId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Presenza presenza = new Presenza();
                    presenza.setId(rs.getInt("id"));
                    presenza.setCarrelloId(rs.getInt("carrelloId"));
                    presenza.setProdottoId(rs.getInt("prodottoId"));
                    presenza.setQuantita(rs.getInt("quantita"));
                    presenza.setTipoProdotto(rs.getString("tipoProdotto"));
                    presenze.add(presenza);
                }
            }
        }
        return presenze;
    }

    public void aggiornaQuantitaPresenza(int id, int nuovaQuantita) throws SQLException {
        String sql = "UPDATE Presenza SET quantita = ? WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, nuovaQuantita);
            stmt.setInt(2, id);

            stmt.executeUpdate();
        }
    }

    public void eliminaPresenza(int id) throws SQLException {
        String sql = "DELETE FROM Presenza WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void eliminaPresenzeCarrello(int carrelloId) throws SQLException {
        String sql = "DELETE FROM Presenza WHERE carrelloId = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, carrelloId);
            stmt.executeUpdate();
        }
    }
}
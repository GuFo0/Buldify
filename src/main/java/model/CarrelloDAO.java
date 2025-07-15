package model;// CarrelloDAO.java

import java.sql.*;

public class CarrelloDAO {
    
    public void inserisciCarrello(Carrello carrello) throws SQLException {
        String sql = "INSERT INTO Carrello (clienteId, dataCreazione, dataModifica) VALUES (?, ?, ?)";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, carrello.getClienteId());
            stmt.setTimestamp(2, carrello.getDataCreazione());
            stmt.setTimestamp(3, carrello.getDataModifica());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    carrello.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public Carrello trovaCarrelloPerCliente(int clienteId) throws SQLException {
        String sql = "SELECT * FROM Carrello WHERE clienteId = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Carrello carrello = new Carrello();
                    carrello.setId(rs.getInt("id"));
                    carrello.setClienteId(rs.getInt("clienteId"));
                    carrello.setDataCreazione(rs.getTimestamp("dataCreazione"));
                    carrello.setDataModifica(rs.getTimestamp("dataModifica"));
                    return carrello;
                }
            }
        }
        return null;
    }
    
    public void aggiornaCarrello(Carrello carrello) throws SQLException {
        String sql = "UPDATE Carrello SET dataModifica = ? WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(2, carrello.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaCarrello(int id) throws SQLException {
        String sql = "DELETE FROM Carrello WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
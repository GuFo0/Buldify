// ========================= CLASSI DAO =========================

import model.Ordine;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;





// CPUDAO.java






// PresenzaDAO.java


// OrdineDAO.java
public class OrdineDAO {
    
    public void inserisciOrdine(Ordine ordine) throws SQLException {
        String sql = "INSERT INTO Ordine (clienteId, totale, stato, metodoPagamento, indirizzoSpedizione, dataOrdine) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, ordine.getClienteId());
            stmt.setDouble(2, ordine.getTotale());
            stmt.setString(3, ordine.getStato());
            stmt.setString(4, ordine.getMetodoPagamento());
            stmt.setString(5, ordine.getIndirizzoSpedizione());
            stmt.setTimestamp(6, ordine.getDataOrdine());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    ordine.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public List<Ordine> trovaOrdiniPerCliente(int clienteId) throws SQLException {
        List<Ordine> ordini = new ArrayList<>();
        String sql = "SELECT * FROM Ordine WHERE clienteId = ? ORDER BY dataOrdine DESC";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            
            try (ResultSet rs
package model;// ClienteDAO.java

import java.sql.*;

public class ClienteDAO {
    
    public void inserisciCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO Cliente (nome, cognome, email, password, indirizzo, dataNascita) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCognome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getPassword());
            stmt.setString(5, cliente.getIndirizzo());
            stmt.setDate(6, cliente.getDataNascita());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cliente.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public Cliente trovaClientePerEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE email = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("id"));
                    cliente.setNome(rs.getString("nome"));
                    cliente.setCognome(rs.getString("cognome"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setPassword(rs.getString("password"));
                    cliente.setIndirizzo(rs.getString("indirizzo"));
                    cliente.setDataNascita(rs.getDate("dataNascita"));
                    return cliente;
                }
            }
        }
        return null;
    }
    
    public Cliente trovaClientePerId(int id) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("id"));
                    cliente.setNome(rs.getString("nome"));
                    cliente.setCognome(rs.getString("cognome"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setPassword(rs.getString("password"));
                    cliente.setIndirizzo(rs.getString("indirizzo"));
                    cliente.setDataNascita(rs.getDate("dataNascita"));
                    return cliente;
                }
            }
        }
        return null;
    }
    
    public void aggiornaCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE Cliente SET nome = ?, cognome = ?, email = ?, password = ?, indirizzo = ?, dataNascita = ? WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCognome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getPassword());
            stmt.setString(5, cliente.getIndirizzo());
            stmt.setDate(6, cliente.getDataNascita());
            stmt.setInt(7, cliente.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaCliente(int id) throws SQLException {
        String sql = "DELETE FROM Cliente WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
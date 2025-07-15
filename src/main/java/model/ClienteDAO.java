package model;// ClienteDAO.java

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void doSave(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO Cliente (Nome, Cognome, Email, Telefono, PasswordHash, Indirizzo, CAP) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCognome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefono());
            stmt.setString(5, cliente.getPassword());
            stmt.setString(6, cliente.getIndirizzo());
            stmt.setString(7, cliente.getCAP());

            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cliente.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public Cliente doRetrieveByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE Email = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToCliente(rs);
                }
            }
        }
        return null;
    }


    public Cliente doRetrieveById(int clienteID) throws SQLException {
        String sql = "SELECT * FROM Cliente WHERE ClienteID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clienteID);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToCliente(rs);
                }
            }
        }
        return null;
    }

    public void doUpdate(Cliente cliente) throws SQLException {
        String sql = "UPDATE Cliente SET Nome = ?, Cognome = ?, Email = ?, Telefono = ?, PasswordHash = ?, Indirizzo = ?, CAP = ? " +
                "WHERE ClienteID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCognome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefono());
            stmt.setString(5, cliente.getPassword());
            stmt.setString(6, cliente.getIndirizzo());
            stmt.setString(7, cliente.getCAP());
            stmt.setInt(8, cliente.getId());

            stmt.executeUpdate();
        }
    }

    public List<Cliente> doRetrieveAll() throws SQLException {
        String sql = "SELECT * FROM Cliente";
        List<Cliente> clienti = new ArrayList<>();

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                clienti.add(mapRowToCliente(rs));
            }
        }
        return clienti;
    }

    public void doDelete(int clienteID) throws SQLException {
        String sql = "DELETE FROM Cliente WHERE ClienteID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clienteID);
            stmt.executeUpdate();
        }
    }

    private Cliente mapRowToCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setId(rs.getInt("ClienteID"));
        cliente.setNome(rs.getString("Nome"));
        cliente.setCognome(rs.getString("Cognome"));
        cliente.setEmail(rs.getString("Email"));
        cliente.setTelefono(rs.getString("Telefono"));
        cliente.setPassword(rs.getString("PasswordHash"));
        cliente.setIndirizzo(rs.getString("Indirizzo"));
        cliente.setCAP(rs.getString("CAP"));
        return cliente;
    }
}
}
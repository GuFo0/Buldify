package model.dao;

import model.bean.Cliente;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private Cliente extractFromResultSet(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setClienteID(rs.getInt("ClienteID"));
        cliente.setNome(rs.getString("Nome"));
        cliente.setCognome(rs.getString("Cognome"));
        cliente.setEmail(rs.getString("Email"));
        cliente.setTelefono(rs.getString("Telefono"));
        cliente.setPasswordHash(rs.getString("PasswordHash"));
        cliente.setIndirizzo(rs.getString("Indirizzo"));
        cliente.setCap(rs.getString("CAP"));
        return cliente;
    }

    public List<Cliente> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Cliente");
            ResultSet rs = ps.executeQuery();
            List<Cliente> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cliente doRetrieveById(int clienteID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Cliente WHERE ClienteID=?");
            ps.setInt(1, clienteID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Cliente cliente) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Cliente (Nome, Cognome, Email, Telefono, PasswordHash, Indirizzo, CAP) VALUES(?, ?, ?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setObject(1, cliente.getNome());
            ps.setObject(2, cliente.getCognome());
            ps.setObject(3, cliente.getEmail());
            ps.setObject(4, cliente.getTelefono());
            ps.setObject(5, cliente.getPasswordHash());
            ps.setObject(6, cliente.getIndirizzo());
            ps.setObject(7, cliente.getCap());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            cliente.setClienteID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Cliente cliente) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Cliente SET Nome=?, Cognome=?, Email=?, Telefono=?, PasswordHash=?, Indirizzo=?, CAP=? WHERE ClienteID = ?"
            );
            ps.setObject(1, cliente.getNome());
            ps.setObject(2, cliente.getCognome());
            ps.setObject(3, cliente.getEmail());
            ps.setObject(4, cliente.getTelefono());
            ps.setObject(5, cliente.getPasswordHash());
            ps.setObject(6, cliente.getIndirizzo());
            ps.setObject(7, cliente.getCap());
            ps.setObject(8, cliente.getClienteID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int clienteID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Cliente WHERE ClienteID=?");
            ps.setInt(1, clienteID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cliente doRetrieveByEmailAndPassword(String email, String password) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Cliente WHERE Email=? AND PasswordHash=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // In ClienteDAO.java

    public Cliente doRetrieveByEmail(String email) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Cliente WHERE Email = ?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs); // Use your existing helper
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

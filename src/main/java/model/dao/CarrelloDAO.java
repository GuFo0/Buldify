package model.dao;

import model.bean.Carrello;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarrelloDAO {

    private Carrello extractFromResultSet(ResultSet rs) throws SQLException {
        Carrello carrello = new Carrello();
        carrello.setCarrelloID(rs.getInt("CarrelloID"));
        carrello.setClienteID(rs.getInt("ClienteID"));
        return carrello;
    }

    public List<Carrello> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello");
            ResultSet rs = ps.executeQuery();
            List<Carrello> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Carrello doRetrieveById(int carrelloID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello WHERE CarrelloID=?");
            ps.setInt(1, carrelloID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Carrello carrello) {
        try (Connection con = ConPool.getConnection()) {
            // Correctly includes ClienteID
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Carrello (ClienteID) VALUES(?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setInt(1, carrello.getClienteID()); // The crucial parameter

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            carrello.setCarrelloID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Carrello carrello) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Carrello SET ClienteID=? WHERE CarrelloID = ?"
            );
            ps.setObject(1, carrello.getClienteID());
            ps.setObject(2, carrello.getCarrelloID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int carrelloID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE CarrelloID=?");
            ps.setInt(1, carrelloID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

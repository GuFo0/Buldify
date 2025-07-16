package model.dao;

import model.bean.Cuffie;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CuffieDAO {

    private Cuffie extractFromResultSet(ResultSet rs) throws SQLException {
        Cuffie cuffie = new Cuffie();
        cuffie.setCuffieID(rs.getInt("CuffieID"));
        cuffie.setTipo(rs.getString("Tipo"));
        return cuffie;
    }

    public List<Cuffie> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Cuffie");
            ResultSet rs = ps.executeQuery();
            List<Cuffie> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cuffie doRetrieveById(int cuffieID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Cuffie WHERE CuffieID=?");
            ps.setInt(1, cuffieID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Cuffie cuffie) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Cuffie (CuffieID, Tipo) VALUES(?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, cuffie.getCuffieID());
            ps.setObject(2, cuffie.getTipo());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Cuffie cuffie) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Cuffie SET Tipo=? WHERE CuffieID = ?"
            );
            ps.setObject(1, cuffie.getTipo());
            ps.setObject(2, cuffie.getCuffieID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int cuffieID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Cuffie WHERE CuffieID=?");
            ps.setInt(1, cuffieID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

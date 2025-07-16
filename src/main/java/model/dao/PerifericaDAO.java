package model.dao;

import model.bean.Periferica;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PerifericaDAO {

    private Periferica extractFromResultSet(ResultSet rs) throws SQLException {
        Periferica periferica = new Periferica();
        periferica.setPerifericaID(rs.getInt("PerifericaID"));
        periferica.setCategoriaPeriferica(model.bean.Periferica.CategoriaPeriferica.valueOf(rs.getString("CategoriaPeriferica").trim()));
        return periferica;
    }

    public List<Periferica> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Periferica");
            ResultSet rs = ps.executeQuery();
            List<Periferica> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Periferica doRetrieveById(int perifericaID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Periferica WHERE PerifericaID=?");
            ps.setInt(1, perifericaID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Periferica periferica) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Periferica (PerifericaID, CategoriaPeriferica) VALUES(?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, periferica.getPerifericaID());
            ps.setObject(2, periferica.getCategoriaPeriferica().name());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Periferica periferica) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Periferica SET CategoriaPeriferica=? WHERE PerifericaID = ?"
            );
            ps.setObject(1, periferica.getCategoriaPeriferica().name());
            ps.setObject(2, periferica.getPerifericaID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int perifericaID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Periferica WHERE PerifericaID=?");
            ps.setInt(1, perifericaID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

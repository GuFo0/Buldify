package model.dao;

import model.bean.Psu;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PsuDAO {

    private Psu extractFromResultSet(ResultSet rs) throws SQLException {
        Psu psu = new Psu();
        psu.setPsuID(rs.getInt("PsuID"));
        psu.setPotenzaWatt(rs.getInt("PotenzaWatt"));
        psu.setCertificazione(rs.getString("Certificazione"));
        return psu;
    }

    public List<Psu> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM PSU");
            ResultSet rs = ps.executeQuery();
            List<Psu> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Psu doRetrieveById(int psuID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM PSU WHERE PsuID=?");
            ps.setInt(1, psuID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Psu psu) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO PSU (PsuID, PotenzaWatt, Certificazione) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, psu.getPsuID());
            ps.setObject(2, psu.getPotenzaWatt());
            ps.setObject(3, psu.getCertificazione());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Psu psu) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE PSU SET PotenzaWatt=?, Certificazione=? WHERE PsuID = ?"
            );
            ps.setObject(1, psu.getPotenzaWatt());
            ps.setObject(2, psu.getCertificazione());
            ps.setObject(3, psu.getPsuID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int psuID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM PSU WHERE PsuID=?");
            ps.setInt(1, psuID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

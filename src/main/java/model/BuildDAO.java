package model;// BuildDAO.java

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BuildDAO {
    
    public void inserisciBuild(Build build) throws SQLException {
        String sql = "INSERT INTO Build (nome, descrizione, pubblica, clienteId, prezzoTotale, dataCreazione, cpuId, gpuId, ramId, schedaMadreId, psuId, casePCId, ssdId, hddId) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, build.getNome());
            stmt.setString(2, build.getDescrizione());
            stmt.setBoolean(3, build.isPubblica());
            stmt.setInt(4, build.getClienteId());
            stmt.setDouble(5, build.getPrezzoTotale());
            stmt.setTimestamp(6, build.getDataCreazione());
            stmt.setInt(7, build.getCpuId());
            stmt.setInt(8, build.getGpuId());
            stmt.setInt(9, build.getRamId());
            stmt.setInt(10, build.getSchedaMadreId());
            stmt.setInt(11, build.getPsuId());
            stmt.setInt(12, build.getCasePCId());
            stmt.setInt(13, build.getSsdId());
            stmt.setInt(14, build.getHddId());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    build.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public List<Build> trovaBuildPubbliche() throws SQLException {
        List<Build> builds = new ArrayList<>();
        String sql = "SELECT * FROM Build WHERE pubblica = true";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Build build = new Build();
                build.setId(rs.getInt("id"));
                build.setNome(rs.getString("nome"));
                build.setDescrizione(rs.getString("descrizione"));
                build.setPubblica(rs.getBoolean("pubblica"));
                build.setClienteId(rs.getInt("clienteId"));
                build.setPrezzoTotale(rs.getDouble("prezzoTotale"));
                build.setDataCreazione(rs.getTimestamp("dataCreazione"));
                build.setCpuId(rs.getInt("cpuId"));
                build.setGpuId(rs.getInt("gpuId"));
                build.setRamId(rs.getInt("ramId"));
                build.setSchedaMadreId(rs.getInt("schedaMadreId"));
                build.setPsuId(rs.getInt("psuId"));
                build.setCasePCId(rs.getInt("casePCId"));
                build.setSsdId(rs.getInt("ssdId"));
                build.setHddId(rs.getInt("hddId"));
                builds.add(build);
            }
        }
        return builds;
    }
    
    public List<Build> trovaBuildPerCliente(int clienteId) throws SQLException {
        List<Build> builds = new ArrayList<>();
        String sql = "SELECT * FROM Build WHERE clienteId = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Build build = new Build();
                    build.setId(rs.getInt("id"));
                    build.setNome(rs.getString("nome"));
                    build.setDescrizione(rs.getString("descrizione"));
                    build.setPubblica(rs.getBoolean("pubblica"));
                    build.setClienteId(rs.getInt("clienteId"));
                    build.setPrezzoTotale(rs.getDouble("prezzoTotale"));
                    build.setDataCreazione(rs.getTimestamp("dataCreazione"));
                    build.setCpuId(rs.getInt("cpuId"));
                    build.setGpuId(rs.getInt("gpuId"));
                    build.setRamId(rs.getInt("ramId"));
                    build.setSchedaMadreId(rs.getInt("schedaMadreId"));
                    build.setPsuId(rs.getInt("psuId"));
                    build.setCasePCId(rs.getInt("casePCId"));
                    build.setSsdId(rs.getInt("ssdId"));
                    build.setHddId(rs.getInt("hddId"));
                    builds.add(build);
                }
            }
        }
        return builds;
    }
    
    public Build trovaBuildPerId(int id) throws SQLException {
        String sql = "SELECT * FROM Build WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Build build = new Build();
                    build.setId(rs.getInt("id"));
                    build.setNome(rs.getString("nome"));
                    build.setDescrizione(rs.getString("descrizione"));
                    build.setPubblica(rs.getBoolean("pubblica"));
                    build.setClienteId(rs.getInt("clienteId"));
                    build.setPrezzoTotale(rs.getDouble("prezzoTotale"));
                    build.setDataCreazione(rs.getTimestamp("dataCreazione"));
                    build.setCpuId(rs.getInt("cpuId"));
                    build.setGpuId(rs.getInt("gpuId"));
                    build.setRamId(rs.getInt("ramId"));
                    build.setSchedaMadreId(rs.getInt("schedaMadreId"));
                    build.setPsuId(rs.getInt("psuId"));
                    build.setCasePCId(rs.getInt("casePCId"));
                    build.setSsdId(rs.getInt("ssdId"));
                    build.setHddId(rs.getInt("hddId"));
                    return build;
                }
            }
        }
        return null;
    }
    
    public void aggiornaBuild(Build build) throws SQLException {
        String sql = "UPDATE Build SET nome = ?, descrizione = ?, pubblica = ?, prezzoTotale = ?, cpuId = ?, gpuId = ?, ramId = ?, schedaMadreId = ?, psuId = ?, casePCId = ?, ssdId = ?, hddId = ? WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, build.getNome());
            stmt.setString(2, build.getDescrizione());
            stmt.setBoolean(3, build.isPubblica());
            stmt.setDouble(4, build.getPrezzoTotale());
            stmt.setInt(5, build.getCpuId());
            stmt.setInt(6, build.getGpuId());
            stmt.setInt(7, build.getRamId());
            stmt.setInt(8, build.getSchedaMadreId());
            stmt.setInt(9, build.getPsuId());
            stmt.setInt(10, build.getCasePCId());
            stmt.setInt(11, build.getSsdId());
            stmt.setInt(12, build.getHddId());
            stmt.setInt(13, build.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void eliminaBuild(int id) throws SQLException {
        String sql = "DELETE FROM Build WHERE id = ?";
        
        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
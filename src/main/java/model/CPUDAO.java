package model;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class CPUDAO {

    public void inserisciCPU(CPU cpu) throws SQLException {
        String sql = "INSERT INTO CPU (nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, socket, numeroCore, frequenza, architettura) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cpu.getNome());
            stmt.setString(2, cpu.getDescrizione());
            stmt.setDouble(3, cpu.getPrezzo());
            stmt.setString(4, cpu.getMarca());
            stmt.setInt(5, cpu.getQuantitaDisponibile());
            stmt.setString(6, cpu.getImmagine());
            stmt.setString(7, cpu.getSocket());
            stmt.setInt(8, cpu.getNumeroCore());
            stmt.setDouble(9, cpu.getFrequenza());
            stmt.setString(10, cpu.getArchitettura());

            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cpu.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public List<CPU> trovaTutteCPU() throws SQLException {
        List<CPU> cpus = new ArrayList<>();
        String sql = "SELECT * FROM CPU";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CPU cpu = new CPU();
                cpu.setId(rs.getInt("id"));
                cpu.setNome(rs.getString("nome"));
                cpu.setDescrizione(rs.getString("descrizione"));
                cpu.setPrezzo(rs.getDouble("prezzo"));
                cpu.setMarca(rs.getString("marca"));
                cpu.setQuantitaDisponibile(rs.getInt("quantitaDisponibile"));
                cpu.setImmagine(rs.getString("immagine"));
                cpu.setSocket(rs.getString("socket"));
                cpu.setNumeroCore(rs.getInt("numeroCore"));
                cpu.setFrequenza(rs.getDouble("frequenza"));
                cpu.setArchitettura(rs.getString("architettura"));
                cpus.add(cpu);
            }
        }
        return cpus;
    }

    public CPU trovaCPUPerId(int id) throws SQLException {
        String sql = "SELECT * FROM CPU WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    CPU cpu = new CPU();
                    cpu.setId(rs.getInt("id"));
                    cpu.setNome(rs.getString("nome"));
                    cpu.setDescrizione(rs.getString("descrizione"));
                    cpu.setPrezzo(rs.getDouble("prezzo"));
                    cpu.setMarca(rs.getString("marca"));
                    cpu.setQuantitaDisponibile(rs.getInt("quantitaDisponibile"));
                    cpu.setImmagine(rs.getString("immagine"));
                    cpu.setSocket(rs.getString("socket"));
                    cpu.setNumeroCore(rs.getInt("numeroCore"));
                    cpu.setFrequenza(rs.getDouble("frequenza"));
                    cpu.setArchitettura(rs.getString("architettura"));
                    return cpu;
                }
            }
        }
        return null;
    }

    public List<CPU> trovaCPUPerSocket(String socket) throws SQLException {
        List<CPU> cpus = new ArrayList<>();
        String sql = "SELECT * FROM CPU WHERE socket = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, socket);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    CPU cpu = new CPU();
                    cpu.setId(rs.getInt("id"));
                    cpu.setNome(rs.getString("nome"));
                    cpu.setDescrizione(rs.getString("descrizione"));
                    cpu.setPrezzo(rs.getDouble("prezzo"));
                    cpu.setMarca(rs.getString("marca"));
                    cpu.setQuantitaDisponibile(rs.getInt("quantitaDisponibile"));
                    cpu.setImmagine(rs.getString("immagine"));
                    cpu.setSocket(rs.getString("socket"));
                    cpu.setNumeroCore(rs.getInt("numeroCore"));
                    cpu.setFrequenza(rs.getDouble("frequenza"));
                    cpu.setArchitettura(rs.getString("architettura"));
                    cpus.add(cpu);
                }
            }
        }
        return cpus;
    }

    public void aggiornaCPU(CPU cpu) throws SQLException {
        String sql = "UPDATE CPU SET nome = ?, descrizione = ?, prezzo = ?, marca = ?, quantitaDisponibile = ?, immagine = ?, socket = ?, numeroCore = ?, frequenza = ?, architettura = ? WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpu.getNome());
            stmt.setString(2, cpu.getDescrizione());
            stmt.setDouble(3, cpu.getPrezzo());
            stmt.setString(4, cpu.getMarca());
            stmt.setInt(5, cpu.getQuantitaDisponibile());
            stmt.setString(6, cpu.getImmagine());
            stmt.setString(7, cpu.getSocket());
            stmt.setInt(8, cpu.getNumeroCore());
            stmt.setDouble(9, cpu.getFrequenza());
            stmt.setString(10, cpu.getArchitettura());
            stmt.setInt(11, cpu.getId());

            stmt.executeUpdate();
        }
    }

    public void eliminaCPU(int id) throws SQLException {
        String sql = "DELETE FROM CPU WHERE id = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
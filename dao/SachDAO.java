package dao;

import model.Sach;
import connect.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SachDAO {

    public List<Sach> getAllSach() throws SQLException {
        List<Sach> list = new ArrayList<>();
        String sql = "SELECT * FROM Sach";
        try (Connection conn = MySQLConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Sach s = new Sach();
                s.setMaSach(rs.getString("MaSach"));      // ← ĐÚNG: getMaSach
                s.setTenSach(rs.getString("TenSach"));
                s.setTacGia(rs.getString("TacGia"));
                s.setNhaXuatBan(rs.getString("NhaXuatBan"));
                s.setNamXuatBan(rs.getInt("NamXuatBan"));
                s.setSoLuong(rs.getInt("SoLuong"));
                s.setGiaTien(rs.getDouble("GiaTien"));
                list.add(s);
            }
        }
        return list;
    }

    public boolean addSach(Sach s) throws SQLException {
        String sql = "INSERT INTO Sach VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getMaSach());
            ps.setString(2, s.getTenSach());
            ps.setString(3, s.getTacGia());
            ps.setString(4, s.getNhaXuatBan());
            ps.setInt(5, s.getNamXuatBan());
            ps.setInt(6, s.getSoLuong());
            ps.setDouble(7, s.getGiaTien());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSach(Sach s) throws SQLException {
        String sql = "UPDATE Sach SET TenSach=?, TacGia=?, NhaXuatBan=?, NamXuatBan=?, SoLuong=?, GiaTien=? WHERE MaSach=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getTenSach());
            ps.setString(2, s.getTacGia());
            ps.setString(3, s.getNhaXuatBan());
            ps.setInt(4, s.getNamXuatBan());
            ps.setInt(5, s.getSoLuong());
            ps.setDouble(6, s.getGiaTien());
            ps.setString(7, s.getMaSach());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteSach(String maSach) throws SQLException {
        String sql = "DELETE FROM Sach WHERE MaSach=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSach);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Sach> searchSach(String keyword) throws SQLException {
        List<Sach> list = new ArrayList<>();
        String sql = "SELECT * FROM Sach WHERE TenSach LIKE ? OR TacGia LIKE ? OR MaSach LIKE ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Sach s = new Sach();
                s.setMaSach(rs.getString("MaSach"));
                s.setTenSach(rs.getString("TenSach"));
                s.setTacGia(rs.getString("TacGia"));
                s.setNhaXuatBan(rs.getString("NhaXuatBan"));
                s.setNamXuatBan(rs.getInt("NamXuatBan"));
                s.setSoLuong(rs.getInt("SoLuong"));
                s.setGiaTien(rs.getDouble("GiaTien"));
                list.add(s);
            }
        }
        return list;
    }

    public Sach getSachByMa(String maSach) throws SQLException {
        String sql = "SELECT * FROM Sach WHERE MaSach=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSach);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Sach s = new Sach();
                s.setMaSach(rs.getString("MaSach"));
                s.setTenSach(rs.getString("TenSach"));
                s.setTacGia(rs.getString("TacGia"));
                s.setNhaXuatBan(rs.getString("NhaXuatBan"));
                s.setNamXuatBan(rs.getInt("NamXuatBan"));
                s.setSoLuong(rs.getInt("SoLuong"));
                s.setGiaTien(rs.getDouble("GiaTien"));
                return s;
            }
        }
        return null;
    }
}
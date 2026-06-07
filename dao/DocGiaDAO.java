package dao;

import model.DocGia;
import connect.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocGiaDAO {

    public List<DocGia> getAllDocGia() throws SQLException {
        List<DocGia> list = new ArrayList<>();
        String sql = "SELECT * FROM DocGia ORDER BY MaDocGia";
        try (Connection conn = MySQLConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                DocGia dg = new DocGia();
                dg.setMaDocGia(rs.getString("MaDocGia"));
                dg.setHoTen(rs.getString("HoTen"));
                dg.setNgaySinh(rs.getDate("NgaySinh"));
                dg.setGioiTinh(rs.getString("GioiTinh"));
                dg.setDiaChi(rs.getString("DiaChi"));
                dg.setSoDienThoai(rs.getString("SoDienThoai"));
                dg.setEmail(rs.getString("Email"));
                list.add(dg);
            }
        }
        return list;
    }

    public boolean addDocGia(DocGia dg) throws SQLException {
        String sql = "INSERT INTO DocGia VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dg.getMaDocGia());
            ps.setString(2, dg.getHoTen());
            ps.setDate(3, new java.sql.Date(dg.getNgaySinh().getTime()));
            ps.setString(4, dg.getGioiTinh());
            ps.setString(5, dg.getDiaChi());
            ps.setString(6, dg.getSoDienThoai());
            ps.setString(7, dg.getEmail());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateDocGia(DocGia dg) throws SQLException {
        String sql = "UPDATE DocGia SET HoTen=?, NgaySinh=?, GioiTinh=?, DiaChi=?, SoDienThoai=?, Email=? WHERE MaDocGia=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dg.getHoTen());
            ps.setDate(2, new java.sql.Date(dg.getNgaySinh().getTime()));
            ps.setString(3, dg.getGioiTinh());
            ps.setString(4, dg.getDiaChi());
            ps.setString(5, dg.getSoDienThoai());
            ps.setString(6, dg.getEmail());
            ps.setString(7, dg.getMaDocGia());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteDocGia(String maDocGia) throws SQLException {
        String sql = "DELETE FROM DocGia WHERE MaDocGia=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDocGia);
            return ps.executeUpdate() > 0;
        }
    }

    public List<DocGia> searchDocGia(String keyword) throws SQLException {
        List<DocGia> list = new ArrayList<>();
        String sql = "SELECT * FROM DocGia WHERE HoTen LIKE ? OR MaDocGia LIKE ? OR SoDienThoai LIKE ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DocGia dg = new DocGia();
                dg.setMaDocGia(rs.getString("MaDocGia"));
                dg.setHoTen(rs.getString("HoTen"));
                dg.setNgaySinh(rs.getDate("NgaySinh"));
                dg.setGioiTinh(rs.getString("GioiTinh"));
                dg.setDiaChi(rs.getString("DiaChi"));
                dg.setSoDienThoai(rs.getString("SoDienThoai"));
                dg.setEmail(rs.getString("Email"));
                list.add(dg);
            }
        }
        return list;
    }
}
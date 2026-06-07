package dao;

import model.MuonTra;
import connect.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MuonTraDAO {

    public List<MuonTra> getAllMuonTra() throws SQLException {
        List<MuonTra> list = new ArrayList<>();
        String sql = "SELECT * FROM MuonTra ORDER BY NgayMuon DESC";
        try (Connection conn = MySQLConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                MuonTra mt = new MuonTra();
                mt.setMaMuon(rs.getString("MaMuon"));
                mt.setMaDocGia(rs.getString("MaDocGia"));
                mt.setMaSach(rs.getString("MaSach"));
                mt.setNgayMuon(rs.getDate("NgayMuon"));
                mt.setNgayHenTra(rs.getDate("NgayHenTra"));
                mt.setNgayTra(rs.getDate("NgayTra"));
                mt.setTinhTrang(rs.getString("TinhTrang"));
                mt.setTienPhat(rs.getDouble("TienPhat"));
                list.add(mt);
            }
        }
        return list;
    }

    public boolean addMuonTra(MuonTra mt) throws SQLException {
        String sql = "INSERT INTO MuonTra VALUES (?,?,?,?,?,?,?,?)";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mt.getMaMuon());
            ps.setString(2, mt.getMaDocGia());
            ps.setString(3, mt.getMaSach());
            ps.setDate(4, new java.sql.Date(mt.getNgayMuon().getTime()));
            ps.setDate(5, new java.sql.Date(mt.getNgayHenTra().getTime()));
            ps.setDate(6, mt.getNgayTra() != null ? new java.sql.Date(mt.getNgayTra().getTime()) : null);
            ps.setString(7, mt.getTinhTrang());
            ps.setDouble(8, mt.getTienPhat());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateMuonTra(MuonTra mt) throws SQLException {
        String sql = "UPDATE MuonTra SET NgayTra=?, TinhTrang=?, TienPhat=? WHERE MaMuon=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, mt.getNgayTra() != null ? new java.sql.Date(mt.getNgayTra().getTime()) : null);
            ps.setString(2, mt.getTinhTrang());
            ps.setDouble(3, mt.getTienPhat());
            ps.setString(4, mt.getMaMuon());
            return ps.executeUpdate() > 0;
        }
    }

    public List<MuonTra> getMuonTraByDocGia(String maDocGia) throws SQLException {
        List<MuonTra> list = new ArrayList<>();
        String sql = "SELECT * FROM MuonTra WHERE MaDocGia=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDocGia);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                MuonTra mt = new MuonTra();
                mt.setMaMuon(rs.getString("MaMuon"));
                mt.setMaDocGia(rs.getString("MaDocGia"));
                mt.setMaSach(rs.getString("MaSach"));
                mt.setNgayMuon(rs.getDate("NgayMuon"));
                mt.setNgayHenTra(rs.getDate("NgayHenTra"));
                mt.setNgayTra(rs.getDate("NgayTra"));
                mt.setTinhTrang(rs.getString("TinhTrang"));
                mt.setTienPhat(rs.getDouble("TienPhat"));
                list.add(mt);
            }
        }
        return list;
    }

    public boolean isSachDangMuon(String maSach) throws SQLException {
        String sql = "SELECT COUNT(*) FROM MuonTra WHERE MaSach=? AND TinhTrang='Đang mượn'";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSach);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }
        return false;
    }
}

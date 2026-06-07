package dao;

import model.NguoiDung;
import connect.MySQLConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NguoiDungDAO {

    // Lấy thông tin user theo tên đăng nhập
    public NguoiDung getNguoiDungByTen(String tenDangNhap) throws SQLException {
        String sql = "SELECT * FROM NguoiDung WHERE TenDangNhap=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                NguoiDung nd = new NguoiDung();
                nd.setTenDangNhap(rs.getString("TenDangNhap"));
                nd.setMatKhau(rs.getString("MatKhau"));
                nd.setHoTen(rs.getString("HoTen"));
                nd.setEmail(rs.getString("Email"));
                nd.setSoDienThoai(rs.getString("SoDienThoai"));
                nd.setVaiTro(rs.getString("VaiTro"));
                nd.setMaThe(rs.getString("MaThe"));
                nd.setNgayDangKy(rs.getDate("NgayDangKy"));
                nd.setHanSuDung(rs.getDate("HanSuDung"));
                nd.setNgayTao(rs.getTimestamp("NgayTao"));
                return nd;
            }
        }
        return null;
    }

    // Cập nhật thông tin user
    public boolean updateNguoiDung(NguoiDung nd) throws SQLException {
        String sql = "UPDATE NguoiDung SET HoTen=?, Email=?, SoDienThoai=? WHERE TenDangNhap=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nd.getHoTen());
            ps.setString(2, nd.getEmail());
            ps.setString(3, nd.getSoDienThoai());
            ps.setString(4, nd.getTenDangNhap());
            return ps.executeUpdate() > 0;
        }
    }

    // Lấy lịch sử mượn sách của user
    public List<String[]> getLichSuMuon(String tenDangNhap) throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT m.MaMuon, m.MaSach, s.TenSach, m.NgayMuon, m.NgayHenTra, " +
                "IFNULL(m.NgayTra, 'Chưa trả') as NgayTra, m.TinhTrang, m.TienPhat " +
                "FROM MuonTra m JOIN Sach s ON m.MaSach = s.MaSach " +
                "WHERE m.MaDocGia = (SELECT MaDocGia FROM DocGia WHERE Email=? LIMIT 1) " +
                "ORDER BY m.NgayMuon DESC";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] row = new String[8];
                row[0] = rs.getString("MaMuon");
                row[1] = rs.getString("MaSach");
                row[2] = rs.getString("TenSach");
                row[3] = rs.getString("NgayMuon").toString();
                row[4] = rs.getString("NgayHenTra").toString();
                row[5] = rs.getString("NgayTra");
                row[6] = rs.getString("TinhTrang");
                row[7] = String.valueOf(rs.getDouble("TienPhat"));
                list.add(row);
            }
        }
        return list;
    }

    // Tạo mã thẻ tự động
    public String generateMaThe() throws SQLException {
        String sql = "SELECT MAX(CAST(SUBSTRING(MaThe, 3) AS UNSIGNED)) as max_id FROM NguoiDung WHERE MaThe IS NOT NULL";
        try (Connection conn = MySQLConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                int maxId = rs.getInt("max_id");
                return "TV" + String.format("%06d", maxId + 1);
            }
        }
        return "TV000001";
    }
}

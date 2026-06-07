package ui;

import dao.MuonTraDAO;
import dao.SachDAO;
import dao.DocGiaDAO;
import dao.NguoiDungDAO;
import model.DocGia;
import model.NguoiDung;
import model.MuonTra;
import model.Sach;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;

public class UserThongKePanel extends JPanel {
    private String tenDangNhap;
    private NguoiDung nguoiDung;
    private DocGia docGiaHienTai;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel lblTongMuon, lblDangMuon, lblDaTra, lblTongPhat;
    private MuonTraDAO muonTraDAO;
    private SachDAO sachDAO;
    private DocGiaDAO docGiaDAO;
    private NguoiDungDAO nguoiDungDAO;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public UserThongKePanel(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
        muonTraDAO = new MuonTraDAO();
        sachDAO = new SachDAO();
        docGiaDAO = new DocGiaDAO();
        nguoiDungDAO = new NguoiDungDAO();

        try {
            nguoiDung = nguoiDungDAO.getNguoiDungByTen(tenDangNhap);
            List<DocGia> listDG = docGiaDAO.getAllDocGia();
            for (DocGia dg : listDG) {
                if (dg.getEmail() != null && dg.getEmail().equals(nguoiDung.getEmail())) {
                    docGiaHienTai = dg;
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        initComponents();
        loadThongKe();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel thống kê nhanh
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.setBorder(new TitledBorder("📊 Thống kê của bạn"));

        lblTongMuon = createStatCard("📖 Tổng số lượt mượn", "0");
        lblDangMuon = createStatCard("🔄 Đang mượn", "0");
        lblDaTra = createStatCard("✅ Đã trả", "0");
        lblTongPhat = createStatCard("💰 Tổng tiền phạt", "0 VNĐ");

        statsPanel.add(lblTongMuon);
        statsPanel.add(lblDangMuon);
        statsPanel.add(lblDaTra);
        statsPanel.add(lblTongPhat);

        // Panel chi tiết
        String[] columns = {"Mã mượn", "Mã sách", "Tên sách", "Ngày mượn", "Hẹn trả", "Ngày trả", "Tình trạng", "Tiền phạt"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new TitledBorder("📋 Chi tiết lịch sử mượn sách"));

        // Button làm mới
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRefresh = new JButton("🔄 Làm mới");
        btnRefresh.setBackground(new Color(0, 153, 204));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> loadThongKe());
        buttonPanel.add(btnRefresh);

        add(statsPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JLabel createStatCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitle.setForeground(new Color(100, 100, 100));

        JLabel lblValue = new JLabel(value, SwingConstants.CENTER);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblValue.setForeground(new Color(0, 102, 204));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        JLabel result = new JLabel();
        result.setLayout(new BorderLayout());
        result.add(card, BorderLayout.CENTER);
        return result;
    }

    private void updateStatCard(JLabel card, String newValue) {
        JPanel panel = (JPanel) ((JLabel) card).getComponent(0);
        JLabel lblValue = (JLabel) panel.getComponent(1);
        lblValue.setText(newValue);
    }

    private void loadThongKe() {
        if (docGiaHienTai == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin độc giả!");
            return;
        }

        tableModel.setRowCount(0);
        int tongMuon = 0;
        int dangMuon = 0;
        int daTra = 0;
        double tongPhat = 0;

        try {
            List<MuonTra> list = muonTraDAO.getAllMuonTra();
            for (MuonTra mt : list) {
                if (mt.getMaDocGia().equals(docGiaHienTai.getMaDocGia())) {
                    tongMuon++;

                    if (mt.getTinhTrang().equals("Đang mượn")) {
                        dangMuon++;
                    } else {
                        daTra++;
                        tongPhat += mt.getTienPhat();
                    }

                    String tenSach = "";
                    try {
                        Sach s = sachDAO.getSachByMa(mt.getMaSach());
                        tenSach = s != null ? s.getTenSach() : "";
                    } catch (SQLException e) {}

                    String ngayTra = mt.getNgayTra() != null ? sdf.format(mt.getNgayTra()) : "Chưa trả";

                    tableModel.addRow(new Object[]{
                            mt.getMaMuon(), mt.getMaSach(), tenSach,
                            sdf.format(mt.getNgayMuon()), sdf.format(mt.getNgayHenTra()),
                            ngayTra, mt.getTinhTrang(),
                            mt.getTienPhat() > 0 ? String.format("%,.0f VNĐ", mt.getTienPhat()) : "0 VNĐ"
                    });
                }
            }

            updateStatCard(lblTongMuon, String.valueOf(tongMuon));
            updateStatCard(lblDangMuon, String.valueOf(dangMuon));
            updateStatCard(lblDaTra, String.valueOf(daTra));
            updateStatCard(lblTongPhat, String.format("%,.0f VNĐ", tongPhat));

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải thống kê: " + e.getMessage());
        }
    }
}

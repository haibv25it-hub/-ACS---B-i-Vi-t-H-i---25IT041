package ui;

import dao.SachDAO;
import dao.DocGiaDAO;
import dao.MuonTraDAO;
import model.MuonTra;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;

public class ThongKePanel extends JPanel {
    private JLabel lblTongSach, lblTongDocGia, lblDangMuon, lblDaTra;
    private JTable tableThongKe;
    private DefaultTableModel tableModel;
    private SachDAO sachDAO;
    private DocGiaDAO docGiaDAO;
    private MuonTraDAO muonTraDAO;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public ThongKePanel() {
        sachDAO = new SachDAO();
        docGiaDAO = new DocGiaDAO();
        muonTraDAO = new MuonTraDAO();
        initComponents();
        loadThongKe();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel thống kê nhanh
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.setBorder(new TitledBorder("Thống kê nhanh"));

        lblTongSach = createStatCard("📚 Tổng số sách", "0");
        lblTongDocGia = createStatCard("👥 Tổng độc giả", "0");
        lblDangMuon = createStatCard("📖 Sách đang mượn", "0");
        lblDaTra = createStatCard("✅ Sách đã trả", "0");

        statsPanel.add(lblTongSach);
        statsPanel.add(lblTongDocGia);
        statsPanel.add(lblDangMuon);
        statsPanel.add(lblDaTra);

        // Panel chi tiết
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBorder(new TitledBorder("Chi tiết mượn/trả"));

        String[] columns = {"Mã mượn", "Mã độc giả", "Mã sách", "Ngày mượn", "Hẹn trả", "Ngày trả", "Tình trạng", "Tiền phạt"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableThongKe = new JTable(tableModel);
        tableThongKe.setFont(new Font("Arial", Font.PLAIN, 13));
        tableThongKe.setRowHeight(25);
        tableThongKe.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(tableThongKe);

        // Panel button làm mới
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
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setForeground(new Color(100, 100, 100));

        JLabel lblValue = new JLabel(value, SwingConstants.CENTER);
        lblValue.setFont(new Font("Arial", Font.BOLD, 28));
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
        try {
            // Thống kê số lượng
            int tongSach = sachDAO.getAllSach().size();
            int tongDocGia = docGiaDAO.getAllDocGia().size();

            List<MuonTra> list = muonTraDAO.getAllMuonTra();
            int dangMuon = (int) list.stream().filter(m -> m.getTinhTrang().equals("Đang mượn")).count();
            int daTra = (int) list.stream().filter(m -> m.getTinhTrang().equals("Đã trả")).count();

            updateStatCard(lblTongSach, String.valueOf(tongSach));
            updateStatCard(lblTongDocGia, String.valueOf(tongDocGia));
            updateStatCard(lblDangMuon, String.valueOf(dangMuon));
            updateStatCard(lblDaTra, String.valueOf(daTra));

            // Load chi tiết
            tableModel.setRowCount(0);
            for (MuonTra mt : list) {
                String ngayTra = mt.getNgayTra() != null ? sdf.format(mt.getNgayTra()) : "Chưa trả";
                tableModel.addRow(new Object[]{
                        mt.getMaMuon(), mt.getMaDocGia(), mt.getMaSach(),
                        sdf.format(mt.getNgayMuon()), sdf.format(mt.getNgayHenTra()),
                        ngayTra, mt.getTinhTrang(), mt.getTienPhat() + " VNĐ"
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải thống kê: " + e.getMessage());
        }
    }
}
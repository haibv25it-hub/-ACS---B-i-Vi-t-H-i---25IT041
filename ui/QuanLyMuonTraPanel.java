package ui;

import dao.MuonTraDAO;
import dao.SachDAO;
import dao.DocGiaDAO;
import model.MuonTra;
import model.Sach;
import model.DocGia;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class QuanLyMuonTraPanel extends JPanel {
    private JTextField txtMaMuon, txtMaDocGia, txtTenDocGia, txtMaSach, txtTenSach;
    private JSpinner spNgayMuon, spNgayHenTra;
    private JButton btnSearchDocGia, btnSearchSach, btnMuon, btnTra, btnRefresh;
    private JTable table;
    private DefaultTableModel tableModel;
    private MuonTraDAO muonTraDAO;
    private SachDAO sachDAO;
    private DocGiaDAO docGiaDAO;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public QuanLyMuonTraPanel() {
        muonTraDAO = new MuonTraDAO();
        sachDAO = new SachDAO();
        docGiaDAO = new DocGiaDAO();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel mượn sách
        JPanel muonPanel = new JPanel(new GridBagLayout());
        muonPanel.setBorder(new TitledBorder("Mượn sách"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0;
        muonPanel.add(new JLabel("Mã phiếu mượn:"), gbc);
        gbc.gridx = 1;
        txtMaMuon = new JTextField(15);
        muonPanel.add(txtMaMuon, gbc);

        gbc.gridx = 2;
        muonPanel.add(new JLabel("Ngày mượn:"), gbc);
        gbc.gridx = 3;
        spNgayMuon = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor deMuon = new JSpinner.DateEditor(spNgayMuon, "dd/MM/yyyy");
        spNgayMuon.setEditor(deMuon);
        spNgayMuon.setValue(new Date());
        muonPanel.add(spNgayMuon, gbc);

        // Row 1 - Mã độc giả
        gbc.gridx = 0; gbc.gridy = 1;
        muonPanel.add(new JLabel("Mã độc giả:"), gbc);
        gbc.gridx = 1;
        JPanel docGiaPanel = new JPanel(new BorderLayout(5, 0));
        txtMaDocGia = new JTextField(10);
        btnSearchDocGia = new JButton("🔍 Tìm");
        btnSearchDocGia.setPreferredSize(new Dimension(70, 25));
        docGiaPanel.add(txtMaDocGia, BorderLayout.CENTER);
        docGiaPanel.add(btnSearchDocGia, BorderLayout.EAST);
        muonPanel.add(docGiaPanel, gbc);

        gbc.gridx = 2;
        muonPanel.add(new JLabel("Tên độc giả:"), gbc);
        gbc.gridx = 3;
        txtTenDocGia = new JTextField(15);
        txtTenDocGia.setEditable(false);
        txtTenDocGia.setBackground(Color.LIGHT_GRAY);
        muonPanel.add(txtTenDocGia, gbc);

        // Row 2 - Mã sách
        gbc.gridx = 0; gbc.gridy = 2;
        muonPanel.add(new JLabel("Mã sách:"), gbc);
        gbc.gridx = 1;
        JPanel sachPanel = new JPanel(new BorderLayout(5, 0));
        txtMaSach = new JTextField(10);
        btnSearchSach = new JButton("🔍 Tìm");
        btnSearchSach.setPreferredSize(new Dimension(70, 25));
        sachPanel.add(txtMaSach, BorderLayout.CENTER);
        sachPanel.add(btnSearchSach, BorderLayout.EAST);
        muonPanel.add(sachPanel, gbc);

        gbc.gridx = 2;
        muonPanel.add(new JLabel("Tên sách:"), gbc);
        gbc.gridx = 3;
        txtTenSach = new JTextField(15);
        txtTenSach.setEditable(false);
        txtTenSach.setBackground(Color.LIGHT_GRAY);
        muonPanel.add(txtTenSach, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 3;
        muonPanel.add(new JLabel("Ngày hẹn trả:"), gbc);
        gbc.gridx = 1;
        spNgayHenTra = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor deHen = new JSpinner.DateEditor(spNgayHenTra, "dd/MM/yyyy");
        spNgayHenTra.setEditor(deHen);
        // Mặc định hẹn trả sau 14 ngày
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        spNgayHenTra.setValue(cal.getTime());
        muonPanel.add(spNgayHenTra, gbc);

        // Panel button mượn/trả
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnMuon = createButton("📖 Mượn sách", new Color(0, 153, 204));
        btnTra = createButton("🔄 Trả sách", new Color(255, 153, 0));
        btnRefresh = createButton("🔄 Làm mới", new Color(102, 102, 102));

        buttonPanel.add(btnMuon);
        buttonPanel.add(btnTra);
        buttonPanel.add(btnRefresh);

        // Panel chứa form mượn + button
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(muonPanel, BorderLayout.CENTER);
        northPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Table danh sách mượn/trả
        String[] columns = {"Mã mượn", "Mã độc giả", "Tên độc giả", "Mã sách", "Tên sách",
                "Ngày mượn", "Hẹn trả", "Ngày trả", "Tình trạng", "Tiền phạt"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        // Bắt sự kiện click vào bảng để load thông tin trả sách
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedMuonTra();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new TitledBorder("Danh sách mượn/trả"));

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Events
        btnSearchDocGia.addActionListener(e -> searchDocGia());
        btnSearchSach.addActionListener(e -> searchSach());
        btnMuon.addActionListener(e -> muonSach());
        btnTra.addActionListener(e -> traSach());
        btnRefresh.addActionListener(e -> {
            clearFields();
            loadData();
        });

        // Enter key events
        txtMaDocGia.addActionListener(e -> searchDocGia());
        txtMaSach.addActionListener(e -> searchSach());
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(130, 35));
        return btn;
    }

    private void searchDocGia() {
        String maDocGia = txtMaDocGia.getText().trim();
        if (maDocGia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã độc giả!");
            return;
        }

        try {
            DocGia dg = docGiaDAO.getAllDocGia().stream()
                    .filter(d -> d.getMaDocGia().equals(maDocGia))
                    .findFirst()
                    .orElse(null);

            if (dg != null) {
                txtTenDocGia.setText(dg.getHoTen());
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy độc giả!");
                txtTenDocGia.setText("");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void searchSach() {
        String maSach = txtMaSach.getText().trim();
        if (maSach.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sách!");
            return;
        }

        try {
            Sach s = sachDAO.getSachByMa(maSach);
            if (s != null) {
                txtTenSach.setText(s.getTenSach());
                // Kiểm tra sách còn không
                if (s.getSoLuong() <= 0) {
                    JOptionPane.showMessageDialog(this, "Sách này đã hết, không thể mượn!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                }
                // Kiểm tra sách đang được mượn chưa
                if (muonTraDAO.isSachDangMuon(maSach)) {
                    JOptionPane.showMessageDialog(this, "Sách này đang được mượn!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy sách!");
                txtTenSach.setText("");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void muonSach() {
        String maMuon = txtMaMuon.getText().trim();
        String maDocGia = txtMaDocGia.getText().trim();
        String maSach = txtMaSach.getText().trim();

        if (maMuon.isEmpty() || maDocGia.isEmpty() || maSach.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin mượn sách!");
            return;
        }

        if (txtTenDocGia.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã độc giả không tồn tại!");
            return;
        }

        if (txtTenSach.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã sách không tồn tại!");
            return;
        }

        try {
            // Kiểm tra sách còn không
            Sach s = sachDAO.getSachByMa(maSach);
            if (s.getSoLuong() <= 0) {
                JOptionPane.showMessageDialog(this, "Sách đã hết, không thể mượn!");
                return;
            }

            // Kiểm tra sách đang được mượn chưa
            if (muonTraDAO.isSachDangMuon(maSach)) {
                JOptionPane.showMessageDialog(this, "Sách này đang được mượn!");
                return;
            }

            MuonTra mt = new MuonTra();
            mt.setMaMuon(maMuon);
            mt.setMaDocGia(maDocGia);
            mt.setMaSach(maSach);
            mt.setNgayMuon((Date) spNgayMuon.getValue());
            mt.setNgayHenTra((Date) spNgayHenTra.getValue());
            mt.setNgayTra(null);
            mt.setTinhTrang("Đang mượn");
            mt.setTienPhat(0);

            if (muonTraDAO.addMuonTra(mt)) {
                // Cập nhật số lượng sách
                s.setSoLuong(s.getSoLuong() - 1);
                sachDAO.updateSach(s);

                JOptionPane.showMessageDialog(this, "Mượn sách thành công!");
                loadData();
                clearFields();
                generateMaMuon();
            } else {
                JOptionPane.showMessageDialog(this, "Mượn sách thất bại!");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                JOptionPane.showMessageDialog(this, "Mã phiếu mượn đã tồn tại!");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
        }
    }

    private void traSach() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phiếu mượn cần trả sách!");
            return;
        }

        String maMuon = tableModel.getValueAt(row, 0).toString();
        String tinhTrang = tableModel.getValueAt(row, 8).toString();

        if (tinhTrang.equals("Đã trả")) {
            JOptionPane.showMessageDialog(this, "Sách này đã được trả rồi!");
            return;
        }

        // Tính tiền phạt nếu trả muộn
        double tienPhat = 0;
        try {
            Date ngayHenTra = sdf.parse(tableModel.getValueAt(row, 6).toString());
            Date ngayTra = new Date();

            long diff = ngayTra.getTime() - ngayHenTra.getTime();
            long soNgayTre = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

            if (soNgayTre > 0) {
                tienPhat = soNgayTre * 5000; // 5000đ/ngày trễ
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Sách trả muộn " + soNgayTre + " ngày.\nTiền phạt: " + tienPhat + " VNĐ.\nCó muốn trả không?",
                        "Xác nhận trả sách", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            } else {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Xác nhận trả sách đúng hạn?",
                        "Xác nhận trả sách", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            MuonTra mt = new MuonTra();
            mt.setMaMuon(maMuon);
            mt.setNgayTra(ngayTra);
            mt.setTinhTrang("Đã trả");
            mt.setTienPhat(tienPhat);

            if (muonTraDAO.updateMuonTra(mt)) {
                // Cập nhật lại số lượng sách
                String maSach = tableModel.getValueAt(row, 3).toString();
                Sach s = sachDAO.getSachByMa(maSach);
                s.setSoLuong(s.getSoLuong() + 1);
                sachDAO.updateSach(s);

                JOptionPane.showMessageDialog(this, "Trả sách thành công!\nTiền phạt: " + tienPhat + " VNĐ");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Trả sách thất bại!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<MuonTra> list = muonTraDAO.getAllMuonTra();
            for (MuonTra mt : list) {
                String tenDocGia = "";
                String tenSach = "";

                try {
                    DocGia dg = docGiaDAO.getAllDocGia().stream()
                            .filter(d -> d.getMaDocGia().equals(mt.getMaDocGia()))
                            .findFirst().orElse(null);
                    tenDocGia = dg != null ? dg.getHoTen() : "";

                    Sach s = sachDAO.getSachByMa(mt.getMaSach());
                    tenSach = s != null ? s.getTenSach() : "";
                } catch (SQLException e) {}

                String ngayTra = mt.getNgayTra() != null ? sdf.format(mt.getNgayTra()) : "Chưa trả";

                tableModel.addRow(new Object[]{
                        mt.getMaMuon(), mt.getMaDocGia(), tenDocGia,
                        mt.getMaSach(), tenSach, sdf.format(mt.getNgayMuon()),
                        sdf.format(mt.getNgayHenTra()), ngayTra, mt.getTinhTrang(), mt.getTienPhat()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
        }
    }

    private void loadSelectedMuonTra() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtMaMuon.setText(tableModel.getValueAt(row, 0).toString());
            txtMaDocGia.setText(tableModel.getValueAt(row, 1).toString());
            txtTenDocGia.setText(tableModel.getValueAt(row, 2).toString());
            txtMaSach.setText(tableModel.getValueAt(row, 3).toString());
            txtTenSach.setText(tableModel.getValueAt(row, 4).toString());
            try {
                spNgayMuon.setValue(sdf.parse(tableModel.getValueAt(row, 5).toString()));
                spNgayHenTra.setValue(sdf.parse(tableModel.getValueAt(row, 6).toString()));
            } catch (Exception e) {}
        }
    }

    private void generateMaMuon() {
        // Tạo mã mượn tự động: MT + yyyyMMdd + số ngẫu nhiên
        String prefix = "MT" + new SimpleDateFormat("yyyyMMdd").format(new Date());
        txtMaMuon.setText(prefix + String.format("%03d", (int)(Math.random() * 1000)));
    }

    private void clearFields() {
        generateMaMuon();
        txtMaDocGia.setText("");
        txtTenDocGia.setText("");
        txtMaSach.setText("");
        txtTenSach.setText("");
        spNgayMuon.setValue(new Date());
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        spNgayHenTra.setValue(cal.getTime());
        table.clearSelection();
        txtMaDocGia.requestFocus();
    }
}
package ui;

import dao.MuonTraDAO;
import dao.SachDAO;
import dao.DocGiaDAO;
import dao.NguoiDungDAO;
import model.MuonTra;
import model.Sach;
import model.DocGia;
import model.NguoiDung;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.util.List;
import javax.swing.plaf.FontUIResource;
import java.awt.Font;

public class UserMuonTraPanel extends JPanel {
    private String tenDangNhap;
    private NguoiDung nguoiDung;
    private DocGia docGiaHienTai;
    private JTextField txtMaSach, txtTenSach;
    private JSpinner spNgayMuon, spNgayHenTra;
    private JButton btnSearchSach, btnMuon, btnRefresh;
    private JTable tableSach;
    private DefaultTableModel tableModel;
    private MuonTraDAO muonTraDAO;
    private SachDAO sachDAO;
    private DocGiaDAO docGiaDAO;
    private NguoiDungDAO nguoiDungDAO;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private JTextField txtSearchSach;
    private JButton btnSearchDanhSach, btnRefreshDanhSach;

    // Font
    private Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private Font textFont = new Font("Segoe UI", Font.PLAIN, 14);
    private Font buttonFont = new Font("Segoe UI", Font.BOLD, 13);
    private Font tableFont = new Font("Segoe UI", Font.PLAIN, 13);
    private Font tableHeaderFont = new Font("Segoe UI", Font.BOLD, 14);

    public UserMuonTraPanel(String tenDangNhap) {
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
            if (docGiaHienTai == null) {
                docGiaHienTai = new DocGia();
                docGiaHienTai.setMaDocGia("DG" + System.currentTimeMillis());
                docGiaHienTai.setHoTen(nguoiDung.getHoTen());
                docGiaHienTai.setEmail(nguoiDung.getEmail());
                docGiaHienTai.setSoDienThoai(nguoiDung.getSoDienThoai());
                docGiaDAO.addDocGia(docGiaHienTai);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        initComponents();
        loadDanhSachSach();
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(buttonFont);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // ========== 1. Panel thông tin bạn đọc ==========
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
                "THÔNG TIN BẠN ĐỌC",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15),
                new Color(0, 102, 204)
        ));
        infoPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblHoTen = new JLabel("Họ tên:");
        lblHoTen.setFont(labelFont);
        infoPanel.add(lblHoTen, gbc);

        gbc.gridx = 1;
        JLabel lblHoTenValue = new JLabel(docGiaHienTai != null ? docGiaHienTai.getHoTen() : nguoiDung.getHoTen());
        lblHoTenValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblHoTenValue.setForeground(new Color(0, 102, 204));
        infoPanel.add(lblHoTenValue, gbc);

        gbc.gridx = 2;
        JLabel lblMaThe = new JLabel("Mã thẻ:");
        lblMaThe.setFont(labelFont);
        infoPanel.add(lblMaThe, gbc);

        gbc.gridx = 3;
        JLabel lblMaTheValue = new JLabel(nguoiDung.getMaThe());
        lblMaTheValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblMaTheValue.setForeground(new Color(0, 102, 204));
        infoPanel.add(lblMaTheValue, gbc);

        mainPanel.add(infoPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // ========== 2. Panel mượn sách ==========
        JPanel muonPanel = new JPanel(new GridBagLayout());
        muonPanel.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
                "MƯỢN SÁCH",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15),
                new Color(0, 102, 204)
        ));
        muonPanel.setBackground(Color.WHITE);
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Mã sách
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblMaSach = new JLabel("Mã sách:");
        lblMaSach.setFont(labelFont);
        muonPanel.add(lblMaSach, gbc);

        gbc.gridx = 1;
        txtMaSach = new JTextField(15);
        txtMaSach.setFont(textFont);
        txtMaSach.setPreferredSize(new Dimension(180, 35));
        muonPanel.add(txtMaSach, gbc);

        gbc.gridx = 2;
        btnSearchSach = createButton("Tìm sách", new Color(0, 153, 204));
        btnSearchSach.setPreferredSize(new Dimension(100, 35));
        muonPanel.add(btnSearchSach, gbc);

        gbc.gridx = 3;
        JLabel lblTenSach = new JLabel("Tên sách:");
        lblTenSach.setFont(labelFont);
        muonPanel.add(lblTenSach, gbc);

        gbc.gridx = 4;
        gbc.gridwidth = 2;
        txtTenSach = new JTextField(20);
        txtTenSach.setEditable(false);
        txtTenSach.setBackground(Color.LIGHT_GRAY);
        txtTenSach.setFont(textFont);
        muonPanel.add(txtTenSach, gbc);

        // Ngày mượn
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        JLabel lblNgayMuon = new JLabel("Ngày trả:");
        lblNgayMuon.setFont(labelFont);
        muonPanel.add(lblNgayMuon, gbc);

        gbc.gridx = 1;
        spNgayMuon = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor deMuon = new JSpinner.DateEditor(spNgayMuon, "dd/MM/yyyy");
        spNgayMuon.setEditor(deMuon);
        spNgayMuon.setValue(new Date());
        spNgayMuon.setFont(textFont);
        muonPanel.add(spNgayMuon, gbc);

        gbc.gridx = 2;
        JLabel lblHenTra = new JLabel("Hẹn trả:");
        lblHenTra.setFont(labelFont);
        muonPanel.add(lblHenTra, gbc);

        gbc.gridx = 3;
        spNgayHenTra = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor deHen = new JSpinner.DateEditor(spNgayHenTra, "dd/MM/yyyy");
        spNgayHenTra.setEditor(deHen);
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        spNgayHenTra.setValue(cal.getTime());
        spNgayHenTra.setFont(textFont);
        muonPanel.add(spNgayHenTra, gbc);

        // Button mượn
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 6;
        JPanel buttonMuonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonMuonPanel.setBackground(Color.WHITE);

        btnMuon = createButton("Mượn Sách", new Color(46, 204, 113));
        btnMuon.setPreferredSize(new Dimension(140, 40));
        btnMuon.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnRefresh = createButton("Làm mới", new Color(102, 102, 102));
        btnRefresh.setPreferredSize(new Dimension(120, 40));

        buttonMuonPanel.add(btnMuon);
        buttonMuonPanel.add(btnRefresh);
        muonPanel.add(buttonMuonPanel, gbc);

        mainPanel.add(muonPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // ========== 3. Panel danh sách sách ==========
        JPanel danhSachPanel = new JPanel(new BorderLayout(10, 10));
        danhSachPanel.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
                "DANH SÁCH SÁCH TRONG THƯ VIỆN",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15),
                new Color(0, 102, 204)
        ));
        danhSachPanel.setBackground(Color.WHITE);

        // Thanh tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        searchPanel.setBackground(Color.WHITE);

        JLabel lblSearch = new JLabel("Tìm kiếm:");
        lblSearch.setFont(labelFont);
        searchPanel.add(lblSearch);

        txtSearchSach = new JTextField(20);
        txtSearchSach.setFont(textFont);
        txtSearchSach.setPreferredSize(new Dimension(200, 35));
        searchPanel.add(txtSearchSach);

        btnSearchDanhSach = createButton("Tìm", new Color(0, 153, 204));
        btnSearchDanhSach.setPreferredSize(new Dimension(80, 35));
        searchPanel.add(btnSearchDanhSach);

        btnRefreshDanhSach = createButton("Làm mới", new Color(102, 102, 102));
        btnRefreshDanhSach.setPreferredSize(new Dimension(100, 35));
        searchPanel.add(btnRefreshDanhSach);

        danhSachPanel.add(searchPanel, BorderLayout.NORTH);

        // Table
        // ========== TẠO TABLE ==========
        // ========== TẠO TABLE ==========
        String[] columns = {"Mã sách", "Tên Sách", "Tác Giả", "NXB", "Năm XB", "Số Lượng", "Giá Tiền"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableSach = new JTable(tableModel);
        tableSach.setFont(new Font("Arial", Font.PLAIN, 15));
        tableSach.setRowHeight(38);
        tableSach.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));tableSach.getTableHeader().setBackground(new Color(0, 102, 204));

        // Click vào bảng -> điền mã sách
        tableSach.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tableSach.getSelectedRow();
                if (row >= 0) {
                    txtMaSach.setText(tableModel.getValueAt(row, 0).toString());
                    searchSach();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tableSach);
        scrollPane.setPreferredSize(new Dimension(0, 250));
        danhSachPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(danhSachPanel);

        JScrollPane mainScroll = new JScrollPane(mainPanel);
        mainScroll.setBorder(null);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);

        add(mainScroll, BorderLayout.CENTER);

        // Events
        btnSearchSach.addActionListener(e -> searchSach());
        btnMuon.addActionListener(e -> muonSach());
        btnRefresh.addActionListener(e -> clearFields());
        btnSearchDanhSach.addActionListener(e -> searchDanhSachSach());
        btnRefreshDanhSach.addActionListener(e -> loadDanhSachSach());
        txtMaSach.addActionListener(e -> searchSach());
        txtSearchSach.addActionListener(e -> searchDanhSachSach());
    }

    private void loadDanhSachSach() {
        tableModel.setRowCount(0);
        try {
            List<Sach> list = sachDAO.getAllSach();
            for (Sach s : list) {
                tableModel.addRow(new Object[]{
                        s.getMaSach(),
                        s.getTenSach(),
                        s.getTacGia(),
                        s.getNhaXuatBan(),
                        s.getNamXuatBan(),
                        s.getSoLuong(),
                        String.format("%,.0f", s.getGiaTien()) + " VND"
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Loi tai du lieu: " + e.getMessage());
        }
    }

    private void searchDanhSachSach() {
        String keyword = txtSearchSach.getText().trim();
        if (keyword.isEmpty()) {
            loadDanhSachSach();
            return;
        }

        tableModel.setRowCount(0);
        try {
            List<Sach> list = sachDAO.searchSach(keyword);
            for (Sach s : list) {
                tableModel.addRow(new Object[]{
                        s.getMaSach(),
                        s.getTenSach(),
                        s.getTacGia(),
                        s.getNhaXuatBan(),
                        s.getNamXuatBan(),
                        s.getSoLuong(),
                        String.format("%,.0f", s.getGiaTien()) + " VND"
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Khong tim thay sach nao!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Loi tim kiem: " + e.getMessage());
        }
    }

    private void searchSach() {
        String maSach = txtMaSach.getText().trim();
        if (maSach.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui long nhap ma sach!");
            return;
        }
        try {
            Sach s = sachDAO.getSachByMa(maSach);
            if (s != null) {
                txtTenSach.setText(s.getTenSach());
                String msg = "THONG TIN SACH\n\n";
                msg += "Ma sach: " + s.getMaSach() + "\n";
                msg += "Ten sach: " + s.getTenSach() + "\n";
                msg += "Tac gia: " + s.getTacGia() + "\n";
                msg += "Nha XB: " + s.getNhaXuatBan() + "\n";
                msg += "Nam XB: " + s.getNamXuatBan() + "\n";
                msg += "So luong con: " + s.getSoLuong() + "\n";
                msg += "Gia tien: " + String.format("%,.0f VND", s.getGiaTien());

                if (s.getSoLuong() <= 0) {
                    msg += "\n\nSach nay da het, khong the muon!";
                }
                if (muonTraDAO.isSachDangMuon(maSach)) {
                    msg += "\n\nSach nay dang duoc muon!";
                }
                JOptionPane.showMessageDialog(this, msg, "Thong tin sach", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Khong tim thay sach co ma: " + maSach);
                txtTenSach.setText("");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Loi: " + e.getMessage());
        }
    }

    private void muonSach() {
        String maSach = txtMaSach.getText().trim();

        if (maSach.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui long nhap ma sach can muon!");
            return;
        }

        if (txtTenSach.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ma sach khong ton tai!");
            return;
        }

        try {
            List<MuonTra> listMuon = muonTraDAO.getAllMuonTra();
            int dangMuon = 0;
            for (MuonTra mt : listMuon) {
                if (mt.getMaDocGia().equals(docGiaHienTai.getMaDocGia()) && mt.getTinhTrang().equals("Dang muon")) {
                    dangMuon++;
                }
            }

            if (dangMuon >= 3) {
                JOptionPane.showMessageDialog(this, "Ban da muon toi da 3 cuon sach! Vui long tra truoc khi muon them.");
                return;
            }

            Sach s = sachDAO.getSachByMa(maSach);
            if (s.getSoLuong() <= 0) {
                JOptionPane.showMessageDialog(this, "Sach da het, khong the muon!");
                return;
            }

            if (muonTraDAO.isSachDangMuon(maSach)) {
                JOptionPane.showMessageDialog(this, "Sach nay dang duoc muon!");
                return;
            }

            String maMuon = "MT" + System.currentTimeMillis();

            MuonTra mt = new MuonTra();
            mt.setMaMuon(maMuon);
            mt.setMaDocGia(docGiaHienTai.getMaDocGia());
            mt.setMaSach(maSach);
            mt.setNgayMuon((Date) spNgayMuon.getValue());
            mt.setNgayHenTra((Date) spNgayHenTra.getValue());
            mt.setNgayTra(null);
            mt.setTinhTrang("Dang muon");
            mt.setTienPhat(0);

            if (muonTraDAO.addMuonTra(mt)) {
                s.setSoLuong(s.getSoLuong() - 1);
                sachDAO.updateSach(s);

                String msg = "MUON SACH THANH CONG!\n\n";
                msg += "Ma phieu: " + maMuon + "\n";
                msg += "Ten sach: " + s.getTenSach() + "\n";
                msg += "Ngay muon: " + sdf.format(spNgayMuon.getValue()) + "\n";
                msg += "Hen tra: " + sdf.format(spNgayHenTra.getValue()) + "\n\n";
                msg += "Luu y: Tra sach dung han de tranh bi phat (5.000d/ngay)!";

                JOptionPane.showMessageDialog(this, msg, "Thanh cong", JOptionPane.INFORMATION_MESSAGE);

                loadDanhSachSach();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Muon sach that bai!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Loi: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtMaSach.setText("");
        txtTenSach.setText("");
        spNgayMuon.setValue(new Date());
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        spNgayHenTra.setValue(cal.getTime());
        txtSearchSach.setText("");
        txtMaSach.requestFocus();
    }

    // Thêm method này vào cuối class trước dấu }
    private void setupTableFont() {
        // Set font cho header
        tableSach.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));

        // Set font cho nội dung
        tableSach.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Force render lại
        tableSach.getTableHeader().repaint();
        tableSach.repaint();
    }
}
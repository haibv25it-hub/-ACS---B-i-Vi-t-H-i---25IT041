package ui;

import dao.SachDAO;
import model.Sach;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class QuanLySachPanel extends JPanel {
    private JTextField txtMaSach, txtTenSach, txtTacGia, txtNXB, txtNamXB, txtSoLuong, txtGiaTien, txtSearch;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnRefresh;
    private JTable table;
    private DefaultTableModel tableModel;
    private SachDAO sachDAO;

    // Font chữ chính cho toàn panel
    private Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private Font textFont = new Font("Segoe UI", Font.PLAIN, 14);
    private Font buttonFont = new Font("Segoe UI", Font.BOLD, 13);
    private Font tableFont = new Font("Segoe UI", Font.PLAIN, 13);
    private Font tableHeaderFont = new Font("Segoe UI", Font.BOLD, 14);

    public QuanLySachPanel() {
        sachDAO = new SachDAO();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel nhập liệu với GridBagLayout để linh hoạt hơn
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
                "📖 THÔNG TIN SÁCH",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                new Color(0, 102, 204)
        ));
        inputPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Hàng 0
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblMaSach = new JLabel("Mã sách:");
        lblMaSach.setFont(labelFont);
        inputPanel.add(lblMaSach, gbc);

        gbc.gridx = 1;
        txtMaSach = createTextField();
        inputPanel.add(txtMaSach, gbc);

        gbc.gridx = 2;
        JLabel lblTenSach = new JLabel("Tên sách:");
        lblTenSach.setFont(labelFont);
        inputPanel.add(lblTenSach, gbc);

        gbc.gridx = 3;
        txtTenSach = createTextField();
        inputPanel.add(txtTenSach, gbc);

        // Hàng 1
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblTacGia = new JLabel("Tác giả:");
        lblTacGia.setFont(labelFont);
        inputPanel.add(lblTacGia, gbc);

        gbc.gridx = 1;
        txtTacGia = createTextField();
        inputPanel.add(txtTacGia, gbc);

        gbc.gridx = 2;
        JLabel lblNXB = new JLabel("Nhà xuất bản:");
        lblNXB.setFont(labelFont);
        inputPanel.add(lblNXB, gbc);

        gbc.gridx = 3;
        txtNXB = createTextField();
        inputPanel.add(txtNXB, gbc);

        // Hàng 2
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblNamXB = new JLabel("Năm xuất bản:");
        lblNamXB.setFont(labelFont);
        inputPanel.add(lblNamXB, gbc);

        gbc.gridx = 1;
        txtNamXB = createTextField();
        inputPanel.add(txtNamXB, gbc);

        gbc.gridx = 2;
        JLabel lblSoLuong = new JLabel("Số lượng:");
        lblSoLuong.setFont(labelFont);
        inputPanel.add(lblSoLuong, gbc);

        gbc.gridx = 3;
        txtSoLuong = createTextField();
        inputPanel.add(txtSoLuong, gbc);

        // Hàng 3
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblGiaTien = new JLabel("Giá tiền (VNĐ):");
        lblGiaTien.setFont(labelFont);
        inputPanel.add(lblGiaTien, gbc);

        gbc.gridx = 1;
        txtGiaTien = createTextField();
        inputPanel.add(txtGiaTien, gbc);

        gbc.gridx = 2; gbc.gridy = 4;

        // Panel button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        btnAdd = createButton("➕ Thêm", new Color(0, 153, 204));
        btnUpdate = createButton("✏️ Sửa", new Color(255, 153, 0));
        btnDelete = createButton("🗑️ Xóa", new Color(204, 0, 0));
        btnClear = createButton("🧹 Làm mới", new Color(102, 102, 102));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        searchPanel.setBackground(Color.WHITE);

        JLabel lblSearch = new JLabel("🔍 Tìm kiếm:");
        lblSearch.setFont(labelFont);
        searchPanel.add(lblSearch);

        txtSearch = new JTextField(20);
        txtSearch.setFont(textFont);
        txtSearch.setPreferredSize(new Dimension(200, 35));
        searchPanel.add(txtSearch);

        btnSearch = createButton("Tìm", new Color(0, 153, 204));
        btnRefresh = createButton("🔄 Làm mới", new Color(0, 153, 204));
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        // Panel tổng hợp phía trên
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(Color.WHITE);
        northPanel.add(topPanel, BorderLayout.CENTER);
        northPanel.add(searchPanel, BorderLayout.SOUTH);

        // Table với font chữ lớn hơn
        String[] columns = {"Mã sách", "Tên sách", "Tác giả", "NXB", "Năm XB", "Số lượng", "Giá tiền (VNĐ)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(tableFont);
        table.setRowHeight(35);  // Tăng chiều cao hàng
        table.setIntercellSpacing(new Dimension(10, 5));
        table.setSelectionBackground(new Color(173, 216, 230));
        table.setSelectionForeground(Color.BLACK);

        // Header table
        table.getTableHeader().setFont(tableHeaderFont);
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(100, 40));

        // Căn chỉnh độ rộng cột
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 1),
                "📋 DANH SÁCH SÁCH",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15),
                new Color(0, 102, 204)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Events
        btnAdd.addActionListener(e -> addSach());
        btnUpdate.addActionListener(e -> updateSach());
        btnDelete.addActionListener(e -> deleteSach());
        btnClear.addActionListener(e -> clearFields());
        btnSearch.addActionListener(e -> searchSach());
        btnRefresh.addActionListener(e -> loadData());

        txtSearch.addActionListener(e -> searchSach());

        // Click vào bảng load lên form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRow();
            }
        });
    }

    private JTextField createTextField() {
        JTextField textField = new JTextField();
        textField.setFont(textFont);
        textField.setPreferredSize(new Dimension(180, 35));
        return textField;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(buttonFont);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(110, 38));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadData() {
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
                        String.format("%,.0f", s.getGiaTien())
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chưa có dữ liệu sách!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtMaSach.setText(tableModel.getValueAt(row, 0).toString());
            txtTenSach.setText(tableModel.getValueAt(row, 1).toString());
            txtTacGia.setText(tableModel.getValueAt(row, 2).toString());
            txtNXB.setText(tableModel.getValueAt(row, 3).toString());
            txtNamXB.setText(tableModel.getValueAt(row, 4).toString());
            txtSoLuong.setText(tableModel.getValueAt(row, 5).toString());
            // Xóa dấu phẩy trong giá tiền
            String giaTien = tableModel.getValueAt(row, 6).toString().replace(",", "");
            txtGiaTien.setText(giaTien);
        }
    }

    private void addSach() {
        if (!validateInput()) return;

        Sach s = new Sach();
        s.setMaSach(txtMaSach.getText().trim());
        s.setTenSach(txtTenSach.getText().trim());
        s.setTacGia(txtTacGia.getText().trim());
        s.setNhaXuatBan(txtNXB.getText().trim());

        try {
            s.setNamXuatBan(Integer.parseInt(txtNamXB.getText().trim()));
            s.setSoLuong(Integer.parseInt(txtSoLuong.getText().trim()));
            s.setGiaTien(Double.parseDouble(txtGiaTien.getText().trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Năm XB, số lượng và giá tiền phải là số!");
            return;
        }

        try {
            if (sachDAO.addSach(s)) {
                JOptionPane.showMessageDialog(this, "✅ Thêm sách thành công!");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Thêm sách thất bại!");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                JOptionPane.showMessageDialog(this, "⚠️ Mã sách đã tồn tại!");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Lỗi: " + e.getMessage());
            }
        }
    }

    private void updateSach() {
        if (txtMaSach.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Vui lòng chọn sách cần sửa!");
            return;
        }
        if (!validateInput()) return;

        Sach s = new Sach();
        s.setMaSach(txtMaSach.getText().trim());
        s.setTenSach(txtTenSach.getText().trim());
        s.setTacGia(txtTacGia.getText().trim());
        s.setNhaXuatBan(txtNXB.getText().trim());

        try {
            s.setNamXuatBan(Integer.parseInt(txtNamXB.getText().trim()));
            s.setSoLuong(Integer.parseInt(txtSoLuong.getText().trim()));
            s.setGiaTien(Double.parseDouble(txtGiaTien.getText().trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Năm XB, số lượng và giá tiền phải là số!");
            return;
        }

        try {
            if (sachDAO.updateSach(s)) {
                JOptionPane.showMessageDialog(this, "✅ Cập nhật sách thành công!");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Cập nhật thất bại!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi: " + e.getMessage());
        }
    }

    private void deleteSach() {
        String maSach = txtMaSach.getText().trim();
        if (maSach.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Vui lòng chọn sách cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa sách " + maSach + "?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (sachDAO.deleteSach(maSach)) {
                    JOptionPane.showMessageDialog(this, "✅ Xóa sách thành công!");
                    loadData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Xóa thất bại!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "❌ Lỗi: " + e.getMessage());
            }
        }
    }

    private void searchSach() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }

        tableModel.setRowCount(0);
        try {
            List<Sach> list = sachDAO.searchSach(keyword);
            for (Sach s : list) {
                tableModel.addRow(new Object[]{
                        s.getMaSach(), s.getTenSach(), s.getTacGia(),
                        s.getNhaXuatBan(), s.getNamXuatBan(), s.getSoLuong(),
                        String.format("%,.0f", s.getGiaTien())
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "🔍 Không tìm thấy sách nào!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Lỗi tìm kiếm: " + e.getMessage());
        }
    }

    private boolean validateInput() {
        if (txtMaSach.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Mã sách không được để trống!");
            txtMaSach.requestFocus();
            return false;
        }
        if (txtTenSach.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Tên sách không được để trống!");
            txtTenSach.requestFocus();
            return false;
        }
        if (txtNamXB.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Năm xuất bản không được để trống!");
            txtNamXB.requestFocus();
            return false;
        }
        if (txtSoLuong.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Số lượng không được để trống!");
            txtSoLuong.requestFocus();
            return false;
        }
        return true;
    }

    private void clearFields() {
        txtMaSach.setText("");
        txtTenSach.setText("");
        txtTacGia.setText("");
        txtNXB.setText("");
        txtNamXB.setText("");
        txtSoLuong.setText("");
        txtGiaTien.setText("");
        txtSearch.setText("");
        table.clearSelection();
        txtMaSach.requestFocus();
    }
}
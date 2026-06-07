package ui;

import dao.DocGiaDAO;
import model.DocGia;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;

public class QuanLyDocGiaPanel extends JPanel {
    private JTextField txtMaDocGia, txtHoTen, txtDiaChi, txtSDT, txtEmail, txtSearch;
    private JComboBox<String> cbGioiTinh;
    private JSpinner spNgaySinh;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnRefresh;
    private JTable table;
    private DefaultTableModel tableModel;
    private DocGiaDAO docGiaDAO;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public QuanLyDocGiaPanel() {
        docGiaDAO = new DocGiaDAO();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(new TitledBorder("Thông tin độc giả"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Mã độc giả:"), gbc);
        gbc.gridx = 1;
        txtMaDocGia = new JTextField(15);
        inputPanel.add(txtMaDocGia, gbc);

        gbc.gridx = 2;
        inputPanel.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 3;
        txtHoTen = new JTextField(15);
        inputPanel.add(txtHoTen, gbc);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Ngày sinh:"), gbc);
        gbc.gridx = 1;
        spNgaySinh = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor de = new JSpinner.DateEditor(spNgaySinh, "dd/MM/yyyy");
        spNgaySinh.setEditor(de);
        inputPanel.add(spNgaySinh, gbc);

        gbc.gridx = 2;
        inputPanel.add(new JLabel("Giới tính:"), gbc);
        gbc.gridx = 3;
        cbGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});
        inputPanel.add(cbGioiTinh, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Địa chỉ:"), gbc);
        gbc.gridx = 1;
        txtDiaChi = new JTextField(15);
        inputPanel.add(txtDiaChi, gbc);

        gbc.gridx = 2;
        inputPanel.add(new JLabel("Số điện thoại:"), gbc);
        gbc.gridx = 3;
        txtSDT = new JTextField(15);
        inputPanel.add(txtSDT, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(15);
        inputPanel.add(txtEmail, gbc);

        // Panel button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnAdd = createButton("Thêm", new Color(0, 153, 204));
        btnUpdate = createButton("Sửa", new Color(255, 153, 0));
        btnDelete = createButton("Xóa", new Color(204, 0, 0));
        btnClear = createButton("Làm mới", new Color(102, 102, 102));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Tìm kiếm:"));
        txtSearch = new JTextField(20);
        searchPanel.add(txtSearch);
        btnSearch = createButton("Tìm", new Color(0, 153, 204));
        btnRefresh = createButton("Làm mới", new Color(102, 102, 102));
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        // Table
        String[] columns = {"Mã độc giả", "Họ tên", "Ngày sinh", "Giới tính", "Địa chỉ", "SĐT", "Email"};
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
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRow();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new TitledBorder("Danh sách độc giả"));

        // Add components
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(topPanel, BorderLayout.CENTER);
        northPanel.add(searchPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Events
        btnAdd.addActionListener(e -> addDocGia());
        btnUpdate.addActionListener(e -> updateDocGia());
        btnDelete.addActionListener(e -> deleteDocGia());
        btnClear.addActionListener(e -> clearFields());
        btnSearch.addActionListener(e -> searchDocGia());
        btnRefresh.addActionListener(e -> loadData());
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(80, 30));
        return btn;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<DocGia> list = docGiaDAO.getAllDocGia();
            for (DocGia dg : list) {
                tableModel.addRow(new Object[]{
                        dg.getMaDocGia(), dg.getHoTen(),
                        sdf.format(dg.getNgaySinh()), dg.getGioiTinh(),
                        dg.getDiaChi(), dg.getSoDienThoai(), dg.getEmail()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
        }
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtMaDocGia.setText(tableModel.getValueAt(row, 0).toString());
            txtHoTen.setText(tableModel.getValueAt(row, 1).toString());
            try {
                spNgaySinh.setValue(sdf.parse(tableModel.getValueAt(row, 2).toString()));
            } catch (Exception e) {}
            cbGioiTinh.setSelectedItem(tableModel.getValueAt(row, 3).toString());
            txtDiaChi.setText(tableModel.getValueAt(row, 4).toString());
            txtSDT.setText(tableModel.getValueAt(row, 5).toString());
            txtEmail.setText(tableModel.getValueAt(row, 6).toString());
        }
    }

    private void addDocGia() {
        if (!validateInput()) return;

        DocGia dg = new DocGia();
        dg.setMaDocGia(txtMaDocGia.getText().trim());
        dg.setHoTen(txtHoTen.getText().trim());
        dg.setNgaySinh((java.util.Date) spNgaySinh.getValue());
        dg.setGioiTinh(cbGioiTinh.getSelectedItem().toString());
        dg.setDiaChi(txtDiaChi.getText().trim());
        dg.setSoDienThoai(txtSDT.getText().trim());
        dg.setEmail(txtEmail.getText().trim());

        try {
            if (docGiaDAO.addDocGia(dg)) {
                JOptionPane.showMessageDialog(this, "Thêm độc giả thành công!");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại!");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                JOptionPane.showMessageDialog(this, "Mã độc giả đã tồn tại!");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
        }
    }

    private void updateDocGia() {
        if (txtMaDocGia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn độc giả cần sửa!");
            return;
        }
        if (!validateInput()) return;

        DocGia dg = new DocGia();
        dg.setMaDocGia(txtMaDocGia.getText().trim());
        dg.setHoTen(txtHoTen.getText().trim());
        dg.setNgaySinh((java.util.Date) spNgaySinh.getValue());
        dg.setGioiTinh(cbGioiTinh.getSelectedItem().toString());
        dg.setDiaChi(txtDiaChi.getText().trim());
        dg.setSoDienThoai(txtSDT.getText().trim());
        dg.setEmail(txtEmail.getText().trim());

        try {
            if (docGiaDAO.updateDocGia(dg)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void deleteDocGia() {
        String maDocGia = txtMaDocGia.getText().trim();
        if (maDocGia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn độc giả cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa độc giả " + maDocGia + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (docGiaDAO.deleteDocGia(maDocGia)) {
                    JOptionPane.showMessageDialog(this, "Xóa thành công!");
                    loadData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
        }
    }

    private void searchDocGia() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }

        tableModel.setRowCount(0);
        try {
            List<DocGia> list = docGiaDAO.searchDocGia(keyword);
            for (DocGia dg : list) {
                tableModel.addRow(new Object[]{
                        dg.getMaDocGia(), dg.getHoTen(),
                        sdf.format(dg.getNgaySinh()), dg.getGioiTinh(),
                        dg.getDiaChi(), dg.getSoDienThoai(), dg.getEmail()
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy độc giả nào!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tìm kiếm: " + e.getMessage());
        }
    }

    private boolean validateInput() {
        if (txtMaDocGia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã độc giả không được để trống!");
            return false;
        }
        if (txtHoTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Họ tên không được để trống!");
            return false;
        }
        if (txtSDT.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống!");
            return false;
        }
        return true;
    }

    private void clearFields() {
        txtMaDocGia.setText("");
        txtHoTen.setText("");
        spNgaySinh.setValue(new java.util.Date());
        cbGioiTinh.setSelectedIndex(0);
        txtDiaChi.setText("");
        txtSDT.setText("");
        txtEmail.setText("");
        txtSearch.setText("");
        table.clearSelection();
        txtMaDocGia.requestFocus();
    }
}
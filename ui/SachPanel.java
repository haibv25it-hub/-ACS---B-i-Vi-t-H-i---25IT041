package ui;

import dao.SachDAO;
import model.Sach;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class SachPanel extends JPanel {
    private JTextField txtMaSach, txtTenSach, txtTacGia, txtNxb, txtNamXB, txtSoLuong, txtSearch;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnRefresh;
    private JTable table;
    private DefaultTableModel tableModel;
    private SachDAO sachDAO;

    public SachPanel() {
        sachDAO = new SachDAO();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        inputPanel.setBorder(new TitledBorder("Thông tin sách"));

        inputPanel.add(new JLabel("Mã sách:"));
        txtMaSach = new JTextField();
        inputPanel.add(txtMaSach);

        inputPanel.add(new JLabel("Tên sách:"));
        txtTenSach = new JTextField();
        inputPanel.add(txtTenSach);

        inputPanel.add(new JLabel("Tác giả:"));
        txtTacGia = new JTextField();
        inputPanel.add(txtTacGia);

        inputPanel.add(new JLabel("Nhà XB:"));
        txtNxb = new JTextField();
        inputPanel.add(txtNxb);

        inputPanel.add(new JLabel("Năm XB:"));
        txtNamXB = new JTextField();
        inputPanel.add(txtNamXB);

        inputPanel.add(new JLabel("Số lượng:"));
        txtSoLuong = new JTextField();
        inputPanel.add(txtSoLuong);

        // Panel button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Sửa");
        btnDelete = new JButton("Xóa");
        btnClear = new JButton("Làm mới");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Tìm kiếm:"));
        txtSearch = new JTextField(15);
        btnSearch = new JButton("Tìm");
        btnRefresh = new JButton("Làm mới");
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        // Table
        String[] columns = {"Mã sách", "Tên sách", "Tác giả", "NXB", "Năm XB", "Số lượng"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Layout tổng thể
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(topPanel, BorderLayout.CENTER);
        northPanel.add(searchPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Xử lý sự kiện
        btnAdd.addActionListener(e -> addSach());
        btnUpdate.addActionListener(e -> updateSach());
        btnDelete.addActionListener(e -> deleteSach());
        btnClear.addActionListener(e -> clearFields());
        btnSearch.addActionListener(e -> searchSach());
        btnRefresh.addActionListener(e -> loadData());

        // Click vào bảng load lên form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRow();
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<Sach> list = sachDAO.getAllSach();
            for (Sach s : list) {
                // ✅ SỬA: dùng getMaSach() thay vì getSach()
                tableModel.addRow(new Object[]{
                        s.getMaSach(),
                        s.getTenSach(),
                        s.getTacGia(),
                        s.getNhaXuatBan(),
                        s.getNamXuatBan(),
                        s.getSoLuong()
                });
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
            txtNxb.setText(tableModel.getValueAt(row, 3).toString());
            txtNamXB.setText(tableModel.getValueAt(row, 4).toString());
            txtSoLuong.setText(tableModel.getValueAt(row, 5).toString());
        }
    }

    private void addSach() {
        if (txtMaSach.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sách!");
            return;
        }

        Sach s = new Sach();
        s.setMaSach(txtMaSach.getText().trim());
        s.setTenSach(txtTenSach.getText().trim());
        s.setTacGia(txtTacGia.getText().trim());
        s.setNhaXuatBan(txtNxb.getText().trim());

        try {
            s.setNamXuatBan(Integer.parseInt(txtNamXB.getText().trim()));
            s.setSoLuong(Integer.parseInt(txtSoLuong.getText().trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Năm XB và số lượng phải là số!");
            return;
        }

        try {
            if (sachDAO.addSach(s)) {
                JOptionPane.showMessageDialog(this, "Thêm sách thành công!");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm sách thất bại!");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                JOptionPane.showMessageDialog(this, "Mã sách đã tồn tại!");
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            }
            e.printStackTrace();
        }
    }

    private void updateSach() {
        // Tương tự addSach nhưng gọi update
        if (txtMaSach.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sách cần sửa!");
            return;
        }
        // Code cập nhật tương tự...
    }

    private void deleteSach() {
        // Xóa sách
    }

    private void searchSach() {
        // Tìm kiếm sách
    }

    private void clearFields() {
        txtMaSach.setText("");
        txtTenSach.setText("");
        txtTacGia.setText("");
        txtNxb.setText("");
        txtNamXB.setText("");
        txtSoLuong.setText("");
        txtSearch.setText("");
        table.clearSelection();
        txtMaSach.requestFocus();
    }
}

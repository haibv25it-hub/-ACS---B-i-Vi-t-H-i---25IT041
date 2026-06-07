package ui;

import dao.SachDAO;
import model.Sach;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class UserDanhSachSachPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private SachDAO sachDAO;
    private JTextField txtSearch;
    private JButton btnSearch, btnRefresh;

    public UserDanhSachSachPanel() {
        sachDAO = new SachDAO();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        searchPanel.setBackground(Color.WHITE);

        JLabel lblSearch = new JLabel("Tìm Kiếm:");
        lblSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchPanel.add(lblSearch);

        txtSearch = new JTextField(20);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setPreferredSize(new Dimension(200, 30));
        searchPanel.add(txtSearch);

        btnSearch = new JButton("Tìm");
        btnSearch.setBackground(new Color(0, 153, 204));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnSearch.setPreferredSize(new Dimension(80, 30));
        searchPanel.add(btnSearch);

        btnRefresh = new JButton("Làm mới");
        btnRefresh.setBackground(new Color(102, 102, 102));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnRefresh.setPreferredSize(new Dimension(90, 30));
        searchPanel.add(btnRefresh);

        // Table
        String[] columns = {"Mã sách", "Tên sách", "Tác giả", "Nhà xuất bản", "Năm XB", "Số lượng", "Giá tiền"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new TitledBorder("Danh sách sách trong thư viện"));
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Panel thống kê nhanh
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBackground(new Color(240, 248, 255));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel lblInfo = new JLabel("Ghi chu: Nhấn vào cột để sắp xếp | Tìm kiếm theo mã sách, tên sách hoặc tác giả");
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfo.setForeground(Color.GRAY);
        infoPanel.add(lblInfo);

        // Layout
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(searchPanel, BorderLayout.CENTER);
        northPanel.add(infoPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Events
        btnSearch.addActionListener(e -> searchSach());
        btnRefresh.addActionListener(e -> loadData());
        txtSearch.addActionListener(e -> searchSach());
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
                        String.format("%,.0f VND", s.getGiaTien())
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chưa có dữ liệu sách!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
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
                        s.getMaSach(),
                        s.getTenSach(),
                        s.getTacGia(),
                        s.getNhaXuatBan(),
                        s.getNamXuatBan(),
                        s.getSoLuong(),
                        String.format("%,.0f VND", s.getGiaTien())
                });
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Khong tim thay sach nao!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Loi tim kiem: " + e.getMessage());
        }
    }
}

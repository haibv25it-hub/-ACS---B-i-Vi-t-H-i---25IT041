package ui;

import dao.NguoiDungDAO;
import model.NguoiDung;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.text.SimpleDateFormat;

public class UserTheThuVienPanel extends JPanel {
    private String tenDangNhap;
    private NguoiDung nguoiDung;
    private NguoiDungDAO nguoiDungDAO;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public UserTheThuVienPanel(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
        nguoiDungDAO = new NguoiDungDAO();
        try {
            nguoiDung = nguoiDungDAO.getNguoiDungByTen(tenDangNhap);
        } catch (Exception e) {
            e.printStackTrace();
        }
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(240, 248, 255));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel thẻ thư viện (giống thẻ sinh viên)
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 3),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        cardPanel.setPreferredSize(new Dimension(500, 300));

        // Header thẻ
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblTitle = new JLabel("THẺ THƯ VIỆN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        // Nội dung thẻ
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font valueFont = new Font("Segoe UI", Font.PLAIN, 14);

        // Mã thẻ (nổi bật)
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblMaThe = new JLabel("Mã thẻ:");
        lblMaThe.setFont(labelFont);
        contentPanel.add(lblMaThe, gbc);

        gbc.gridx = 1;
        JLabel lblMaTheValue = new JLabel(nguoiDung.getMaThe());
        lblMaTheValue.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblMaTheValue.setForeground(new Color(0, 102, 204));
        contentPanel.add(lblMaTheValue, gbc);

        // Họ tên
        gbc.gridx = 0; gbc.gridy = 1;
        contentPanel.add(new JLabel("Họ và tên:"), gbc);
        gbc.gridx = 1;
        JLabel lblHoTen = new JLabel(nguoiDung.getHoTen());
        lblHoTen.setFont(valueFont);
        contentPanel.add(lblHoTen, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        contentPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        JLabel lblEmail = new JLabel(nguoiDung.getEmail() != null ? nguoiDung.getEmail() : "Chưa cập nhật");
        lblEmail.setFont(valueFont);
        contentPanel.add(lblEmail, gbc);

        // Số điện thoại
        gbc.gridx = 0; gbc.gridy = 3;
        contentPanel.add(new JLabel("Số điện thoại:"), gbc);
        gbc.gridx = 1;
        JLabel lblSDT = new JLabel(nguoiDung.getSoDienThoai() != null ? nguoiDung.getSoDienThoai() : "Chưa cập nhật");
        lblSDT.setFont(valueFont);
        contentPanel.add(lblSDT, gbc);

        // Ngày đăng ký
        gbc.gridx = 0; gbc.gridy = 4;
        contentPanel.add(new JLabel("Ngày đăng ký:"), gbc);
        gbc.gridx = 1;
        String ngayDangKy = nguoiDung.getNgayDangKy() != null ? sdf.format(nguoiDung.getNgayDangKy()) : "Chưa cập nhật";
        JLabel lblNgayDK = new JLabel(ngayDangKy);
        lblNgayDK.setFont(valueFont);
        contentPanel.add(lblNgayDK, gbc);

        // Hạn sử dụng
        gbc.gridx = 0; gbc.gridy = 5;
        contentPanel.add(new JLabel("Hạn sử dụng:"), gbc);
        gbc.gridx = 1;
        String hanSuDung = nguoiDung.getHanSuDung() != null ? sdf.format(nguoiDung.getHanSuDung()) : "Chưa cập nhật";
        JLabel lblHan = new JLabel(hanSuDung);
        lblHan.setFont(valueFont);
        contentPanel.add(lblHan, gbc);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(Color.WHITE);
        JLabel lblFooter = new JLabel("📞 Liên hệ: 1900xxxx | 📧 hotro@thuvien.com");
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFooter.setForeground(Color.GRAY);
        footerPanel.add(lblFooter);

        cardPanel.add(headerPanel, BorderLayout.NORTH);
        cardPanel.add(contentPanel, BorderLayout.CENTER);
        cardPanel.add(footerPanel, BorderLayout.SOUTH);

        // Panel bổ sung
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(new TitledBorder("📌 Thông tin"));
        JTextArea txtInfo = new JTextArea();
        txtInfo.setText(
                "• Thẻ thư viện có giá trị trong 2 năm kể từ ngày đăng ký.\n" +
                        "• Khi mượn sách, vui lòng xuất trình thẻ thư viện.\n" +
                        "• Mỗi lần được mượn tối đa 3 cuốn sách.\n" +
                        "• Thời gian mượn tối đa 14 ngày.\n" +
                        "• Phí phạt trả muộn: 5.000đ/ngày/cuốn.\n" +
                        "• Nếu mất thẻ, vui lòng báo ngay cho thủ thư để cấp lại."
        );
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtInfo.setBackground(new Color(255, 255, 225));
        txtInfo.setEditable(false);
        infoPanel.add(new JScrollPane(txtInfo), BorderLayout.CENTER);

        // Layout
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.insets = new Insets(10, 10, 10, 10);

        gbcMain.gridx = 0; gbcMain.gridy = 0;
        centerPanel.add(cardPanel, gbcMain);
        gbcMain.gridy = 1;
        centerPanel.add(infoPanel, gbcMain);

        add(centerPanel, BorderLayout.CENTER);

        // Button làm mới
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRefresh = new JButton("🔄 Làm mới");
        btnRefresh.addActionListener(e -> refreshData());
        buttonPanel.add(btnRefresh);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void refreshData() {
        try {
            nguoiDung = nguoiDungDAO.getNguoiDungByTen(tenDangNhap);
            JOptionPane.showMessageDialog(this, "Đã cập nhật thông tin!");
            ((JPanel)getComponent(0)).removeAll();
            initComponents();
            revalidate();
            repaint();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }
}

package ui;

import connect.MySQLConnection;
import dao.NguoiDungDAO;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.regex.Pattern;

public class RegisterFrame extends JFrame {
    private JTextField txtTenDangNhap, txtHoTen, txtEmail, txtSoDienThoai;
    private JPasswordField txtMatKhau, txtXacNhanMatKhau;
    private JButton btnRegister, btnClear, btnBack;
    private NguoiDungDAO nguoiDungDAO;

    public RegisterFrame() {
        System.setProperty("sun.java2d.uiScale", "1.0");
        System.setProperty("awt.useSystemAAFontSettings", "on");

        nguoiDungDAO = new NguoiDungDAO();

        setTitle("Đăng ký tài khoản - Hệ thống Quản lý Thư viện");
        setSize(500, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 500, 70);
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("ĐĂNG KÝ TÀI KHOẢN MỚI", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        JLabel lblSub = new JLabel("Vui lòng điền đầy đủ thông tin bên dưới", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 11));
        lblSub.setForeground(Color.LIGHT_GRAY);
        headerPanel.add(lblSub, BorderLayout.SOUTH);

        add(headerPanel);

        // Tên đăng nhập
        JLabel lblTenDangNhap = new JLabel("Tên đăng nhập:");
        lblTenDangNhap.setFont(new Font("Arial", Font.BOLD, 13));
        lblTenDangNhap.setBounds(40, 90, 110, 25);
        add(lblTenDangNhap);

        txtTenDangNhap = new JTextField();
        txtTenDangNhap.setFont(new Font("Arial", Font.PLAIN, 13));
        txtTenDangNhap.setBounds(160, 90, 250, 30);
        add(txtTenDangNhap);

        JLabel lblReq1 = new JLabel("(*)");
        lblReq1.setForeground(Color.RED);
        lblReq1.setFont(new Font("Arial", Font.BOLD, 12));
        lblReq1.setBounds(420, 92, 30, 20);
        add(lblReq1);

        // Họ tên
        JLabel lblHoTen = new JLabel("Họ và tên:");
        lblHoTen.setFont(new Font("Arial", Font.BOLD, 13));
        lblHoTen.setBounds(40, 135, 110, 25);
        add(lblHoTen);

        txtHoTen = new JTextField();
        txtHoTen.setFont(new Font("Arial", Font.PLAIN, 13));
        txtHoTen.setBounds(160, 135, 250, 30);
        add(txtHoTen);

        JLabel lblReq2 = new JLabel("(*)");
        lblReq2.setForeground(Color.RED);
        lblReq2.setFont(new Font("Arial", Font.BOLD, 12));
        lblReq2.setBounds(420, 137, 30, 20);
        add(lblReq2);

        // Mật khẩu
        JLabel lblMatKhau = new JLabel("Mật khẩu:");
        lblMatKhau.setFont(new Font("Arial", Font.BOLD, 13));
        lblMatKhau.setBounds(40, 180, 110, 25);
        add(lblMatKhau);

        txtMatKhau = new JPasswordField();
        txtMatKhau.setFont(new Font("Arial", Font.PLAIN, 13));
        txtMatKhau.setBounds(160, 180, 250, 30);
        add(txtMatKhau);

        JLabel lblReq3 = new JLabel("(*)");
        lblReq3.setForeground(Color.RED);
        lblReq3.setFont(new Font("Arial", Font.BOLD, 12));
        lblReq3.setBounds(420, 182, 30, 20);
        add(lblReq3);

        // Xác nhận mật khẩu
        JLabel lblXacNhan = new JLabel("Xác nhận mật khẩu:");
        lblXacNhan.setFont(new Font("Arial", Font.BOLD, 13));
        lblXacNhan.setBounds(40, 225, 120, 25);
        add(lblXacNhan);

        txtXacNhanMatKhau = new JPasswordField();
        txtXacNhanMatKhau.setFont(new Font("Arial", Font.PLAIN, 13));
        txtXacNhanMatKhau.setBounds(160, 225, 250, 30);
        add(txtXacNhanMatKhau);

        JLabel lblReq4 = new JLabel("(*)");
        lblReq4.setForeground(Color.RED);
        lblReq4.setFont(new Font("Arial", Font.BOLD, 12));
        lblReq4.setBounds(420, 227, 30, 20);
        add(lblReq4);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.BOLD, 13));
        lblEmail.setBounds(40, 270, 110, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        txtEmail.setBounds(160, 270, 250, 30);
        add(txtEmail);

        JLabel lblNote1 = new JLabel("(tùy chọn)");
        lblNote1.setFont(new Font("Arial", Font.ITALIC, 10));
        lblNote1.setForeground(Color.GRAY);
        lblNote1.setBounds(420, 273, 70, 20);
        add(lblNote1);

        // Số điện thoại
        JLabel lblSoDienThoai = new JLabel("Số điện thoại:");
        lblSoDienThoai.setFont(new Font("Arial", Font.BOLD, 13));
        lblSoDienThoai.setBounds(40, 315, 110, 25);
        add(lblSoDienThoai);

        txtSoDienThoai = new JTextField();
        txtSoDienThoai.setFont(new Font("Arial", Font.PLAIN, 13));
        txtSoDienThoai.setBounds(160, 315, 250, 30);
        add(txtSoDienThoai);

        JLabel lblNote2 = new JLabel("(tùy chọn)");
        lblNote2.setFont(new Font("Arial", Font.ITALIC, 10));
        lblNote2.setForeground(Color.GRAY);
        lblNote2.setBounds(420, 318, 70, 20);
        add(lblNote2);

        // Ghi chú
        JLabel lblNote = new JLabel("(*) Các trường bắt buộc");
        lblNote.setFont(new Font("Arial", Font.ITALIC, 11));
        lblNote.setForeground(Color.RED);
        lblNote.setBounds(160, 360, 200, 20);
        add(lblNote);

        // Button Panel
        btnRegister = new JButton("Đăng ký");
        btnRegister.setBackground(new Color(0, 153, 204));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Arial", Font.BOLD, 15));
        btnRegister.setFocusPainted(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegister.setBounds(70, 400, 110, 38);
        add(btnRegister);

        btnClear = new JButton("Làm mới");
        btnClear.setBackground(new Color(102, 102, 102));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);
        btnClear.setBorderPainted(false);
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClear.setFont(new Font("Arial", Font.BOLD, 15));
        btnClear.setBounds(195, 400, 110, 38);
        add(btnClear);

        btnBack = new JButton("Quay lại");
        btnBack.setBackground(new Color(230, 100, 0));
        btnBack.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);
        btnRegister.setBorder(BorderFactory.createRaisedBevelBorder());
        btnBack.setFont(new Font("Arial", Font.BOLD, 15));
        btnBack.setBounds(320, 400, 110, 38);
        add(btnBack);

        // Events
        btnRegister.addActionListener(e -> register());
        btnClear.addActionListener(e -> clearFields());
        btnBack.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void register() {
        String tenDangNhap = txtTenDangNhap.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String matKhau = new String(txtMatKhau.getPassword()).trim();
        String xacNhan = new String(txtXacNhanMatKhau.getPassword()).trim();
        String email = txtEmail.getText().trim();
        String soDienThoai = txtSoDienThoai.getText().trim();

        // Validate
        if (tenDangNhap.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập không được để trống!");
            txtTenDangNhap.requestFocus();
            return;
        }

        if (tenDangNhap.length() < 3) {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập phải có ít nhất 3 ký tự!");
            txtTenDangNhap.requestFocus();
            return;
        }

        if (hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Họ và tên không được để trống!");
            txtHoTen.requestFocus();
            return;
        }

        if (matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mật khẩu không được để trống!");
            txtMatKhau.requestFocus();
            return;
        }

        if (matKhau.length() < 4) {
            JOptionPane.showMessageDialog(this, "Mật khẩu phải có ít nhất 4 ký tự!");
            txtMatKhau.requestFocus();
            return;
        }

        if (!matKhau.equals(xacNhan)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu xác nhận không khớp!");
            txtXacNhanMatKhau.requestFocus();
            return;
        }

        if (!email.isEmpty() && !isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Email không hợp lệ!");
            txtEmail.requestFocus();
            return;
        }

        if (!soDienThoai.isEmpty() && !isValidPhone(soDienThoai)) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không hợp lệ! (10-11 số)");
            txtSoDienThoai.requestFocus();
            return;
        }

        btnRegister.setEnabled(false);
        btnRegister.setText("Đang xử lý...");

        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            private String maThe = "";

            @Override
            protected Boolean doInBackground() {
                try {
                    String sql = "INSERT INTO NguoiDung (TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, VaiTro, NgayTao) VALUES (?, ?, ?, ?, ?, 'user', NOW())";

                    try (Connection conn = MySQLConnection.getConnection();
                         PreparedStatement ps = conn.prepareStatement(sql)) {

                        ps.setString(1, tenDangNhap);
                        ps.setString(2, matKhau);
                        ps.setString(3, hoTen);
                        ps.setString(4, email.isEmpty() ? null : email);
                        ps.setString(5, soDienThoai.isEmpty() ? null : soDienThoai);

                        int result = ps.executeUpdate();

                        if (result > 0) {
                            maThe = nguoiDungDAO.generateMaThe();
                            String sqlUpdate = "UPDATE NguoiDung SET MaThe=?, NgayDangKy=CURDATE(), HanSuDung=DATE_ADD(CURDATE(), INTERVAL 2 YEAR) WHERE TenDangNhap=?";
                            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {
                                psUpdate.setString(1, maThe);
                                psUpdate.setString(2, tenDangNhap);
                                psUpdate.executeUpdate();
                            }
                            return true;
                        }
                    }
                } catch (SQLException e) {
                    if (e.getMessage().contains("Duplicate entry")) {
                        SwingUtilities.invokeLater(() -> {
                            JOptionPane.showMessageDialog(RegisterFrame.this, "Tên đăng nhập đã tồn tại!");
                            txtTenDangNhap.requestFocus();
                        });
                    }
                }
                return false;
            }

            @Override
            protected void done() {
                btnRegister.setEnabled(true);
                btnRegister.setText("Đăng ký");

                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(RegisterFrame.this,
                                "ĐĂNG KÝ THÀNH CÔNG!\n\nTên đăng nhập: " + tenDangNhap +
                                        "\nMã thẻ: " + maThe + "\nHạn sử dụng: 2 năm\n\nVui lòng đăng nhập!",
                                "Thành công", JOptionPane.INFORMATION_MESSAGE);
                        new LoginFrame().setVisible(true);
                        dispose();
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(RegisterFrame.this, "Lỗi: " + e.getMessage());
                }
            }
        };
        worker.execute();
    }

    private boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.matches(regex, email);
    }

    private boolean isValidPhone(String phone) {
        String regex = "^[0-9]{10,11}$";
        return Pattern.matches(regex, phone);
    }

    private void clearFields() {
        txtTenDangNhap.setText("");
        txtHoTen.setText("");
        txtMatKhau.setText("");
        txtXacNhanMatKhau.setText("");
        txtEmail.setText("");
        txtSoDienThoai.setText("");
        txtTenDangNhap.requestFocus();
    }
}
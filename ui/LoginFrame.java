package ui;

import connect.MySQLConnection;
import dao.NguoiDungDAO;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnRegister, btnExit;

    public LoginFrame() {
        System.setProperty("sun.java2d.uiScale", "1.0");
        System.setProperty("awt.useSystemAAFontSettings", "on");

        setTitle("Đăng nhập - Hệ thống Quản lý Thư viện");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 248, 255));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 86, 179));
        headerPanel.setPreferredSize(new Dimension(450, 90));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ THƯ VIỆN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        JLabel lblSub = new JLabel("Đăng nhập để tiếp tục", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(220, 220, 220));
        headerPanel.add(lblSub, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel(null);
        centerPanel.setBackground(new Color(240, 248, 255));

        // Tên đăng nhập
        JLabel lblUser = new JLabel("Tên đăng nhập:");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUser.setBounds(50, 40, 120, 30);
        centerPanel.add(lblUser);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.setBounds(180, 40, 200, 35);
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        centerPanel.add(txtUsername);

        // Mật khẩu
        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPass.setBounds(50, 95, 120, 30);
        centerPanel.add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBounds(180, 95, 200, 35);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        centerPanel.add(txtPassword);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBounds(0, 170, 450, 60);
        buttonPanel.setBackground(new Color(240, 248, 255));

        btnLogin = createButton("ĐĂNG NHẬP", new Color(0, 153, 204), new Color(0, 119, 179));
        btnRegister = createButton("ĐĂNG KÝ", new Color(46, 204, 113), new Color(39, 174, 96));
        btnExit = createButton("THOÁT", new Color(231, 76, 60), new Color(192, 57, 43));

        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegister);
        buttonPanel.add(btnExit);

        centerPanel.add(buttonPanel);
        add(centerPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 248, 255));
        footerPanel.setPreferredSize(new Dimension(450, 35));

        JLabel lblFooter = new JLabel("© 2026 - Hệ thống quản lý thư viện", SwingConstants.CENTER);
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFooter.setForeground(Color.GRAY);
        footerPanel.add(lblFooter);

        add(footerPanel, BorderLayout.SOUTH);

        // Events
        btnLogin.addActionListener(e -> login());
        btnRegister.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });
        btnExit.addActionListener(e -> System.exit(0));
    }

    private JButton createButton(String text, Color bgColor, Color hoverColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(110, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hiệu ứng hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên đăng nhập!");
            txtUsername.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu!");
            txtPassword.requestFocus();
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("ĐANG XỬ LÝ...");

        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            private String vaiTro = "";
            private String hoTen = "";

            @Override
            protected Boolean doInBackground() {
                try {
                    String sql = "SELECT * FROM NguoiDung WHERE TenDangNhap=? AND MatKhau=?";
                    try (Connection conn = MySQLConnection.getConnection();
                         PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, username);
                        ps.setString(2, password);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            vaiTro = rs.getString("VaiTro");
                            hoTen = rs.getString("HoTen");
                            return true;
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                return false;
            }

            @Override
            protected void done() {
                btnLogin.setEnabled(true);
                btnLogin.setText("ĐĂNG NHẬP");

                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(LoginFrame.this,
                                "Đăng nhập thành công!\nChào mừng " + hoTen,
                                "Thành công", JOptionPane.INFORMATION_MESSAGE);

                        if (vaiTro.equals("admin") || vaiTro.equals("nhanvien")) {
                            new MainFrame(vaiTro, username).setVisible(true);
                        } else {
                            new UserFrame(username).setVisible(true);
                        }
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(LoginFrame.this,
                                "Sai tên đăng nhập hoặc mật khẩu!",
                                "Lỗi", JOptionPane.ERROR_MESSAGE);
                        txtPassword.setText("");
                        txtPassword.requestFocus();
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(LoginFrame.this,
                            "Lỗi kết nối: " + e.getMessage(),
                            "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
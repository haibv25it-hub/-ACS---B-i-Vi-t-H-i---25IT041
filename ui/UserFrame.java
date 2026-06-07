package ui;

import dao.NguoiDungDAO;
import model.NguoiDung;
import javax.swing.*;
import java.awt.*;

public class UserFrame extends JFrame {
    private String tenDangNhap;
    private NguoiDung nguoiDung;
    private JTabbedPane tabbedPane;
    private NguoiDungDAO nguoiDungDAO;

    public UserFrame(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
        nguoiDungDAO = new NguoiDungDAO();

        try {
            nguoiDung = nguoiDungDAO.getNguoiDungByTen(tenDangNhap);
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Thư viện điện tử - Xin chào: " + (nguoiDung != null ? nguoiDung.getHoTen() : tenDangNhap));
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        // Menu Bar (giống Admin)
        JMenuBar menuBar = new JMenuBar();
        menuBar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JMenu menuHeThong = new JMenu("Hệ thống");
        menuHeThong.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JMenuItem menuDoiMatKhau = new JMenuItem("Đổi mật khẩu");
        menuDoiMatKhau.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuDoiMatKhau.addActionListener(e -> changePassword());

        JMenuItem menuLogout = new JMenuItem("Đăng xuất");
        menuLogout.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuLogout.addActionListener(e -> logout());

        JMenuItem menuExit = new JMenuItem("Thoát");
        menuExit.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuExit.addActionListener(e -> System.exit(0));

        menuHeThong.add(menuDoiMatKhau);
        menuHeThong.addSeparator();
        menuHeThong.add(menuLogout);
        menuHeThong.addSeparator();
        menuHeThong.add(menuExit);
        menuBar.add(menuHeThong);

        JMenu menuHelp = new JMenu("Trợ giúp");
        menuHelp.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JMenuItem menuAbout = new JMenuItem("Giới thiệu");
        menuAbout.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuAbout.addActionListener(e -> showHelp());
        menuHelp.add(menuAbout);
        menuBar.add(menuHelp);

        setJMenuBar(menuBar);

        // Tabbed Pane (giống Admin)
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 16));

        tabbedPane.addTab("📚 Thẻ thư viện", new UserTheThuVienPanel(tenDangNhap));
        tabbedPane.addTab("📖 Mượn/Trả sách", new UserMuonTraPanel(tenDangNhap));
        tabbedPane.addTab("📊 Lịch sử mượn sách", new UserThongKePanel(tenDangNhap));

        add(tabbedPane, BorderLayout.CENTER);

        // Status Bar (giống Admin)
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBackground(new Color(220, 220, 220));
        statusBar.setPreferredSize(new Dimension(getWidth(), 35));

        JLabel lblStatus = new JLabel("✅ Đang hoạt động | 👤 " + (nguoiDung != null ? nguoiDung.getHoTen() : tenDangNhap) + " | 🎭 Bạn đọc");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusBar.add(lblStatus);

        add(statusBar, BorderLayout.SOUTH);
    }

    private void changePassword() {
        JPasswordField pfOld = new JPasswordField();
        JPasswordField pfNew = new JPasswordField();
        JPasswordField pfConfirm = new JPasswordField();

        Object[] message = {
                "Mật khẩu cũ:", pfOld,
                "Mật khẩu mới:", pfNew,
                "Xác nhận mật khẩu:", pfConfirm
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Đổi mật khẩu",
                JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(this, "Chức năng đang phát triển!");
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn đăng xuất?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }

    private void showHelp() {
        JOptionPane.showMessageDialog(this,
                "HƯỚNG DẪN SỬ DỤNG\n\n" +
                        "1. Thẻ thư viện: Xem thông tin cá nhân và mã thẻ\n" +
                        "2. Mượn/Trả sách: Mượn và trả sách tại thư viện\n" +
                        "3. Lịch sử mượn sách: Xem tất cả sách đã mượn\n\n" +
                        "Mọi thắc mắc vui lòng liên hệ thủ thư.",
                "Trợ giúp", JOptionPane.INFORMATION_MESSAGE);
    }
}

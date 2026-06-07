package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private String vaiTro;
    private String tenDangNhap;
    private JTabbedPane tabbedPane;

    public MainFrame(String vaiTro, String tenDangNhap) {
        this.vaiTro = vaiTro;
        this.tenDangNhap = tenDangNhap;

        setTitle("Hệ thống Quản lý Thư viện - Xin chào: " + tenDangNhap);
        setSize(1300, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        // ====== CÁCH 1: TĂNG FONT CHO TAB ======
        tabbedPane = new JTabbedPane();

        // Đây là dòng quan trọng nhất - tăng font tab
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 18));

        // Thêm các tab
        tabbedPane.addTab("📚 Quản lý Sách", new QuanLySachPanel());
        tabbedPane.addTab("👥 Quản lý Độc giả", new QuanLyDocGiaPanel());
        tabbedPane.addTab("🔄 Mượn/Trả Sách", new QuanLyMuonTraPanel());
        tabbedPane.addTab("📊 Thống kê & Báo cáo", new ThongKePanel());

        // ====== CÁCH 2: TĂNG FONT CHO MENU ======
        JMenuBar menuBar = new JMenuBar();

        JMenu menuHeThong = new JMenu("Hệ thống");
        menuHeThong.setFont(new Font("Segoe UI", Font.BOLD, 16));  // Tăng font menu

        JMenuItem menuLogout = new JMenuItem("Đăng xuất");
        menuLogout.setFont(new Font("Segoe UI", Font.PLAIN, 14));  // Tăng font menu item
        menuLogout.addActionListener(e -> logout());

        JMenuItem menuExit = new JMenuItem("Thoát");
        menuExit.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuExit.addActionListener(e -> System.exit(0));

        menuHeThong.add(menuLogout);
        menuHeThong.addSeparator();
        menuHeThong.add(menuExit);
        menuBar.add(menuHeThong);

        JMenu menuHelp = new JMenu("Trợ giúp");
        menuHelp.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JMenuItem menuAbout = new JMenuItem("Giới thiệu");
        menuAbout.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuAbout.addActionListener(e -> {
            String thongTinHeThong =
                    "═══════════════════════════════════════════════════════════\n" +
                            "              📚 HỆ THỐNG QUẢN LÝ THƯ VIỆN 📚              \n" +
                            "═══════════════════════════════════════════════════════════\n\n" +

                            "🟢 CÁC CHỨC NĂNG CHÍNH:\n" +
                            "───────────────────────────────────────────────────────────\n" +
                            "1. 📖 QUẢN LÝ SÁCH\n" +
                            "   • Thêm sách mới vào thư viện\n" +
                            "   • Sửa thông tin sách\n" +
                            "   • Xóa sách khỏi thư viện\n" +
                            "   • Tìm kiếm sách theo mã, tên, tác giả\n" +
                            "   • Xem danh sách tất cả sách\n\n" +

                            "2. 👥 QUẢN LÝ ĐỘC GIẢ\n" +
                            "   • Thêm độc giả mới\n" +
                            "   • Sửa thông tin độc giả\n" +
                            "   • Xóa độc giả\n" +
                            "   • Tìm kiếm độc giả theo mã, tên, SĐT\n" +
                            "   • Xem danh sách tất cả độc giả\n\n" +

                            "3. 🔄 QUẢN LÝ MƯỢN/TRẢ SÁCH\n" +
                            "   • Mượn sách (tạo phiếu mượn)\n" +
                            "   • Trả sách (tính tiền phạt nếu trả muộn)\n" +
                            "   • Kiểm tra sách đang được mượn\n" +
                            "   • Xem lịch sử mượn/trả\n\n" +

                            "4. 📊 THỐNG KÊ & BÁO CÁO\n" +
                            "   • Thống kê tổng số sách trong thư viện\n" +
                            "   • Thống kê sách đang được mượn\n" +
                            "   • Thống kê sách đã trả\n" +

                            "5. 👤 QUẢN LÝ TÀI KHOẢN\n" +
                            "   • Đăng nhập hệ thống\n" +
                            "   • Đăng ký tài khoản mới\n" +
                            "   • Đổi mật khẩu\n" +
                            "   • Phân quyền người dùng (Admin/Nhân viên/User)\n\n" +

                            "═══════════════════════════════════════════════════════════\n" +
                            "                     THÔNG TIN HỆ THỐNG                     \n" +
                            "═══════════════════════════════════════════════════════════\n\n" +

                            "💻 Công nghệ sử dụng:\n" +
                            "   • Ngôn ngữ: Java (Swing)\n" +
                            "   • Cơ sở dữ liệu: MySQL\n" +
                            "   • Kết nối: JDBC\n" +
                            "   • IDE: NetBeans / IntelliJ IDEA\n\n" +

                            "📅 Phiên bản: 2.0\n" +
                            "👨‍💻 Sinh viên thực hiện: Bùi Viết Hải\n" +
                            "🏫 Mã Sinh Viên: 25IT041\n" +
                            "📧 Email: haibv.25it@vku.udn.vn\n\n" +

                            "═══════════════════════════════════════════════════════════\n";

            JOptionPane.showMessageDialog(this, thongTinHeThong,
                    "📚 Giới thiệu về Hệ thống Quản lý Thư viện",
                    JOptionPane.INFORMATION_MESSAGE);
        });
        menuHelp.add(menuAbout);
        menuBar.add(menuHelp);

        setJMenuBar(menuBar);

        add(tabbedPane, BorderLayout.CENTER);

        // Status Bar
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBackground(Color.LIGHT_GRAY);
        JLabel lblStatus = new JLabel("Đang hoạt động | Người dùng: " + tenDangNhap + " | Vai trò: " + vaiTro);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusBar.add(lblStatus);
        add(statusBar, BorderLayout.SOUTH);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn đăng xuất?", "Xác nhận",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }
}
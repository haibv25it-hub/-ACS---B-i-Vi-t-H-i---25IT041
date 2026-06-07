import ui.LoginFrame;
import javax.swing.*;
import java.awt.*;

public class LibraryManagement {
    public static void main(String[] args) {
        // Set font toàn hệ thống
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
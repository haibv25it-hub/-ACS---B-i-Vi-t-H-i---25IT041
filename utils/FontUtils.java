package utils;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import java.awt.*;

public class FontUtils {

    // Font chính cho toàn bộ ứng dụng
    private static final String MAIN_FONT = "Arial";
    private static final int MAIN_FONT_SIZE = 14;
    private static final int TITLE_FONT_SIZE = 16;
    private static final int SMALL_FONT_SIZE = 12;

    public static void setupGlobalFont() {
        // Tắt scale mặc định của Java
        System.setProperty("sun.java2d.uiScale", "1.0");
        System.setProperty("sun.java2d.dpiaware", "true");

        // Bật chống răng cưa cho chữ
        System.setProperty("awt.useSystemAAFontSettings", "lcd");
        System.setProperty("swing.aatext", "true");

        // Set font cho tất cả các thành phần
        FontUIResource defaultFont = new FontUIResource(MAIN_FONT, Font.PLAIN, MAIN_FONT_SIZE);
        FontUIResource boldFont = new FontUIResource(MAIN_FONT, Font.BOLD, MAIN_FONT_SIZE);
        FontUIResource titleFont = new FontUIResource(MAIN_FONT, Font.BOLD, TITLE_FONT_SIZE);
        FontUIResource smallFont = new FontUIResource(MAIN_FONT, Font.PLAIN, SMALL_FONT_SIZE);

        // Áp dụng font cho từng loại component
        UIManager.put("Button.font", boldFont);
        UIManager.put("ToggleButton.font", boldFont);
        UIManager.put("RadioButton.font", defaultFont);
        UIManager.put("CheckBox.font", defaultFont);
        UIManager.put("ColorChooser.font", defaultFont);
        UIManager.put("ComboBox.font", defaultFont);
        UIManager.put("Label.font", defaultFont);
        UIManager.put("List.font", defaultFont);
        UIManager.put("MenuBar.font", boldFont);
        UIManager.put("MenuItem.font", defaultFont);
        UIManager.put("RadioButtonMenuItem.font", defaultFont);
        UIManager.put("CheckBoxMenuItem.font", defaultFont);
        UIManager.put("Menu.font", boldFont);
        UIManager.put("PopupMenu.font", defaultFont);
        UIManager.put("OptionPane.font", defaultFont);
        UIManager.put("Panel.font", defaultFont);
        UIManager.put("ProgressBar.font", defaultFont);
        UIManager.put("ScrollPane.font", defaultFont);
        UIManager.put("Viewport.font", defaultFont);
        UIManager.put("TabbedPane.font", titleFont);
        UIManager.put("Table.font", defaultFont);
        UIManager.put("TableHeader.font", boldFont);
        UIManager.put("TextField.font", defaultFont);
        UIManager.put("PasswordField.font", defaultFont);
        UIManager.put("TextArea.font", defaultFont);
        UIManager.put("TextPane.font", defaultFont);
        UIManager.put("EditorPane.font", defaultFont);
        UIManager.put("TitledBorder.font", boldFont);
        UIManager.put("ToolBar.font", defaultFont);
        UIManager.put("ToolTip.font", smallFont);
        UIManager.put("Tree.font", defaultFont);

        // Tăng kích thước table header
        UIManager.put("TableHeader.font", new FontUIResource(MAIN_FONT, Font.BOLD, MAIN_FONT_SIZE));

        // Tăng chiều cao row của table
        UIManager.put("Table.rowHeight", 32);
    }

    // Phương thức set font cho JTable cụ thể
    public static void setupTable(JTable table) {
        table.setFont(new Font(MAIN_FONT, Font.PLAIN, MAIN_FONT_SIZE));
        table.setRowHeight(32);
        table.getTableHeader().setFont(new Font(MAIN_FONT, Font.BOLD, MAIN_FONT_SIZE));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));
    }

    // Phương thức set font cho JTabbedPane
    public static void setupTabbedPane(JTabbedPane tabbedPane) {
        tabbedPane.setFont(new Font(MAIN_FONT, Font.BOLD, TITLE_FONT_SIZE));
    }
}

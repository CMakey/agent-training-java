import javax.swing.*;
import java.awt.FlowLayout;

public class P01Order {
    public static void main(String[] args) {
        // 固定启动模板：本课原样保留，在showWindow中写窗口操作。
        SwingUtilities.invokeLater(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        JFrame window = new JFrame();
        window.setTitle("特工训练营 · 报到窗口");
        window.setSize(500, 300);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setTitle("准备报到");
        window.setSize(420, 220);
        window.setTitle("特工训练营 · 报到窗口");
        window.setSize(500, 300);
        window.setVisible(true);
    }
}

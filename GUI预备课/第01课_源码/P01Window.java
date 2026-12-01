import javax.swing.*;
import java.awt.FlowLayout;

public class P01Window {
    public static void main(String[] args) {
        // 固定启动模板：本课原样保留，在showWindow中写窗口操作。
        SwingUtilities.invokeLater(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        JFrame window = new JFrame();
        window.setSize(500, 300);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
    }
}

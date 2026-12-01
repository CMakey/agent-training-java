import javax.swing.*;
import java.awt.FlowLayout;

public class P01Bug {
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
        window.setLayout(new FlowLayout());
        JLabel message = new JLabel("欢迎来到特工训练营");
        // 故障练习：创建了label，却没有放入窗口；也没有显示窗口。
    }
}

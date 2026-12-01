import javax.swing.*;
import java.awt.FlowLayout;

public class P02Button {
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
        JLabel message = new JLabel("等待报到");
        JButton report = new JButton("报到");
        window.add(message);
        window.add(report);
        // 现在按钮可以按下，但还没有安排“按下以后做什么”。
        window.setVisible(true);
    }
}

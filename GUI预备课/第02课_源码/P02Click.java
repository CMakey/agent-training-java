import javax.swing.*;
import java.awt.FlowLayout;

public class P02Click {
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
        report.addActionListener(e -> {
            message.setText("报到成功，准备训练！");
        });
        window.setVisible(true);
    }
}

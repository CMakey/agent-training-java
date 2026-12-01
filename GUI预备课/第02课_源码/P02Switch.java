import javax.swing.*;
import java.awt.FlowLayout;

public class P02Switch {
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
        JLabel message = new JLabel("等待训练");
        JButton start = new JButton("开始训练");
        JButton reset = new JButton("重新准备");
        reset.setEnabled(false);
        window.add(start);
        window.add(reset);
        window.add(message);
        start.addActionListener(e -> {
            message.setText("训练已开始");
            start.setEnabled(false);
            reset.setEnabled(true);
        });
        reset.addActionListener(e -> {
            message.setText("等待训练");
            start.setEnabled(true);
            reset.setEnabled(false);
        });
        window.setVisible(true);
    }
}

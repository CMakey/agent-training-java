import javax.swing.*;
import java.awt.FlowLayout;

public class P02Validate {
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
        JTextField name = new JTextField(10);
        JButton report = new JButton("报到");
        JButton clear = new JButton("清空");
        JLabel message = new JLabel("等待报到");
        window.add(new JLabel("特工代号："));
        window.add(name);
        window.add(report);
        window.add(clear);
        window.add(message);
        report.addActionListener(e -> {
            String code = name.getText().trim();
            if (code.isEmpty()) {
                message.setText("请先输入代号");
            } else {
                message.setText("欢迎你，" + code);
                window.setTitle("特工训练营 · " + code + "已报到");
            }
        });
        clear.addActionListener(e -> {
            name.setText("");
            message.setText("等待报到");
            window.setTitle("特工训练营 · 报到窗口");
        });
        window.setVisible(true);
    }
}

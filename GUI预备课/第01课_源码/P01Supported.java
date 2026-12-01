import javax.swing.*;
import java.awt.FlowLayout;

public class P01Supported {
    public static void main(String[] args) {
        // 固定启动模板：本课原样保留，在showWindow中写窗口操作。
        SwingUtilities.invokeLater(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        JFrame window = new JFrame();
        // 提示1：window.setTitle(你的字符串);
        // 提示2：window.setSize(宽度, 高度)，共同要求为500、300。
        // 提示3：window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        // 提示4：new JLabel(欢迎文字)，再window.add(标签变量);
        // TODO：先补齐上面四处，再显示窗口。
        window.setVisible(true);
    }
}

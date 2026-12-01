import javax.swing.*;
import java.awt.FlowLayout;

public class P01Task {
    public static void main(String[] args) {
        // 固定启动模板：本课原样保留，在showWindow中写窗口操作。
        SwingUtilities.invokeLater(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        JFrame window = new JFrame();
        window.setTitle("待完成的报到窗口");
        window.setSize(320, 200);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // TODO：按共同任务设置标题、大小、居中，并放入欢迎标签。
        window.setVisible(true);
    }
}

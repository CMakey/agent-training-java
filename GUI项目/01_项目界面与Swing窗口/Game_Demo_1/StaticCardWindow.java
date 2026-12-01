package Game_Demo_1;

import javax.swing.*;
import java.awt.FlowLayout;

public class StaticCardWindow {
    public static void main(String[] args) {
        // 与预备课相同的固定启动模板，本课不展开线程原理。
        SwingUtilities.invokeLater(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        JFrame window = new JFrame();
        window.setTitle("捷风的特工档案");
        window.setSize(500, 250);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        JLabel nameLabel = new JLabel("角色名称：捷风");
        JLabel hpLabel = new JLabel("当前血量：200");
        window.add(nameLabel);
        window.add(hpLabel);
        window.setVisible(true);
    }
}

package Game_Demo_1;

import javax.swing.*;
import java.awt.FlowLayout;

public class ReadCardWindow {
    public static void main(String[] args) {
        // 与预备课相同的固定启动模板，本课不展开线程原理。
        SwingUtilities.invokeLater(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        Agent JF1 = new Agent("捷风", 200);
        JFrame window = new JFrame();
        window.setTitle("捷风的特工档案");
        window.setSize(500, 250);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        JLabel nameLabel = new JLabel("角色名称：" + JF1.getName());
        JLabel hpLabel = new JLabel("当前血量：" + JF1.getHp());
        window.add(nameLabel);
        window.add(hpLabel);
        window.setVisible(true);
    }
}

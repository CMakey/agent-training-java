package Game_Demo_1;

import javax.swing.*;
import java.awt.FlowLayout;

public class Practice03 {
    public static void main(String[] args) {
        // 与预备课相同的启动模板。
        SwingUtilities.invokeLater(() -> showWindow());
    }

    public static void showWindow() {
        Agent JF1 = new Agent("捷风", 200);
        JFrame window = new JFrame();
        window.setTitle("特工训练营 · 档案与训练");
        window.setSize(620, 280);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        JLabel nameLabel = new JLabel("角色名称：" + JF1.getName());
        JLabel hpLabel = new JLabel("当前血量：" + JF1.getHp());
        window.add(nameLabel);
        window.add(hpLabel);
        JTextField damageField = new JTextField("50", 4);
        window.add(new JLabel("伤害："));
        window.add(damageField);
        JButton damageButton = new JButton("按输入受伤");
        JButton supplyButton = new JButton("补给50");
        JButton resetButton = new JButton("设为200");
        window.add(damageButton);
        window.add(supplyButton);
        window.add(resetButton);
        JLabel messageLabel = new JLabel("准备就绪");
        damageButton.addActionListener(e -> {
            try {
                // TODO 1：读取本次伤害值。
                // TODO 2：检查伤害是否有效。
                // TODO 3：完成受伤操作。
                // TODO 4：更新界面反馈。
            } catch (IllegalArgumentException ex) {
                messageLabel.setText("未执行：请输入正整数伤害");
            }
        });
        supplyButton.addActionListener(e -> {
            JF1.setHp(JF1.getHp() + 50);
            hpLabel.setText("当前血量：" + JF1.getHp());
        });
        resetButton.addActionListener(e -> {
            JF1.setHp(200);
            hpLabel.setText("当前血量：" + JF1.getHp());
        });
        window.add(messageLabel);
        window.setVisible(true);
    }
}

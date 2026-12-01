package Game_Demo_1;

import javax.swing.*;
import java.awt.FlowLayout;

public class Challenge02 {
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
        JButton damageButton = new JButton("受伤50");
        JButton supplyButton = new JButton("补给50");
        JButton resetButton = new JButton("设为200");
        window.add(damageButton);
        window.add(supplyButton);
        window.add(resetButton);
        // TODO 3：创建新增按钮。
        // TODO 4：把新增按钮放入窗口。
        // TODO 5：完成新增按钮的点击操作。
        JLabel messageLabel = new JLabel("准备就绪");
        damageButton.addActionListener(e -> {
            JF1.takeDamage(50);
            hpLabel.setText("当前血量：" + JF1.getHp());
        });
        supplyButton.addActionListener(e -> {
            // CORE: 先调用原对象方法，再刷新标签。
            JF1.setHp(JF1.getHp() + 50);
            hpLabel.setText("当前血量：" + JF1.getHp());
            // ENDCORE
        });
        resetButton.addActionListener(e -> {
            JF1.setHp(200);
            hpLabel.setText("当前血量：" + JF1.getHp());
        });
        window.add(messageLabel);
        window.setVisible(true);
    }
}

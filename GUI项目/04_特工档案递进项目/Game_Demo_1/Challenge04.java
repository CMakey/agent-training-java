package Game_Demo_1;

import javax.swing.*;
import java.awt.FlowLayout;

public class Challenge04 {
    private static Agent current = new Agent("捷风", 200);
    private static JLabel messageLabel;
    public static void main(String[] args) {
        // 与预备课相同的启动模板。
        SwingUtilities.invokeLater(() -> showWindow());
    }

    public static void showWindow() {
        JFrame window = new JFrame();
        window.setTitle("特工训练营 · 档案与训练");
        window.setSize(720, 330);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        JLabel nameLabel = new JLabel("角色名称：" + current.getName());
        JLabel hpLabel = new JLabel("当前血量：" + current.getHp());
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
        messageLabel = new JLabel("准备就绪");
        damageButton.addActionListener(e -> {
            try {
                int damage = Integer.parseInt(damageField.getText().trim());
                if (damage <= 0) throw new IllegalArgumentException("伤害必须大于0");
                current.takeDamage(damage);
                hpLabel.setText("当前血量：" + current.getHp());
                messageLabel.setText("受伤操作完成");
            } catch (IllegalArgumentException ex) {
                messageLabel.setText("未执行：请输入正整数伤害");
            }
        });
        supplyButton.addActionListener(e -> {
            current.setHp(current.getHp() + 50);
            hpLabel.setText("当前血量：" + current.getHp());
        });
        resetButton.addActionListener(e -> {
            current.setHp(200);
            hpLabel.setText("当前血量：" + current.getHp());
        });
        JTextField nameField = new JTextField("灰狼", 7);
        JTextField hpField = new JTextField("200", 4);
        JButton createButton = new JButton("创建并显示");
        window.add(new JLabel("姓名："));
        window.add(nameField);
        window.add(new JLabel("初始HP："));
        window.add(hpField);
        window.add(createButton);
        createButton.addActionListener(e -> {
            try {
                Agent fresh = readAgent(nameField.getText(), hpField.getText());
                // CORE: 换的是当前对象，再从新对象刷新两个标签。
                current = fresh;
                nameLabel.setText("角色名称：" + current.getName());
                hpLabel.setText("当前血量：" + current.getHp());
                // 深化TODO：按本课挑战要求扩展，并保留全部共同验收。
        // ENDCORE
                messageLabel.setText("创建完成");
            } catch (IllegalArgumentException ex) {
                messageLabel.setText("未创建：" + ex.getMessage());
            }
        });
        window.add(messageLabel);
        window.setVisible(true);
    }

    private static Agent readAgent(String nameText, String hpText) {
        String name = nameText.trim();
        if (name.isEmpty() || name.contains("\t") || name.contains("\n")) {
            throw new IllegalArgumentException("姓名不能为空，不能含Tab或换行");
        }
        int hp = Integer.parseInt(hpText.trim());
        if (hp < 0 || hp > 300) throw new IllegalArgumentException("初始HP应为0到300");
        return new Agent(name, hp);
    }
}

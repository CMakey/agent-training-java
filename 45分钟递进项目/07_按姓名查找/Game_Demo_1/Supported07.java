package Game_Demo_1;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.net.http.HttpResponse;
import java.util.concurrent.CancellationException;

public class Supported07 {
    private static JFrame window;
    private static ArrayList<Agent> agents = new ArrayList<>();
    private static JComboBox<String> choice;
    private static JLabel nameLabel, hpLabel, messageLabel;
    private static JTextField nameField, hpField, damageField, queryField, urlField;
    private static JTextArea listArea, logArea, previewArea, reportArea;
    private static JPanel controls;
    private static JButton fetchButton, trainButton, cancelButton;
    private static ArrayList<JButton> editButtons = new ArrayList<>();
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showWindow());
    }
    // 教师提供的窗口摆放模板；业务仍是05课的同一个Agent和ArrayList。
    public static void showWindow() {
        agents.clear();
        agents.add(new Agent("捷风", 200));
        agents.add(new Agent("夜莺", 150));
        window = new JFrame("特工训练营 · 第7课");
        window.setSize(920, 720);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout(8, 8));
        controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.setPreferredSize(new Dimension(880, 185));
        window.add(controls, BorderLayout.NORTH);
        choice = new JComboBox<>();
        nameLabel = new JLabel(); hpLabel = new JLabel();
        controls.add(new JLabel("选择特工")); controls.add(choice);
        controls.add(nameLabel); controls.add(hpLabel);
        damageField = new JTextField("50", 4); controls.add(damageField);
        addButton("受伤", () -> {
            int damage = Integer.parseInt(damageField.getText().trim());
            if (damage <= 0) throw new IllegalArgumentException("伤害必须为正数");
            selected().takeDamage(damage); refreshInfo();
        });
        addButton("补给50", () -> { selected().setHp(selected().getHp() + 50); refreshInfo();
        });
        addButton("设为200", () -> { selected().setHp(200); refreshInfo(); });
        nameField = new JTextField("灰狼", 6); hpField = new JTextField("120", 4);
        controls.add(new JLabel("姓名")); controls.add(nameField);
        controls.add(new JLabel("HP")); controls.add(hpField);
        addButton("替换所选", () -> {
            Agent fresh = readAgent(nameField.getText(), hpField.getText());
            int index = choice.getSelectedIndex();
            if (index < 0) throw new IllegalArgumentException("请先选择特工");
            agents.set(index, fresh); rebuildChoices(index);
        });
        addButton("新增档案", () -> { addAgent();
        });
        queryField = new JTextField(6); controls.add(queryField);
        addButton("查找", () -> findAgent());
        addButton("模糊查找", () -> findSimilarAgent());
        // 标签页和布局为教师提供的显示外壳，学生不必从零编写。
        JTabbedPane tabs = new JTabbedPane();
        listArea = new JTextArea(); // 后续课程再接到窗口
        logArea = new JTextArea(); // 后续课程再接到窗口
        previewArea = new JTextArea(); // 后续课程再接到窗口
        reportArea = new JTextArea(); // 后续课程再接到窗口
        window.add(new JLabel("档案检索：完整姓名或姓名关键字", SwingConstants.CENTER), BorderLayout.CENTER);
        messageLabel = new JLabel("准备就绪");
        window.add(messageLabel, BorderLayout.SOUTH);
        choice.addActionListener(e -> refreshInfo());
        rebuildChoices(0);
        window.setVisible(true);
    }
    private interface Action { void run() throws Exception; }
    // 统一按钮外壳由教师提供；异常在窗口反馈，成功操作才显示成功结果。
    private static JButton addButton(String title, Action action) {
        JButton button = new JButton(title); controls.add(button); editButtons.add(button);
        button.addActionListener(e -> {
            try { action.run(); }
            catch (Exception ex) { messageLabel.setText("未执行：" + ex.getMessage()); }
        });
        return button;
    }
    private static JTextArea textTab(JTabbedPane tabs, String title) {
        JTextArea area = new JTextArea(12, 55); area.setEditable(false);
        area.setFont(new Font("Dialog", Font.PLAIN, 17));
        tabs.addTab(title, new JScrollPane(area)); return area;
    }
    private static Agent readAgent(String text, String hpText) {
        String name = text.trim();
        if (name.isEmpty() || name.contains("\t") || name.contains("\n"))
            throw new IllegalArgumentException("姓名不能为空，不能含Tab或换行");
        int hp = Integer.parseInt(hpText.trim());
        if (hp < 0 || hp > 300) throw new IllegalArgumentException("HP必须在0到300");
        return new Agent(name, hp);
    }
    private static Agent selected() {
        if (choice.getSelectedIndex() < 0) throw new IllegalArgumentException("请先选择特工");
        return agents.get(choice.getSelectedIndex());
    }
    private static void rebuildChoices(int index) {
        choice.removeAllItems();
        for (Agent a : agents) choice.addItem(a.getName());
        if (!agents.isEmpty()) choice.setSelectedIndex(Math.min(index, agents.size() - 1));
        refreshInfo();
    }
    private static void addAgent() {
        Agent fresh = readAgent(nameField.getText(), hpField.getText());
        agents.add(fresh);
        rebuildChoices(agents.size() - 1);
        messageLabel.setText("新增完成，共" + agents.size() + "人");
    }
    private static void findAgent() {
        // TODO 1：输入完整姓名，定位对应的下拉框项目。
        // 思考：为什么未找到提示放在循环之后？
        // 自检：输入不存在的姓名：提示未找到，原档案不变
        throw new UnsupportedOperationException("请先完成本课TODO");
    }
    private static void findSimilarAgent() {
        // TODO：检查空关键字，用 contains 定位第一条命中；无匹配时保留选择。
        throw new UnsupportedOperationException("请先完成模糊查找 TODO");
    }
    private static void refreshInfo() {
        if (choice.getSelectedIndex() < 0) {
            nameLabel.setText("角色名称：无档案");
            hpLabel.setText("当前血量：--");
        } else {
            Agent current = selected();
            nameLabel.setText("角色名称：" + current.getName());
            hpLabel.setText("当前血量：" + current.getHp());
        }
    }
}

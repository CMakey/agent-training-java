package Game_Demo_1;

import javax.swing.*;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

public class Challenge12 {
    private static ArrayList<Agent> agents = new ArrayList<>();
    private static JComboBox<String> choice;
    private static JLabel nameLabel;
    private static JLabel hpLabel;
    private static JTextArea listArea;
    private static JLabel messageLabel;
    private static TrainingTask task;
    private static JLabel taskLabel;
    private static JTextField urlField;
    private static JButton fetchButton;
    private static SwingWorker<Integer, Integer> worker;
    private static JProgressBar progress;
    private static JButton cancelButton;
    private static ArrayList<JButton> changeButtons = new ArrayList<>();
    public static void main(String[] args) {
        // 与预备课相同的启动模板。
        SwingUtilities.invokeLater(() -> showWindow());
    }

    public static void showWindow() {
        agents.clear();
        agents.add(new Agent("捷风", 200));
        agents.add(new Agent("夜莺", 150));
        choice = new JComboBox<>();
        JFrame window = new JFrame();
        window.setTitle("特工训练营 · 档案与训练");
        window.setSize(760, 650);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        nameLabel = new JLabel("角色名称：");
        hpLabel = new JLabel("当前血量：");
        window.add(new JLabel("选择特工："));
        window.add(choice);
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
                if (choice.getSelectedIndex() < 0) throw new IllegalArgumentException("先选择特工");
                int damage = Integer.parseInt(damageField.getText().trim());
                if (damage <= 0) throw new IllegalArgumentException("伤害必须大于0");
                selected().takeDamage(damage);
                refreshInfo();
                messageLabel.setText("受伤操作完成");
            } catch (IllegalArgumentException ex) {
                messageLabel.setText("未执行：请输入正整数伤害");
            }
        });
        supplyButton.addActionListener(e -> {
            if (choice.getSelectedIndex() < 0) return;
            selected().setHp(selected().getHp() + 50);
            refreshInfo();
        });
        resetButton.addActionListener(e -> {
            if (choice.getSelectedIndex() < 0) return;
            selected().setHp(200);
            refreshInfo();
        });
        JTextField nameField = new JTextField("灰狼", 7);
        JTextField hpField = new JTextField("200", 4);
        JButton createButton = new JButton("替换所选");
        window.add(new JLabel("姓名："));
        window.add(nameField);
        window.add(new JLabel("初始HP："));
        window.add(hpField);
        window.add(createButton);
        createButton.addActionListener(e -> {
            try {
                Agent fresh = readAgent(nameField.getText(), hpField.getText());
                int index = choice.getSelectedIndex();
                if (index < 0) throw new IllegalArgumentException("请先选择特工");
                agents.set(index, fresh);
                rebuildChoices(index);
                messageLabel.setText("创建完成");
            } catch (IllegalArgumentException ex) {
                messageLabel.setText("未创建：" + ex.getMessage());
            }
        });
        JButton addButton = new JButton("新增档案");
        JTextField queryField = new JTextField(7);
        JButton queryButton = new JButton("按姓名查找");
        window.add(addButton);
        window.add(new JLabel("查找："));
        window.add(queryField);
        window.add(queryButton);
        addButton.addActionListener(e -> {
            try {
                Agent fresh = readAgent(nameField.getText(), hpField.getText());
                agents.add(fresh);
                rebuildChoices(agents.size() - 1);
                messageLabel.setText("新增完成，共" + agents.size() + "人");
            } catch (IllegalArgumentException ex) {
                messageLabel.setText("未新增：" + ex.getMessage());
            }
        });
        queryButton.addActionListener(e -> {
            String keyword = queryField.getText().trim();
            for (int i = 0; i < agents.size(); i++) {
                if (agents.get(i).getName().equals(keyword)) {
                    choice.setSelectedIndex(i);
                    messageLabel.setText("已找到第" + (i + 1) + "名特工");
                    return;
                }
            }
            messageLabel.setText("没有找到；原档案没有删除");
        });
        listArea = new JTextArea(7, 50);
        listArea.setEditable(false);
        window.add(new JScrollPane(listArea));
        JButton saveButton = new JButton("保存档案");
        window.add(saveButton);
        saveButton.addActionListener(e -> {
            try {
                AgentFile.save(agents);
                messageLabel.setText("已保存到启动目录的agents.txt");
            } catch (java.io.IOException ex) {
                messageLabel.setText("保存失败：" + ex.getMessage());
            }
        });
        JButton loadButton = new JButton("读取档案");
        window.add(loadButton);
        loadButton.addActionListener(e -> {
            try {
                ArrayList<Agent> loaded = AgentFile.load();
                agents = loaded;
                rebuildChoices(0);
                messageLabel.setText("读取完成，共" + agents.size() + "人");
            } catch (java.io.IOException ex) {
                messageLabel.setText("读取失败，原档案保留：" + ex.getMessage());
            }
        });
        urlField = new JTextField("http://127.0.0.1:18080/task", 31);
        fetchButton = new JButton("获取任务");
        taskLabel = new JLabel("尚未获取任务");
        window.add(urlField);
        window.add(fetchButton);
        window.add(taskLabel);
        fetchButton.addActionListener(e -> fetchTask());
        JButton trainButton = new JButton("开始训练");
        cancelButton = new JButton("取消训练");
        progress = new JProgressBar(0, 100);
        progress.setStringPainted(true);
        cancelButton.setEnabled(false);
        window.add(trainButton);
        window.add(cancelButton);
        window.add(progress);
        changeButtons.clear();
        changeButtons.add(damageButton);
        changeButtons.add(supplyButton);
        changeButtons.add(resetButton);
        changeButtons.add(createButton);
        changeButtons.add(addButton);
        changeButtons.add(saveButton);
        changeButtons.add(loadButton);
        changeButtons.add(fetchButton);
        changeButtons.add(trainButton);
        trainButton.addActionListener(e -> beginTraining());
        cancelButton.addActionListener(e -> {
            if (worker != null) worker.cancel(true);
        });
        window.add(messageLabel);
        choice.addActionListener(e -> refreshInfo());
        rebuildChoices(0);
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

    private static Agent selected() {
        return agents.get(choice.getSelectedIndex());
    }

    private static void rebuildChoices(int index) {
        choice.removeAllItems();
        for (Agent a : agents) choice.addItem(a.getName());
        if (!agents.isEmpty()) choice.setSelectedIndex(Math.min(index, agents.size() - 1));
        refreshInfo();
    }

    private static void refreshInfo() {
        if (choice.getSelectedIndex() < 0) {
            nameLabel.setText("角色名称：无档案");
            hpLabel.setText("当前血量：--");
            refreshList();
            return;
        }
        Agent current = selected();
        nameLabel.setText("角色名称：" + current.getName());
        hpLabel.setText("当前血量：" + current.getHp());
        refreshList();
    }

    private static void refreshList() {
        if (listArea == null) return;
        String text = "姓名\t血量\n";
        for (Agent a : agents) text = text + a.getName() + "\t" + a.getHp() + "\n";
        listArea.setText(text);
    }

    private static void fetchTask() {
        String url = urlField.getText().trim();
        fetchButton.setEnabled(false);
        messageLabel.setText("后台获取中，可以继续操作窗口");
        // SwingWorker外壳由教师提供，只重点连接下面的方法调用。
        SwingWorker<TrainingTask, Void> loader = new SwingWorker<>() {
            protected TrainingTask doInBackground() throws Exception {
                return TaskApi.fetch(url);
            }
            protected void done() {
                try {
                    TrainingTask fetched = get();
                    task = fetched;
                    taskLabel.setText("任务：" + task.getTitle() + "，伤害" + task.getDamage());
                    messageLabel.setText("任务获取完成");
                } catch (Exception ex) {
                    messageLabel.setText("获取失败，原任务保留：" + ex.getMessage());
                } finally {
                    fetchButton.setEnabled(true);
                }
            }
        };
        loader.execute();
    }

    private static void busy(boolean running) {
        for (JButton b : changeButtons) b.setEnabled(!running);
        cancelButton.setEnabled(running);
    }

    private static void beginTraining() {
        if (!fetchButton.isEnabled()) {
            messageLabel.setText("先等待任务获取完成");
            return;
        }
        if (task == null || choice.getSelectedIndex() < 0) {
            messageLabel.setText("先选择特工并获取任务");
            return;
        }
        Agent target = selected();
        int startHp = target.getHp();
        int damage = task.getDamage();
        progress.setValue(0);
        busy(true);
        worker = new SwingWorker<>() {
            protected Integer doInBackground() throws Exception {
                for (int step = 1; step <= 5; step++) {
                    if (isCancelled()) throw new CancellationException();
                    Thread.sleep(200);
                    publish(step * 20);
                }
                return Math.max(0, startHp - damage);
            }
            protected void process(List<Integer> values) {
                if (worker != this) return;
                progress.setValue(values.get(values.size() - 1));
            }
            protected void done() {
                if (worker != this) return;
                try {
                    // CORE: 只有成功完成，才把结果写回启动时的对象。
                    int result = get();
                    target.setHp(result);
                    refreshInfo();
                    messageLabel.setText(target.getName() + "训练完成，血量" + target.getHp());
                    // 深化TODO：按本课挑战要求扩展，并保留全部共同验收。
        // ENDCORE
                } catch (CancellationException ex) {
                    messageLabel.setText("训练已取消，档案没有改变");
                } catch (Exception ex) {
                    messageLabel.setText("训练失败，档案没有改变");
                } finally {
                    busy(false);
                    worker = null;
                }
            }
        };
        worker.execute();
    }
}

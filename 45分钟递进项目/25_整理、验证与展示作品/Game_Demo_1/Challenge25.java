package Game_Demo_1;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.net.http.HttpResponse;
import java.util.concurrent.CancellationException;

public class Challenge25 {
    private static JFrame window;
    private static GameView game;
    private static ArrayList<Agent> agents = new ArrayList<>();
    private static JComboBox<String> choice;
    private static JLabel nameLabel, hpLabel, messageLabel;
    private static JTextField nameField, hpField, damageField, queryField, urlField;
    private static JTextArea listArea, logArea, previewArea, reportArea;
    private static JPanel controls;
    private static JButton fetchButton, trainButton, cancelButton;
    private static ArrayList<JButton> editButtons = new ArrayList<>();
    private static TrainingTask task = new TrainingTask("障碍训练", 20);
    private static JLabel taskLabel;
    private static SwingWorker<Integer, Integer> worker;
    private static JProgressBar progress;
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showWindow());
    }
    // 教师提供的窗口摆放模板；业务仍是05课的同一个Agent和ArrayList。
    public static void showWindow() {
        agents.clear();
        agents.add(new Agent("捷风", 200));
        agents.add(new Agent("夜莺", 150));
        window = new JFrame("特工训练营 · 第25课");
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
            record("受伤" + damage);
        });
        addButton("补给50", () -> { selected().setHp(selected().getHp() + 50); refreshInfo();
            record("补给50");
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
            record("新增档案");
        });
        queryField = new JTextField(6); controls.add(queryField);
        addButton("查找", () -> findAgent());
        addButton("模糊查找", () -> findSimilarAgent());
        addButton("删除所选", () -> deleteAgent());
        addButton("刷新列表", () -> refreshList());
        addButton("保存agents.txt", () -> saveData(Path.of("agents.txt")));
        addButton("另存为", () -> chooseSave());
        addButton("预览文件", () -> previewFile());
        addButton("读取档案", () -> loadData());
        taskLabel = new JLabel(); controls.add(taskLabel); showTask();
        urlField = new JTextField("http://127.0.0.1:18080/task", 28);
        controls.add(urlField);
        fetchButton = addButton("获取任务", () -> fetchTask());
        trainButton = addButton("开始训练", () -> beginTraining());
        progress = new JProgressBar(0, 100); progress.setStringPainted(true);
        controls.add(progress);
        cancelButton = new JButton("取消训练"); controls.add(cancelButton);
        cancelButton.setEnabled(false); cancelButton.addActionListener(e -> cancelTraining());
        JButton reportButton = addButton("导出训练报告", () -> exportReport());
        JButton checkButton = addButton("交付检查", () -> deliveryCheck());
        // 标签页和布局为教师提供的显示外壳，学生不必从零编写。
        JTabbedPane tabs = new JTabbedPane();
        listArea = textTab(tabs, "档案列表");
        logArea = textTab(tabs, "操作记录");
        previewArea = textTab(tabs, "文件与API预览");
        reportArea = textTab(tabs, "训练报告");
        game = new GameView(true);
        window.add(game.withCourseTabs(tabs, () -> agents), BorderLayout.CENTER);
        messageLabel = new JLabel("准备就绪");
        window.add(messageLabel, BorderLayout.SOUTH);
        game.followStatus(messageLabel);
        game.followPreview(previewArea);
        game.enableTraining(trainButton);
        game.followTask(taskLabel);
        game.addCommand("获取任务", fetchButton);
        game.followProgress(progress.getModel());
        game.addCommand("取消训练", cancelButton);
        game.followReport(reportArea);
        game.addCommand("导出训练报告", reportButton);
        game.addCommand("交付检查", checkButton);
        addButton("清空记录", () -> logArea.setText(""));
        addButton("运行深化", () -> deepen());
        choice.addActionListener(e -> refreshInfo());
        rebuildChoices(0);
        refreshList();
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
    private static void showTask() {
        taskLabel.setText("任务：" + task.getTitle() + "，伤害" + task.getDamage());
    }
    private static void busy(boolean running) {
        for (JButton button : editButtons) button.setEnabled(!running);
        cancelButton.setEnabled(running);
    }
    private static void addAgent() {
        Agent fresh = readAgent(nameField.getText(), hpField.getText());
        agents.add(fresh);
        rebuildChoices(agents.size() - 1);
        messageLabel.setText("新增完成，共" + agents.size() + "人");
    }
    private static void findAgent() {
        String keyword = queryField.getText().trim();
        for (int i = 0; i < agents.size(); i++) {
            if (agents.get(i).getName().equals(keyword)) {
                choice.setSelectedIndex(i);
                messageLabel.setText("已找到第" + (i + 1) + "人");
                return;
            }
        }
        messageLabel.setText("没有找到，原档案保留");
    }
    private static void deleteAgent() {
        int index = choice.getSelectedIndex();
        if (index < 0) { messageLabel.setText("请先选择特工"); return; }
        agents.remove(index);
        rebuildChoices(Math.max(0, Math.min(index, agents.size() - 1)));
        messageLabel.setText("删除完成");
    }
    private static void refreshList() {
        String text = "姓名\t血量\n";
        for (Agent a : agents) {
            text = text + a.getName() + "\t" + a.getHp() + "\n";
        }
        listArea.setText(text);
    }
    private static void findSimilarAgent() {
        String keyword = queryField.getText().trim();
        if (keyword.isEmpty()) {
            messageLabel.setText("请输入姓名关键字");
            return;
        }
        for (int i = 0; i < agents.size(); i++) {
            if (agents.get(i).getName().contains(keyword)) {
                choice.setSelectedIndex(i);
                messageLabel.setText("模糊查找：已找到第" + (i + 1) + "人");
                return;
            }
        }
        messageLabel.setText("没有找到，原档案保留");
    }
    private static void refreshInfo() {
        game.showAgent(choice.getSelectedIndex() < 0 ? null : selected());
        game.showArchiveSize(agents.size());
        if (choice.getSelectedIndex() < 0) {
            nameLabel.setText("角色名称：无档案");
            hpLabel.setText("当前血量：--");
        } else {
            Agent current = selected();
            nameLabel.setText("角色名称：" + current.getName());
            hpLabel.setText("当前血量：" + current.getHp());
        }
        if (listArea != null) refreshList();
    }
    private static void record(String text) {
        logArea.append(text + "\n");
    }
    private static void saveData(Path path) throws Exception {
        String text = "";
        for (Agent a : agents) {
            text = text + a.getName() + "\t" + a.getHp() + "\n";
        }
        Files.writeString(path, text, StandardCharsets.UTF_8);
        messageLabel.setText("已保存：" + path.toAbsolutePath());
    }
    private static void chooseSave() throws Exception {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(window) != JFileChooser.APPROVE_OPTION) return;
        Path path = chooser.getSelectedFile().toPath();
        saveData(path);
    }
    private static void previewFile() throws Exception {
        String text = Files.readString(Path.of("agents.txt"), StandardCharsets.UTF_8);
        previewArea.setText(text);
        messageLabel.setText("已预览，当前档案未替换");
    }
    private static ArrayList<Agent> parseAgents(String text) {
        ArrayList<Agent> loaded = new ArrayList<>();
        for (String line : text.lines().toList()) {
            String[] parts = line.split("\t", -1);
            if (parts.length != 2 || parts[0].trim().isEmpty())
                throw new IllegalArgumentException("每行应为姓名、Tab、HP");
            int hp = Integer.parseInt(parts[1].trim());
            if (hp < 0 || hp > 300) throw new IllegalArgumentException("HP必须在0到300");
            loaded.add(new Agent(parts[0].trim(), hp));
        }
        return loaded;
    }
    private static void loadData() throws Exception {
        String text = Files.readString(Path.of("agents.txt"), StandardCharsets.UTF_8);
        ArrayList<Agent> loaded = parseAgents(text);
        agents = loaded;
        rebuildChoices(0);
        messageLabel.setText("读取完成");
    }
    private static void trainNow() {
        if (choice.getSelectedIndex() < 0) { messageLabel.setText("先选择特工"); return; }
        selected().takeDamage(task.getDamage());
        refreshInfo();
        messageLabel.setText(task.getTitle() + "完成");
    }
    private static void fetchTask() throws Exception {
        String url = urlField.getText().trim();
        fetchButton.setEnabled(false);
        messageLabel.setText("后台获取中，可以继续操作窗口");
        SwingWorker<TrainingTask, Void> loader = new SwingWorker<>() {
            protected TrainingTask doInBackground() throws Exception {
                return TaskApi.fetch(url);
            }
            protected void done() {
                try {
                    TrainingTask fetched = get();
                    task = fetched;
                    showTask();
                    messageLabel.setText("获取完成");
                } catch (Exception ex) {
                    messageLabel.setText("获取失败，原任务保留：" + ex.getMessage());
                } finally {
                    fetchButton.setEnabled(true);
                }
            }
        };
        loader.execute();
    }
    private static void beginTraining() {
        if (worker != null) { messageLabel.setText("训练尚未结束"); return; }
        if (choice.getSelectedIndex() < 0 || !fetchButton.isEnabled()) {
            messageLabel.setText("先选择特工，等待任务获取结束"); return;
        }
        Agent target = selected();
        int startHp = target.getHp();
        TrainingTask currentTask = task;
        int damage = currentTask.getDamage();
        busy(true);
        progress.setValue(0);
        worker = new SwingWorker<>() {
            protected Integer doInBackground() throws Exception {
                for (int step = 1; step <= 5; step++) {
                    if (isCancelled()) throw new CancellationException();
                    Thread.sleep(200);
                    publish(step * 20);
                }
                return Math.max(0, startHp - damage);
            }
            protected void process(java.util.List<Integer> values) {
                if (worker != this) return;
                progress.setValue(values.get(values.size() - 1));
            }
            protected void done() {
                if (worker != this) return;
                try {
                    int result = get();
                    target.setHp(result);
                    refreshInfo();
                    messageLabel.setText(target.getName() + "训练完成，血量" + result);
                    reportArea.append(target.getName() + "\t" + currentTask.getTitle()
                            + "\t" + startHp + "→" + result + "\t完成\n");
                } catch (CancellationException ex) {
                    messageLabel.setText("训练已取消，档案不变");
                    reportArea.append(target.getName() + "\t" + currentTask.getTitle() + "\t" + startHp + "→" + startHp + "\t取消\n");
                } catch (Exception ex) {
                    messageLabel.setText("训练失败，档案不变：" + ex.getMessage());
                } finally {
                    worker = null;
                    busy(false);
                }
            }
        };
        worker.execute();
    }
    private static void cancelTraining() {
        if (worker != null) worker.cancel(true);
    }
    private static void exportReport() throws Exception {
        Files.writeString(Path.of("training-report.txt"), reportArea.getText(), StandardCharsets.UTF_8);
        messageLabel.setText("已导出training-report.txt");
    }
    private static void deliveryCheck() {
        // CORE BEGIN
        messageLabel.setText("交付前检查：新增→保存→删除→读取→获取任务→训练→导出报告");
        // CORE END
    }
    private static void deepen() throws Exception {
        // TODO：增加作品说明弹窗与个人改进记录。
    }
}

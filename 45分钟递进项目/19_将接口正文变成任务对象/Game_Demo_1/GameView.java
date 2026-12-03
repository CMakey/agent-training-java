package Game_Demo_1;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.function.Supplier;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** 教师提供的界面。档案、文件、任务和训练仍由本课窗口管理。 */
final class GameView extends JPanel {
    private final JLabel agentInfo = new JLabel();
    private final JLabel playerInfo = new JLabel();
    private final JLabel hint = new JLabel();
    private final JLabel dialogue = new JLabel();
    private final JPanel info = new JPanel(new GridLayout(0, 1));
    private final JLabel allRecords = new JLabel();
    private JScrollPane allRecordsPane;
    private Supplier<? extends Iterable<Agent>> records;
    private final JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final DungeonMap map = new DungeonMap();
    private final CharacterSprite player = new CharacterSprite(2, 4, new Color(0x60d6d1));
    private final CharacterSprite target = new CharacterSprite(8, 2, new Color(0xf8aa66));
    private final CharacterSprite portrait = new CharacterSprite(0, 0, new Color(0xf8aa66));
    private final boolean mapVisible;
    private JLabel archive;
    private Agent agent;
    private JButton trainingAction;
    private final PlayerModel playerModel = new PlayerModel();

    GameView(boolean mapVisible) {
        super(new BorderLayout(8, 8));
        this.mapVisible = mapVisible;
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        setFocusable(mapVisible);
        info.add(agentInfo);
        if (mapVisible) info.add(playerInfo);
        info.add(hint);
        if (mapVisible) info.add(dialogue);
        add(info, BorderLayout.NORTH);
        JPanel footer = new JPanel(new BorderLayout(0, 4));
        footer.add(actions, BorderLayout.NORTH);
        add(footer, BorderLayout.SOUTH);
        if (mapVisible) {
            allRecords.setVerticalAlignment(SwingConstants.TOP);
            allRecordsPane = new JScrollPane(allRecords);
            allRecordsPane.setBorder(BorderFactory.createTitledBorder("全部人物档案"));
            allRecordsPane.setPreferredSize(new Dimension(0, 80));
            allRecordsPane.setVisible(false);
            footer.add(allRecordsPane, BorderLayout.SOUTH);
        }
        add(new JPanel() {
            @Override public Dimension getPreferredSize() {
                return mapVisible ? map.size() : new Dimension(160, 140);
            }

            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (mapVisible) {
                    DungeonViewport.draw(g, getWidth(), getHeight(), map, player, target, agent);
                } else if (agent != null) {
                    Graphics2D copy = (Graphics2D) g.create();
                    copy.translate(getWidth() / 2 - DungeonMap.TILE, 12);
                    copy.scale(2, 2);
                    portrait.draw(copy, agent.getHp() > 0);
                    copy.dispose();
                }
            }
        }, BorderLayout.CENTER);
        if (mapVisible) {
            key(KeyEvent.VK_UP, false, () -> movePlayer(0, -1));
            key(KeyEvent.VK_DOWN, false, () -> movePlayer(0, 1));
            key(KeyEvent.VK_LEFT, false, () -> movePlayer(-1, 0));
            key(KeyEvent.VK_RIGHT, false, () -> movePlayer(1, 0));
            key(KeyEvent.VK_SPACE, true, this::train);
            key(KeyEvent.VK_E, true, () -> dialogue.setText(map.npcDialogue(player)));
            dialogue.setText(map.npcPrompt(player));
            JButton focus = new JButton("控制地图");
            focus.addActionListener(e -> requestFocusInWindow());
            actions.add(focus);
            JButton showAll = new JButton("显示全部");
            showAll.addActionListener(e -> {
                if (records == null) return;
                allRecordsPane.setVisible(true);
                refreshRoster();
                revalidate();
            });
            actions.add(showAll);
        }
        showAgent(null);
    }

    JComponent withCourseTabs(JTabbedPane tabs, Supplier<? extends Iterable<Agent>> records) {
        this.records = records;
        SwingUtilities.invokeLater(this::enlargeMapWindow);
        if (tabs.getTabCount() == 0) return this;
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tabs, this);
        tabs.setMinimumSize(new Dimension(0, 70));
        setMinimumSize(new Dimension(0, 180));
        split.setResizeWeight(0.20);
        SwingUtilities.invokeLater(() -> split.setDividerLocation(0.20));
        return split;
    }

    private void enlargeMapWindow() {
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window == null || !window.isShowing()) return;
        Rectangle bounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        int width = Math.min(bounds.width, Math.max(window.getWidth(), 1100));
        int height = Math.min(bounds.height, Math.max(window.getHeight(), 900));
        if (window.getWidth() != width || window.getHeight() != height) {
            window.setSize(width, height);
            window.setLocationRelativeTo(null);
        }
    }

    private void refreshRoster() {
        if (records != null && allRecordsPane != null && allRecordsPane.isVisible()) {
            allRecords.setText(PlayerModel.rosterText(records.get()));
        }
    }

    private void refreshPlayerModel() {
        player.setArmor(playerModel.armor());
        playerInfo.setText(playerModel.caption());
        refreshRoster();
    }

    void showAgent(Agent current) {
        agent = current;
        playerModel.showAgent(current);
        refreshPlayerModel();
        agentInfo.setText(current == null ? "人物模型：未选中档案"
                : current.getName() + " · 当前 HP " + current.getHp());
        updateHint();
        repaint();
    }

    void enableTraining(JButton action) {
        trainingAction = action;
        updateHint();
    }

    void followStatus(JLabel source) {
        followText(source, "操作结果：");
    }

    void showArchiveSize(int size) {
        if (archive == null) archive = addInfo();
        archive.setText("当前档案：" + size + " 人");
    }

    void followTask(JLabel source) {
        followText(source, "");
    }

    private void followText(JLabel source, String prefix) {
        JLabel mirror = addInfo();
        mirror.setText(prefix + source.getText());
        mirror.setToolTipText(source.getText());
        source.addPropertyChangeListener("text", e -> {
            mirror.setText(prefix + source.getText());
            mirror.setToolTipText(source.getText());
        });
    }

    void followPreview(JTextArea preview) {
        followDocument(preview, text -> "最近一次预览：" + text.length() + " 个字符");
    }

    void followReport(JTextArea report) {
        followDocument(report, text -> "已生成 " + text.lines().filter(line -> !line.isBlank()).count() + " 条报告记录");
    }

    private void followDocument(JTextArea source, java.util.function.Function<String, String> summary) {
        JLabel label = addInfo();
        Runnable refresh = () -> label.setText(summary.apply(source.getText()));
        source.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { refresh.run(); }
            @Override public void removeUpdate(DocumentEvent e) { refresh.run(); }
            @Override public void changedUpdate(DocumentEvent e) { refresh.run(); }
        });
        refresh.run();
    }

    void addCommand(String name, JButton action) {
        JButton shortcut = new JButton(name);
        shortcut.setEnabled(action.isEnabled());
        action.addPropertyChangeListener("enabled", e -> shortcut.setEnabled(action.isEnabled()));
        shortcut.addActionListener(e -> {
            action.doClick(0);
            requestFocusInWindow();
        });
        actions.add(shortcut);
    }

    void followProgress(BoundedRangeModel model) {
        JProgressBar bar = new JProgressBar(model);
        bar.setStringPainted(true);
        info.add(bar);
    }

    private JLabel addInfo() {
        JLabel label = new JLabel();
        info.add(label);
        return label;
    }

    private void key(int code, boolean release, Runnable action) {
        KeyStroke stroke = KeyStroke.getKeyStroke(code, 0, release);
        getInputMap(WHEN_FOCUSED).put(stroke, stroke);
        getActionMap().put(stroke, new AbstractAction() {
            @Override public void actionPerformed(java.awt.event.ActionEvent e) { action.run(); }
        });
    }

    private void movePlayer(int dx, int dy) {
        int x = player.x() + dx;
        int y = player.y() + dy;
        if (map.canMoveTo(x, y) && (agent == null || !target.isAt(x, y))) {
            player.moveTo(x, y);
            dialogue.setText(map.npcPrompt(player));
            updateHint();
            repaint();
        }
    }

    private void train() {
        if (trainingAction != null && agent != null && player.isNextTo(target)) {
            trainingAction.doClick(0);
        }
    }

    private void updateHint() {
        if (!mapVisible) {
            hint.setText("在上方选择档案，观察人物和血量。");
        } else if (trainingAction != null && agent != null && player.isNextTo(target)) {
            hint.setText("已到达训练点，按空格执行「" + trainingAction.getText() + "」。");
        } else {
            hint.setText("先点「控制地图」，再用方向键移动。");
        }
    }
}

package Game_Demo_1;

import java.awt.Color;
import java.awt.Graphics;

// 只负责地图坐标与显示；姓名和血量继续由课程里的 Agent 保存。
final class CharacterSprite {
    private static final Color OUTLINE = new Color(0x202536);
    private static final Color VISOR = new Color(0xd9e4f0);
    private static final Color INACTIVE = new Color(0x8890a6);

    private final Color armor;
    private int x;
    private int y;

    CharacterSprite(int x, int y, Color armor) {
        moveTo(x, y);
        this.armor = armor;
    }

    int x() { return x; }
    int y() { return y; }

    void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    boolean isAt(int x, int y) {
        return this.x == x && this.y == y;
    }

    boolean isNextTo(CharacterSprite other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y) == 1;
    }

    void draw(Graphics g, boolean active) {
        int left = x * DungeonMap.TILE + 7;
        int top = y * DungeonMap.TILE + 6;
        g.setColor(OUTLINE);
        g.fillRect(left + 4, top, 16, 13);
        g.fillRect(left + 1, top + 12, 22, 11);
        g.fillRect(left + 4, top + 22, 6, 4);
        g.fillRect(left + 14, top + 22, 6, 4);
        g.setColor(active ? armor : INACTIVE);
        g.fillRect(left + 6, top + 2, 12, 8);
        g.fillRect(left + 3, top + 14, 18, 7);
        g.setColor(VISOR);
        g.fillRect(left + 7, top + 6, 10, 2);
    }
}

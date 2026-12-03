package Game_Demo_1;

import java.awt.Color;
import java.awt.Graphics;

/** 教师提供的固定 NPC，只处理位置、外观和对话文字。 */
final class MapNpc {
    private static final Color MARK_BORDER = new Color(0x282032);
    private static final Color MARK_LIGHT = new Color(0xffd57f);

    private final CharacterSprite sprite;
    private final String name;
    private final String dialogue;

    MapNpc(int x, int y, Color color, String name, String dialogue) {
        sprite = new CharacterSprite(x, y, color);
        this.name = name;
        this.dialogue = dialogue;
    }

    boolean isAt(int x, int y) {
        return sprite.isAt(x, y);
    }

    boolean isNextTo(CharacterSprite player) {
        return sprite.isNextTo(player);
    }

    String prompt() {
        return "按 E 与" + name + "交谈";
    }

    String talk() {
        return name + "：" + dialogue;
    }

    void draw(Graphics g) {
        sprite.draw(g, true);
        int x = sprite.x() * DungeonMap.TILE + 14;
        int y = sprite.y() * DungeonMap.TILE - 12;
        g.setColor(MARK_BORDER);
        g.fillRect(x, y, 10, 13);
        g.setColor(MARK_LIGHT);
        g.fillRect(x + 4, y + 2, 2, 5);
        g.fillRect(x + 4, y + 9, 2, 2);
    }
}

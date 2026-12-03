package Game_Demo_1;

import java.awt.Color;
import java.awt.Graphics;

// 只负责地图坐标与显示；姓名和血量继续由课程里的 Agent 保存。
final class CharacterSprite {
    private static final int PIXEL = 2;
    private static final Color OUTLINE = new Color(0x191a30);
    private static final Color SHADOW = new Color(0x303246);
    private static final Color VISOR = new Color(0xffebc7);
    private static final Color INACTIVE = new Color(0x818598);
    private static final String[] SPRITE = {
        "......OOOO......",
        "....OOHHHHOO....",
        "...OHHHAAAAAO...",
        "..OHHAAAAAADDO..",
        "..OHAAAVVVVADO..",
        "..OHAVVOVOVADO..",
        "..OHAVVVVVVADO..",
        "...ODAAAAADDO...",
        "....ODDDDODO....",
        "...OOHHAAHOOO...",
        "..OAOHAAAHOADO..",
        "..OOOAAHAAOOOO..",
        "....ODAAADDO....",
        "....ODDOODDO....",
        "...OOOO..OOOO...",
        "................"
    };

    private Color armor;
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

    void setArmor(Color armor) {
        this.armor = armor;
    }

    void draw(Graphics g, boolean active) {
        int left = x * DungeonMap.TILE + 3;
        int top = y * DungeonMap.TILE + 3;
        Color base = active ? armor : INACTIVE;
        Color highlight = base.brighter();
        Color shade = base.darker();
        g.setColor(SHADOW);
        g.fillRect(left + 5, top + 28, 22, 4);
        for (int row = 0; row < SPRITE.length; row++) {
            for (int col = 0; col < SPRITE[row].length(); col++) {
                char pixel = SPRITE[row].charAt(col);
                if (pixel == '.') continue;
                g.setColor(pixelColor(pixel, base, highlight, shade));
                g.fillRect(left + col * PIXEL, top + row * PIXEL, PIXEL, PIXEL);
            }
        }
    }

    private Color pixelColor(char pixel, Color base, Color highlight, Color shade) {
        switch (pixel) {
            case 'A': return base;
            case 'H': return highlight;
            case 'D': return shade;
            case 'V': return VISOR;
            default: return OUTLINE;
        }
    }
}

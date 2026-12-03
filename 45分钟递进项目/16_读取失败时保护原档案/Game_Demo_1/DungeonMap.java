package Game_Demo_1;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

final class DungeonMap {
    static final int TILE = 38;
    private static final String[] TILES = {
        "###################",
        "#.........##......#",
        "#..###............#",
        "#....#....##.###..#",
        "#....#.......#....#",
        "#............#....#",
        "##..###.......###.#",
        "#....#.......#....#",
        "#....#..##.....#..#",
        "#....#......#.....#",
        "#.................#",
        "###################"
    };
    private final MapNpc[] npcs = {
        new MapNpc(12, 2, new Color(0x7dcd83), "巡逻员", "东侧通道沿着火把可以绕回大厅。"),
        new MapNpc(16, 5, new Color(0xe285ad), "档案员", "上方可以新增、查找或删除特工档案。"),
        new MapNpc(4, 8, new Color(0x9e92ee), "地图向导", "从南侧大厅出发，沿走廊可以回到训练区。")
    };
    private static final Color WALL = new Color(0x241d38);
    private static final Color WALL_CAP = new Color(0x53426c);
    private static final Color WALL_LIGHT = new Color(0x8972a2);
    private static final Color WALL_FACE = new Color(0x443456);
    private static final Color MORTAR = new Color(0x31243e);
    private static final Color[] STONE = {
        new Color(0x3c5065), new Color(0x41586b), new Color(0x485971)
    };
    private static final Color GROUT = new Color(0x27364c);
    private static final Color STONE_EDGE = new Color(0x526780);
    private static final Color STONE_CRACK = new Color(0x324258);
    private static final Color EMBER = new Color(0xc75c54);
    private static final Color FLAME = new Color(0xffaa55);
    private static final Color FLAME_CORE = new Color(0xffe697);
    private static final Color METAL = new Color(0x9e7292);

    Dimension size() {
        return new Dimension(TILES[0].length() * TILE, TILES.length * TILE);
    }

    boolean canEnter(int x, int y) {
        return y >= 0 && y < TILES.length && x >= 0 && x < TILES[y].length()
                && TILES[y].charAt(x) == '.';
    }

    boolean canMoveTo(int x, int y) {
        if (!canEnter(x, y)) return false;
        for (MapNpc npc : npcs) {
            if (npc.isAt(x, y)) return false;
        }
        return true;
    }

    void drawNpcs(Graphics g) {
        for (MapNpc npc : npcs) npc.draw(g);
    }

    String npcPrompt(CharacterSprite player) {
        MapNpc npc = nearbyNpc(player);
        return npc == null ? "方向键移动，靠近带「!」的人物后按 E 对话。" : npc.prompt();
    }

    String npcDialogue(CharacterSprite player) {
        MapNpc npc = nearbyNpc(player);
        return npc == null ? "附近没有可以对话的 NPC。" : npc.talk();
    }

    private MapNpc nearbyNpc(CharacterSprite player) {
        for (MapNpc npc : npcs) {
            if (npc.isNextTo(player)) return npc;
        }
        return null;
    }

    void draw(Graphics g) {
        for (int y = 0; y < TILES.length; y++) {
            for (int x = 0; x < TILES[y].length(); x++) {
                if (canEnter(x, y)) {
                    drawFloor(g, x, y);
                } else {
                    drawWall(g, x, y);
                }
            }
        }
    }

    private void drawFloor(Graphics g, int x, int y) {
        int left = x * TILE;
        int top = y * TILE;
        int texture = x * 7 + y * 13 + x * y;
        fill(g, GROUT, left, top, TILE, TILE);
        int split = (texture % 3 - 1) * 4;
        drawStone(g, left + 1, top + 1, 18 + split, 17, texture);
        drawStone(g, left + 20 + split, top + 1, 17 - split, 17, texture + 5);
        drawStone(g, left + 1, top + 19, 18 - split, 18, texture + 2);
        drawStone(g, left + 20 - split, top + 19, 17 + split, 18, texture + 7);
        if (!canEnter(x, y - 1)) {
            fill(g, GROUT, left + 1, top + 1, TILE - 2, 4);
        }
    }

    private void drawStone(Graphics g, int x, int y, int w, int h, int texture) {
        fill(g, STONE[texture % STONE.length], x, y, w, h);
        fill(g, STONE_EDGE, x + 2, y + 1, w - 5, 1);
        fill(g, STONE_CRACK, x + 1, y + h - 1, w - 2, 1);
        if (texture % 5 == 0) {
            fill(g, STONE_CRACK, x + 3, y + 8, 4, 1);
            fill(g, STONE_CRACK, x + 6, y + 9, 4, 2);
        }
    }

    private void drawWall(Graphics g, int x, int y) {
        int left = x * TILE;
        int top = y * TILE;
        fill(g, WALL, left, top, TILE, TILE);
        fill(g, WALL_CAP, left + 1, top + 1, TILE - 2, 12);
        fill(g, WALL_LIGHT, left + 2, top + 2, TILE - 4, 2);
        fill(g, MORTAR, left + 17, top + 5, 2, 7);
        if (!canEnter(x, y + 1)) return;

        fill(g, WALL_FACE, left + 1, top + 14, TILE - 2, 22);
        fill(g, MORTAR, left + 1, top + 25, TILE - 2, 2);
        fill(g, MORTAR, left + 13 + (x % 2) * 10, top + 15, 2, 10);
        fill(g, MORTAR, left + 23 - (x % 2) * 10, top + 27, 2, 9);
        if ((x + y * 2) % 4 == 1) {
            drawTorch(g, left + 19, top + 19);
        }
    }

    private void drawTorch(Graphics g, int x, int y) {
        fill(g, WALL_CAP, x - 9, y + 1, 18, 9);
        fill(g, WALL, x - 4, y + 8, 8, 11);
        fill(g, METAL, x - 2, y + 10, 4, 6);
        fill(g, EMBER, x - 6, y + 1, 12, 8);
        fill(g, FLAME, x - 4, y - 1, 8, 7);
        fill(g, FLAME, x - 1, y - 5, 3, 8);
        fill(g, FLAME_CORE, x - 2, y + 2, 4, 4);
    }

    private static void fill(Graphics g, Color color, int x, int y, int width, int height) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}

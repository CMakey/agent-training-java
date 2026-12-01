package Game_Demo_1;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

final class DungeonMap {
    static final int TILE = 38;
    private static final String[] TILES = {
        "###########",
        "#.........#",
        "#..###....#",
        "#....#....#",
        "#....#....#",
        "#.........#",
        "###########"
    };
    private static final Color WALL = new Color(0x2c3143);
    private static final Color WALL_TOP = new Color(0x505976);
    private static final Color FLOOR = new Color(0x535c71);
    private static final Color FLOOR_EDGE = new Color(0x414a60);

    Dimension size() {
        return new Dimension(TILES[0].length() * TILE, TILES.length * TILE);
    }

    boolean canEnter(int x, int y) {
        return y >= 0 && y < TILES.length && x >= 0 && x < TILES[y].length()
                && TILES[y].charAt(x) == '.';
    }

    void draw(Graphics g) {
        for (int y = 0; y < TILES.length; y++) {
            for (int x = 0; x < TILES[y].length(); x++) {
                int left = x * TILE;
                int top = y * TILE;
                boolean floor = canEnter(x, y);
                g.setColor(floor ? FLOOR_EDGE : WALL);
                g.fillRect(left, top, TILE, TILE);
                g.setColor(floor ? FLOOR : WALL_TOP);
                g.fillRect(left + 1, top + 1, TILE - 2, floor ? TILE - 2 : 12);
            }
        }
    }
}

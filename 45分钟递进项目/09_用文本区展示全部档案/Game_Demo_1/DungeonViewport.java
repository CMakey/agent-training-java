package Game_Demo_1;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

/** 等比铺满可用空间，地图位置只取决于窗口尺寸。 */
final class DungeonViewport {
    private static final Color BACKGROUND = new Color(0x241d38);

    static void draw(Graphics graphics, int width, int height, DungeonMap map, CharacterSprite player,
                     CharacterSprite target, Agent agent) {
        if (width <= 0 || height <= 0) return;
        Graphics2D drawing = (Graphics2D) graphics.create();
        drawing.setColor(BACKGROUND);
        drawing.fillRect(0, 0, width, height);
        Dimension size = map.size();
        double scale = scaleFor(width, height, size);
        drawing.translate((width - size.width * scale) / 2, (height - size.height * scale) / 2);
        drawing.scale(scale, scale);
        map.draw(drawing);
        map.drawNpcs(drawing);
        player.draw(drawing, true);
        if (agent != null) target.draw(drawing, agent.getHp() > 0);
        drawing.dispose();
    }

    static double scaleFor(int width, int height, Dimension size) {
        return Math.min((double) width / size.width, (double) height / size.height);
    }
}

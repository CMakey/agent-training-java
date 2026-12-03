package Game_Demo_1;

import java.awt.Color;
import java.util.Map;
import java.util.WeakHashMap;

/** 教师提供的外观模型。每份档案在本次运行中有自己的颜色。 */
final class PlayerModel {
    static final Color DEFAULT_ARMOR = new Color(0x94a4ab);
    private static final int[] PALETTE = {
        0x60d6d1, 0xd26eac, 0x8493f3, 0x91cb62, 0xe3c45b, 0xd97962,
        0x5daff0, 0xb68aef, 0x58bf93, 0xda82db, 0x76c1dc, 0xec9277
    };

    private final Map<Agent, Color> colors = new WeakHashMap<>();
    private int nextPaletteIndex;
    private int nextColorIndex;
    private Agent agent;

    void showAgent(Agent current) {
        agent = current;
        if (current != null) colors.computeIfAbsent(current, unused -> allocateColor());
    }

    Color armor() {
        return agent == null ? DEFAULT_ARMOR : colors.get(agent);
    }

    String caption() {
        return agent == null ? "玩家模型：默认外观" : "玩家模型：" + agent.getName();
    }

    static String rosterText(Iterable<Agent> agents) {
        StringBuilder text = new StringBuilder("<html>");
        boolean empty = true;
        for (Agent agent : agents) {
            empty = false;
            String name = agent.getName().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
            text.append(name).append("　·　HP ").append(agent.getHp()).append("<br>");
        }
        return empty ? "暂无人物档案。" : text.append("</html>").toString();
    }

    private Color allocateColor() {
        if (nextPaletteIndex < PALETTE.length) return new Color(PALETTE[nextPaletteIndex++]);
        while (nextColorIndex < 0x1000000) {
            // 奇数乘积在 24 位范围内不会重复，再略过低对比色与保留色。
            int rgb = (nextColorIndex++ * 0x9e3779) & 0xffffff;
            Color candidate = new Color(rgb);
            float[] hsb = Color.RGBtoHSB(candidate.getRed(), candidate.getGreen(), candidate.getBlue(), null);
            if (hsb[1] >= 0.35f && hsb[2] >= 0.60f && !reserved(rgb)) return candidate;
        }
        throw new IllegalStateException("没有可分配的玩家颜色");
    }

    private boolean reserved(int rgb) {
        if (rgb == 0xf8aa66 || rgb == (DEFAULT_ARMOR.getRGB() & 0xffffff)) return true;
        for (int color : PALETTE) if (rgb == color) return true;
        return false;
    }
}

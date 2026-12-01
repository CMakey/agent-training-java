package Game_Demo_1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class SupportedAgentFile09 {
    public static void save(ArrayList<Agent> agents) throws IOException {
        String text = "";
        // 每个特工一行，姓名和血量之间用Tab分开。
        for (Agent a : agents) {
            text = text + a.getName() + "\t" + a.getHp() + "\n";
        }
        Files.writeString(Path.of("agents.txt"), text, StandardCharsets.UTF_8);
    }

    public static ArrayList<Agent> load() throws IOException {
        // 先读成候选列表；全部成功后才交给窗口使用。
        ArrayList<Agent> loaded = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("agents.txt"), StandardCharsets.UTF_8)) {
            String[] parts = line.split("\t", -1);
            if (parts.length != 2 || parts[0].trim().isEmpty()) {
                throw new IOException("每行应为姓名、Tab、血量");
            }
            int hp;
            try {
                hp = Integer.parseInt(parts[1]);
            } catch (NumberFormatException ex) {
                throw new IOException("文件里的血量不是整数");
            }
            if (hp < 0 || hp > 300) {
                throw new IOException("文件血量必须在0到300");
            }
            // TODO：把本行通过校验的数据保存到本次读取结果中。
            // 自检：三行合法数据应得到三个对象；坏行不能造成部分替换。
        }
        return loaded;
    }
}

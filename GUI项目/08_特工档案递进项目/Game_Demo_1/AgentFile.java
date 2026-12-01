package Game_Demo_1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class AgentFile {
    public static void save(ArrayList<Agent> agents) throws IOException {
        String text = "";
        // 每个特工一行，姓名和血量之间用Tab分开。
        for (Agent a : agents) {
            text = text + a.getName() + "\t" + a.getHp() + "\n";
        }
        Files.writeString(Path.of("agents.txt"), text, StandardCharsets.UTF_8);
    }
}

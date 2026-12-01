package Game_Demo_1;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

// 教师提供的本机服务。学生不要求编写服务器，运行它即可离线学习真实HTTP。
public class DemoTaskServer {
    public static HttpServer start(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/task", exchange -> {
            String query = String.valueOf(exchange.getRequestURI().getQuery());
            if (query.contains("slow")) {
                try { Thread.sleep(1200); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            }
            if (query.contains("timeout")) {
                try { Thread.sleep(3800); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            }
            int status = query.contains("error") ? 503 : 200;
            // 教师用的可复现输入：空正文和带不同伤害的合法任务。
            String body = query.contains("bad") ? "错误任务|不是数字"
                    : query.contains("empty=1") ? ""
                    : query.contains("variant=1") ? "平衡训练|35" : "障碍训练|20";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
            exchange.sendResponseHeaders(status, bytes.length);
            try (var output = exchange.getResponseBody()) { output.write(bytes); }
        });
        server.start();
        return server;
    }

    public static void main(String[] args) throws IOException {
        start(18080);
        System.out.println("本机任务接口：http://127.0.0.1:18080/task");
        System.out.println("教学响应：障碍训练|20；按Ctrl+C结束服务。");
    }
}

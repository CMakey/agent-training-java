package Game_Demo_1;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class PracticeTaskApi10 {
    public static TrainingTask fetch(String url) throws IOException, InterruptedException {
        // 请求外壳可照模板使用，先认清URL、GET、状态码和正文。
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(2)).build();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(3)).GET().build();
        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (false) { // TODO：响应状态不是200时应拒绝
            throw new IOException("HTTP状态：" + response.statusCode());
        }
        // 教学协议只有两个字段，不是JSON：障碍训练|20
        String[] parts = response.body().trim().split("\\|", -1);
        if (parts.length != 2 || parts[0].trim().isEmpty()) {
            throw new IOException("任务格式应为任务名|伤害");
        }
        int damage;
        try {
            damage = Integer.parseInt(parts[1]);
        } catch (NumberFormatException ex) {
            throw new IOException("任务伤害不是整数");
        }
        if (damage <= 0 || damage > 100) {
            throw new IOException("任务伤害必须在1到100");
        }
        return null; // TODO：用校验过的任务名和damage返回任务对象。
    }
}

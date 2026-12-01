package Game_Demo_1;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.nio.charset.StandardCharsets;
public class TaskApi {
    // 教师提供请求外壳；学生先认清url、状态码和正文。
    public static HttpResponse<String> request(String url) throws Exception {
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(3)).GET().build();
        return client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static TrainingTask parse(String text) {
        String[] parts = text.trim().split("\\|", -1);
        if (parts.length != 2 || parts[0].trim().isEmpty())
            throw new IllegalArgumentException("应为任务名|伤害");
        int damage = Integer.parseInt(parts[1].trim());
        if (damage < 1 || damage > 100) throw new IllegalArgumentException("伤害必须在1到100");
        return new TrainingTask(parts[0].trim(), damage);
    }
    public static TrainingTask fetch(String url) throws Exception {
        HttpResponse<String> response = request(url);
        if (response.statusCode() != 200) throw new java.io.IOException("HTTP状态：" + response.statusCode());
        return parse(response.body());
    }
}

import java.net.URI;
import java.net.http.*;
public class TestTnde {
    public static void main(String[] args) throws Exception {
        var client = HttpClient.newHttpClient();

        var request = HttpRequest.newBuilder()
            .uri(URI.create("http://192.168.1.131:1323/api/login"))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(
                "{\"username\":\"kadistest\",\"password\":\"j4t1mprov\"}"
            ))
            .build();

        var response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("STATUS = " + response.statusCode());
        System.out.println("BODY = " + response.body());
    }
}

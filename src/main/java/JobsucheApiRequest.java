import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// hat nicht funktioniert
public class JobsucheApiRequest {
    public static void main(String[] args) {

        // httpClient erstellen
        HttpClient httpClient = HttpClient.newHttpClient();

        // url definieren an die request gesendet werden soll
        URI uri = URI.create("https://rest.arbeitsagentur.de/jobboerse/jobsuche-service/pc/v4/jobs");

        // httpRequest mit get oder post methode erstellen
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .header("Content-Type", "X-API-Key")
                .GET()
                .build();

        // get anfrage senden und Antwort erhalten
        try {

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response.body());

        } catch (Exception e) {
            e.fillInStackTrace();
        }

    }
}

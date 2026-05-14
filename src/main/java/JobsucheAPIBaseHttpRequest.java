import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class JobsucheAPIBaseHttpRequest {
    public static void main(String[] args) {
        final String apiKey = "jobboerse-jobsuche";
        final String apiBaseURL = "https://rest.arbeitsagentur.de/jobboerse/jobsuche-service/";
        final String jobURL = "pc/v4/jobs";

        // httprequest an api
        HttpURLConnection conn;
        BufferedReader reader = null;

        String city = URLEncoder.encode("Passau");
        String jobName = URLEncoder.encode("Java");

        StringBuffer queryURL = new StringBuffer();
        queryURL.append(apiBaseURL + jobURL);

        queryURL.append("?wo=" + city + "&was=" + jobName);

        try {
            // ohne Proxy
            //HttpClient httpClient = HttpClient.newBuilder().build();

            // mit Proxy
            HttpClient httpClient = HttpClient.newBuilder()
                    .proxy(ProxySelector.of(
                            new InetSocketAddress("172.22.1.1", 3128)
                    )).build();



            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(queryURL.toString()))
                    .header("X-API-Key", apiKey)
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:133.0) Gecko/20100101 Firefox/133.0")
                    .GET().build();

            //httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body).thenAccept(System.out::println).join();
            String response = httpClient.send(request, HttpResponse.BodyHandlers.ofString()).body();
            // System.out.println(response);


            // Gson Objekt erstellen
            Gson gson = new Gson();

            ApiResponse rsp = gson.fromJson(response, ApiResponse.class);

            List<Stellenangebot> stellen = rsp.getStellenangebote();


            for (Stellenangebot angebot : stellen) {
                Arbeitsort ort = angebot.getArbeitsort();

                System.out.println("Titel: " + angebot.getTitel());
                System.out.println("Beruf: " + angebot.getBeruf());
                System.out.println("Arbeitgeber: " + angebot.getArbeitgeber());
                System.out.println("Ort: " + ort.getOrt());

                System.out.println();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

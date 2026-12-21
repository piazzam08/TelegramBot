package com.scuola.telegram.ASteven;
import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;
    public class StevenApi {
        private static final String BASE_URL = "https://steven-universe.fandom.com/api.php";
        private  final HttpClient httpClient;
        private final Gson gson;
        public StevenApi() {
            this.httpClient = HttpClient.newHttpClient();
            this.gson = new Gson();
        }
        public WikiPage getGemmaOrPage(String query) throws IOException, InterruptedException {
            if (query == null || query.isBlank()) {
                return null;
            }

            String encodedTitle = URLEncoder.encode(query.trim(), StandardCharsets.UTF_8);
            String url = BASE_URL
                    + "?action=query"
                    + "&prop=extracts|pageimages"
                    + "&exintro=true"
                    + "&explaintext=true"
                    + "&piprop=thumbnail"
                    + "&pithumbsize=600"
                    + "&redirects=1"
                    + "&format=json"
                    + "&titles=" + encodedTitle;

            HttpRequest request = HttpRequest.newBuilder()
                    .GET()
                    .uri(URI.create(url))
                    .header("User-Agent", "StevenUniverseTelegramBot/1.0 (TPSIT School Project)")
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException("Errore HTTP durante la chiamata API: " + response.statusCode());
            }

            WikiResponse wikiResponse = gson.fromJson(response.body(), WikiResponse.class);
            if (wikiResponse == null || wikiResponse.query() == null || wikiResponse.query().pages() == null) {
                return null;
            }

            Map<String, WikiPage> pages = wikiResponse.query().pages();
            if (pages.isEmpty()) {
                return null;
            }

            WikiPage page = pages.values().iterator().next();
            if (page.pageid() <= 0) {
                return null;
            }

            return page;
        }
    }


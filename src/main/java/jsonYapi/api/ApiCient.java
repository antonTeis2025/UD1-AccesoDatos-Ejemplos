package jsonYapi.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jsonYapi.models.Squad;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiCient {
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();

    public List<Squad> getAll(String apiURL) throws IOException, InterruptedException {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(apiURL))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> res = httpClient.send(
                req,
                HttpResponse.BodyHandlers.ofString()
        );

        if (res.statusCode() == 200) {
            return mapper.readValue(
                    res.body(),
                    new TypeReference<List<Squad>>() {
                    }
            );
        } else {
            throw new IOException("No se pudo parsear la respuesta");
        }
    }
}

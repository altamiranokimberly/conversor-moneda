import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConsultaConversion {

    private static final String API_KEY = "";//poner tu api key

    public double obtenerTasa(String base, String destino) throws Exception {

        String direccion = "https://v6.exchangerate-api.com/v6/"
                + API_KEY + "/pair/" + base + "/" + destino;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser
                .parseString(response.body())
                .getAsJsonObject();

        return json.get("conversion_rate").getAsDouble();
    }
}
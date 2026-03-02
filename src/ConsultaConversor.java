import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaConversor {

    public JsonArray traerMonedas()  {
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/b7c9583f1ac90fcde2a6aef7/codes");
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();
        try {
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            JsonObject json = JsonParser
                    .parseString(response.body())
                    .getAsJsonObject();
            return json.getAsJsonArray("supported_codes");
        }catch ( IOException | InterruptedException e ){
            System.out.println(e.getMessage());
            throw new RuntimeException("Problema al traer las películas");
        }
    }

    public Conversor buscaConvertir(String monedaBase, String monedaOrigen, Double monto){
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/b7c9583f1ac90fcde2a6aef7/pair/"+monedaBase+"/"+monedaOrigen+"/"+monto);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Conversor.class);
        } catch (Exception e) {
            throw new RuntimeException("No encontré esa película.");
        }
    }
}

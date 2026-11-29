import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WeatherService {
    private HttpClient client;

    public WeatherService() {
        this.client = HttpClient.newHttpClient();
    }

    public String getWeather(double latitude, double longitude) {
        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + longitude + "&current=temperature_2m&temperature_unit=fahrenheit";

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return response.body();
            }

            IO.println("Weather request failed.");

        } catch (IOException e) {
            IO.println("Unable to retrieve weather.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return null;
    }

    public double getTemperature(double latitude, double longitude) {
        String json = getWeather(latitude, longitude);

        if (json == null) {
            return Double.NaN;
        }

        JsonObject data = JsonParser.parseString(json).getAsJsonObject();

        JsonObject current = data.getAsJsonObject("current");

        double temperature = current.get("temperature_2m").getAsDouble();

        return temperature;
    }
}
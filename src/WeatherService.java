import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * Retrieves current weather data from the Open-Meteo API
 * and extracts the temperature for fragrance recommendations.
 */
public class WeatherService {
    private HttpClient client;

    /**
     * Initializes the HTTP client used to send weather requests.
     */
    public WeatherService() {
        this.client = HttpClient.newHttpClient();
    }

    /**
     * Retrieves current weather data for a given location
     * using the Open-Meteo API.
     *
     * @param latitude the latitude of the location
     * @param longitude the longitude of the location
     * @return the weather data as a JSON string, or null if the request fails
     */
    public String getWeather(double latitude, double longitude) {

        /* Build the API URL using the location and request temperature in Fahrenheit. */
        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + longitude + "&current=temperature_2m&temperature_unit=fahrenheit";

        /* Create an HTTP GET request to retrieve weather data. */
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

        try {
            /* Send the request and receive the response as a String. */
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Status code 200 means a successful HTTP request.
            if (response.statusCode() == 200) {
                return response.body();
            }

            IO.println("Weather request failed.");

        } catch (IOException e) {
            IO.println("Unable to retrieve weather.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        /* Return null if weather data could not be retrieved. */
        return null;
    }

    /**
     * Extracts the current temperature from the weather API's JSON response.
     *
     * @param latitude the latitude of the location
     * @param longitude the longitude of the location
     * @return the current temperature in Fahrenheit, or NaN if weather retrieval fails
     */
    public double getTemperature(double latitude, double longitude) {
        String json = getWeather(latitude, longitude);

        /* Return NaN if weather data is unavailable. */
        if (json == null) {
            return Double.NaN;
        }

        /* Extract the temperature and convert it into a double. */
        JsonObject data = JsonParser.parseString(json).getAsJsonObject();
        JsonObject current = data.getAsJsonObject("current");

        double temperature = current.get("temperature_2m").getAsDouble();

        return temperature;
    }
}
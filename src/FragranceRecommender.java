import java.util.ArrayList;

/**
 * Recommends fragrances based on the current temperature,
 * suitable seasons, and the user's personal rankings.
 */
public class FragranceRecommender {

    /**
     * Determines which fragrance seasons are suitable
     * for the current outside temperature.
     *
     * @param temperature the current temperature in Fahrenheit
     * @return a list of suitable seasons
     */
    public ArrayList<String> getSuitableSeasons(double temperature) {
        ArrayList<String> seasons = new ArrayList<>();

        if (temperature < 40) {
            seasons.add("winter");
        } else if (temperature < 60) {
            seasons.add("winter");
            seasons.add("fall");
        } else if (temperature < 80) {
            seasons.add("spring");
        } else {
            seasons.add("summer");
        }

        return seasons;
    }

    /**
     * Finds the highest-ranked fragrance that matches the
     * suitable seasons for the current temperature.
     *
     * @param shelf the user's fragrance collection manager
     * @param temperature the current temperature in Fahrenheit
     * @return the recommended fragrance, or null if no suitable
     *         fragrance exists or the temperature is unavailable
     */
    public Fragrance recommendFragrance(FragranceManager shelf, double temperature) {
        // Prevents recommendations when weather data is unavailable.
        if (Double.isNaN(temperature)) {
            return null;
        }

        // Search fragrances in ranking order to prioritize the user's favorites.
        ArrayList<String> suitableSeasons = getSuitableSeasons(temperature);
        for (Fragrance fragrance : shelf.getSortedFragrances()) {
            ArrayList<String> fragranceSeasons = fragrance.getSeasons();

            // Return the first matching fragrance because the list is sorted by rank.
            for(int i = 0; i < suitableSeasons.size(); i++) {
                if(fragranceSeasons.contains(suitableSeasons.get(i))) {
                    return fragrance;
                }
            }
        }
        return null;
    }
}

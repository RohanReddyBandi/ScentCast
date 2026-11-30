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
     * Recommends a fragrance based on temperature without
     * filtering by occasion.
     *
     * @param shelf the user's fragrance collection
     * @param temperature the current temperature in Fahrenheit
     * @return the recommended fragrance, or null if no match exists
     */
    public Fragrance recommendFragrance(FragranceManager shelf, double temperature) {
        return recommendFragrance(shelf, temperature, "");
    }

    /**
     * Recommends a fragrance based on temperature, occasion, and rank.
     *
     * @param shelf the user's fragrance collection
     * @param temperature the current temperature in Fahrenheit
     * @param occasion the desired occasion
     * @return the recommended fragrance, or null if no match exists
     */
    public Fragrance recommendFragrance(FragranceManager shelf, double temperature, String occasion) {
        if (Double.isNaN(temperature)) {
            return null;
        }

        ArrayList<String> suitableSeasons = getSuitableSeasons(temperature);

        for (Fragrance fragrance : shelf.getSortedFragrances()) {

            /* Skip fragrances that do not match the desired occasion. */
            if (!occasion.isBlank() && !fragrance.getOccasions().contains(occasion.toLowerCase().trim())) {
                continue;
            }

            /* Check if the fragrance also matches the weather. */
            for (String season : suitableSeasons) {
                if (fragrance.getSeasons().contains(season)) {
                    return fragrance;
                }
            }
        }

        return null;
    }
}

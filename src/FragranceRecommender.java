import java.util.ArrayList;

public class FragranceRecommender {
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

    public Fragrance recommendFragrance(FragranceManager shelf, double temperature) {
        if (Double.isNaN(temperature)) {
            return null;
        }

        ArrayList<String> suitableSeasons = getSuitableSeasons(temperature);

        for (Fragrance fragrance : shelf.getSortedFragrances()) {
            ArrayList<String> fragranceSeasons = fragrance.getSeasons();

            for(int i = 0; i < suitableSeasons.size(); i++) {
                if(fragranceSeasons.contains(suitableSeasons.get(i))) {
                    return fragrance;
                }
            }
        }
        return null;
    }
}

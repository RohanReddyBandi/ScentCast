import java.util.ArrayList;

/**
 * Represents an individual fragrance in the user's collection.
 * Stores its name, price, rank, and suitable seasons.
 */
public class Fragrance {
    private ArrayList<String> occasions;
    private String name;
    private double price;
    private int rank;
    private ArrayList<String> seasons;

    /**
     * Creates a new fragrance with its name, price, and first suitable season.
     * New fragrances are unranked by default.
     *
     * @param name the name of the fragrance
     * @param price the price of the fragrance
     * @param season the first suitable season
     */
    public Fragrance(String name, double price, String season) {
        this.name = name;
        this.price = price;
        this.seasons = new ArrayList<>();
        /* store seasons in lowercase for consistency. */
        this.seasons.add(season.toLowerCase());
        this.rank = 0;
        this.occasions = new ArrayList<>();
    }

    /**
     * Removes a season from the fragrance's list of suitable seasons.
     *
     * @param season the season to remove
     */
    public void removeSeason(String season) {
        seasons.remove(season.toLowerCase());
    }

    /**
     * Returns the name of the fragrance.
     *
     * @return the fragrance name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the price of the fragrance.
     *
     * @return the fragrance price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the current rank of the fragrance.
     * A rank of zero represents an unranked fragrance.
     *
     * @return the fragrance rank
     */
    public int getRank() {
        return rank;
    }

    /**
     * Returns a copy of the fragrance's suitable seasons.
     *
     * @return a list of suitable seasons
     */
    public ArrayList<String> getSeasons() {
        /* Return a copy as to not mess with the original list. */
        return new ArrayList<>(seasons);
    }

    /**
     * Updates the name of the fragrance.
     *
     * @param name the new fragrance name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the price of the fragrance.
     *
     * @param price the new fragrance price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Updates the fragrance's rank if the provided rank is nonnegative.
     *
     * @param rank the new fragrance rank
     */
    public void setRank(int rank) {
        if (rank >= 0) {
            this.rank = rank;
        }
    }

    /**
     * Adds a season to the fragrance if it is not already present.
     *
     * @param season the season to add
     */
    public void addSeason(String season) {
        if (!seasons.contains(season.toLowerCase())) {
            seasons.add(season.toLowerCase());
        }
    }

    /**
     * Returns a copy of the fragrance's suitable occasions.
     *
     * @return a list of occasions
     */
    public ArrayList<String> getOccasions() {
        return new ArrayList<>(occasions);
    }

    /**
     * Adds an occasion if it is not already present.
     *
     * @param occasion the occasion to add
     */
    public void addOccasion(String occasion) {
        if (!occasions.contains(occasion.toLowerCase())) {
            occasions.add(occasion.toLowerCase());
        }
    }

    /**
     * Removes an occasion from the fragrance.
     *
     * @param occasion the occasion to remove
     */
    public void removeOccasion(String occasion) {
        occasions.remove(occasion.toLowerCase());
    }

    /**
     * Creates a readable representation of the fragrance,
     * including its name, price, rank, and suitable seasons.
     *
     * @return a formatted string containing the fragrance's information
     */
    @Override
    public String toString() {
        String rankText = String.valueOf(rank);

        /* Rank fragrance as Unrnked instead of 0. */
        if (rank == 0) {
            rankText = "Unranked";
        }

        /* Format the price to two decimal places and separate seasons with commas. */
        return String.format("Name: %s | Price: $%.2f | Rank: %s | Seasons: %s | Occasions: %s",
                name, price, rankText, String.join(", ", seasons),
                String.join(", ", occasions));
    }

}

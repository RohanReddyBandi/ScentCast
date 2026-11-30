import java.util.ArrayList;
import java.util.Comparator;

/**
 * Manages the user's fragrance collection.
 * Handles adding, removing, searching, ranking, and sorting fragrances.
 */
public class FragranceManager {
    private ArrayList<Fragrance> shelf;

    /**
     * Initializes an empty fragrance collection.
     */
    public FragranceManager() {
        this.shelf = new ArrayList<>();
    }

    /**
     * Adds a fragrance to the collection.
     *
     * @param fragrance the fragrance to add
     */
    public void addFragrance(Fragrance fragrance) {
        shelf.add(fragrance);
    }

    /**
     * Returns a copy of the fragrance collection to prevent
     * direct modification of the original list.
     *
     * @return a copy of the fragrance list
     */
    public ArrayList<Fragrance> getFragrances() {
        return new ArrayList<>(shelf);
    }

    /**
     * Searches the collection for a fragrance by name,
     * ignoring differences in capitalization.
     *
     * @param name the name of the fragrance to find
     * @return the matching fragrance, or null if not found
     */
    public Fragrance findFragrance(String name) {
        for (Fragrance fragrance : shelf) {
            if (fragrance.getName().equalsIgnoreCase(name)) {
                return fragrance;
            }
        }
        return null;
    }

    /**
     * Removes a fragrance from the collection and adjusts the remaining
     * rankings to prevent gaps.
     *
     * @param name the name of the fragrance to remove
     * @return true if successfully removed, false if not found
     */
    public boolean removeFragrance(String name) {
        Fragrance fragrance = findFragrance(name);
        if (fragrance == null) {
            return false;
        }

        /* Store the fragrance's rank before removing it. */
        int removedRank = fragrance.getRank();
        shelf.remove(fragrance);
        /* Only adjust rankings if the removed fragrance was ranked. */
        if (removedRank > 0) {
            for (int i = 0; i < shelf.size(); i++) {
                if (shelf.get(i).getRank() > removedRank) {
                    shelf.get(i).setRank(shelf.get(i).getRank() - 1);
                }
            }
        }
        return true;
    }

    /**
     * Determines the highest valid rank that can be assigned
     * to a fragrance based on the number of ranked fragrances.
     *
     * @param fragrance the fragrance being ranked
     * @return the maximum valid rank
     */
    public int getMaxRank(Fragrance fragrance) {
        int rankedCount = 0;
        for (Fragrance frag : shelf) {
            if (frag.getRank() > 0) {
                rankedCount++;
            }
        }

        if (fragrance.getRank() == 0) {
            rankedCount++;
        }
        return rankedCount;
    }

    /**
     * Assigns or updates a fragrance's rank while adjusting other
     * fragrances to maintain consecutive rankings without duplicates.
     *
     * @param name the name of the fragrance to rank
     * @param rank the desired rank
     * @return true if successfully ranked, false if the fragrance
     *         is not found or the requested rank is invalid
     */
    public boolean rankFragrance(String name, int rank) {
        Fragrance selected = findFragrance(name);

        if (selected == null) {
            return false;
        }

        if (rank < 1 || rank > getMaxRank(selected)) {
            return false;
        }

        int oldRank = selected.getRank();

        for (Fragrance fragrance : shelf) {
            if (fragrance == selected) {
                continue;
            }

            int currentRank = fragrance.getRank();

            if (oldRank == 0) {
                if (currentRank >= rank) {
                    fragrance.setRank(currentRank + 1);
                }
            } else if (rank < oldRank) {
                if (currentRank >= rank && currentRank < oldRank) {
                    fragrance.setRank(currentRank + 1);
                }
            } else if (rank > oldRank) {
                if (currentRank > oldRank && currentRank <= rank) {
                    fragrance.setRank(currentRank - 1);
                }
            }
        }

        selected.setRank(rank);
        return true;
    }

    /**
     * Returns the fragrance collection sorted by rank in ascending order,
     * with unranked fragrances appearing at the end.
     *
     * @return a sorted copy of the fragrance collection
     */
    public ArrayList<Fragrance> getSortedFragrances() {
        ArrayList<Fragrance> sortedShelf = new ArrayList<>(shelf);

        sortedShelf.sort(Comparator.comparingInt(fragrance -> {
            if (fragrance.getRank() == 0) {
                return Integer.MAX_VALUE;
            }
            return fragrance.getRank();
        }));

        return sortedShelf;
    }
}
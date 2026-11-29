import java.util.ArrayList;
import java.util.Comparator;

public class FragranceManager {
    private ArrayList<Fragrance> shelf;

    public FragranceManager() {
        this.shelf = new ArrayList<>();
    }

    public void addFragrance(Fragrance fragrance) {
        shelf.add(fragrance);
    }

    public ArrayList<Fragrance> getFragrances() {
        return new ArrayList<>(shelf);
    }

    public Fragrance findFragrance(String name) {
        for (Fragrance fragrance : shelf) {
            if (fragrance.getName().equalsIgnoreCase(name)) {
                return fragrance;
            }
        }
        return null;
    }

    public boolean removeFragrance(String name) {
        Fragrance fragrance = findFragrance(name);
        if (fragrance == null) {
            return false;
        }

        int removedRank = fragrance.getRank();
        shelf.remove(fragrance);
        if (removedRank > 0) {
            for (int i = 0; i < shelf.size(); i++) {
                if (shelf.get(i).getRank() > removedRank) {
                    shelf.get(i).setRank(shelf.get(i).getRank() - 1);
                }
            }
        }
        return true;
    }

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
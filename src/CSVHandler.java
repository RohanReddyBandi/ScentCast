import java.io.*;
import java.util.ArrayList;

/**
 * Handles saving and loading the fragrance collection using a CSV file.
 * Allows fragrances and their rankings to persist between sessions.
 */
public class CSVHandler {
    private String fileName;

    /**
     * Initializes the CSV handler with the specified file name.
     *
     * @param fileName the name of the CSV file used for storage
     */
    public CSVHandler(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Saves the entire fragrance collection to the CSV file,
     * replacing any previously saved data.
     *
     * @param fragrances the list of fragrances to save
     */
    public void saveFragrances(ArrayList<Fragrance> fragrances) {
        try (PrintWriter pw = new PrintWriter(fileName)) {
            pw.println("name,price,rank,seasons,occasions");

            /* Convert each fragrance into a row of CSV data. */
            for (Fragrance fragrance : fragrances) {
                String name = fragrance.getName();
                double price = fragrance.getPrice();
                int rank = fragrance.getRank();
                String occasions = String.join(";", fragrance.getOccasions());

                /* Separate seasons with semicolons to avoid interfering with the commas used to separate CSV columns. */
                String seasons = String.join(";", fragrance.getSeasons());
                pw.println(name+","+price+","+rank+","+seasons+","+occasions);
            }

        } catch (IOException e) {
            IO.println("Error saving fragrances.");
        }
    }

    /**
     * Loads previously saved fragrances from the CSV file
     * and reconstructs their objects with their original attributes.
     *
     * @return a list of fragrances retrieved from the CSV file
     */
    public ArrayList<Fragrance> loadFragrances() {
        ArrayList<Fragrance> fragrances = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine();

            String line;

            /* Convert each value back into its appropriate data type till the file ends. */
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                String name = parts[0];
                double price = Double.parseDouble(parts[1]);
                int rank = Integer.parseInt(parts[2]);
                String[] seasons = parts[3].split(";");

                Fragrance fragrance = new Fragrance(name, price, seasons[0]);
                for (int i = 1; i < seasons.length; i++) {
                    fragrance.addSeason(seasons[i]);
                }
                fragrance.setRank(rank);

                /* Load occasions if the CSV row contains an occasion column. */
                if (parts.length > 4 && !parts[4].isBlank()) {
                    String[] occasions = parts[4].split(";");

                    for (String occasion : occasions) {
                        fragrance.addOccasion(occasion.trim());
                    }
                }
                fragrances.add(fragrance);
            }

        } catch (FileNotFoundException e) {
            IO.println("No saved collection found.");
        } catch (IOException e) {
            IO.println("Error loading fragrances.");
        }

        return fragrances;
    }
}
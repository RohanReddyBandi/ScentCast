import java.io.*;
import java.util.ArrayList;

public class CSVHandler {
    private String fileName;

    public CSVHandler(String fileName) {
        this.fileName = fileName;
    }

    public void saveFragrances(ArrayList<Fragrance> fragrances) {
        try (PrintWriter pw = new PrintWriter(fileName)) {
            pw.println("name,price,rank,seasons");

            for (Fragrance fragrance : fragrances) {
                String name = fragrance.getName();
                double price = fragrance.getPrice();
                int rank = fragrance.getRank();
                String seasons = String.join(";", fragrance.getSeasons());
                pw.println(name+","+price+","+rank+","+seasons);
            }

        } catch (IOException e) {
            IO.println("Error saving fragrances.");
        }
    }

    public ArrayList<Fragrance> loadFragrances() {
        ArrayList<Fragrance> fragrances = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0];
                double price = Double.parseDouble(parts[1]);
                int rank = Integer.parseInt(parts[2]);
                String[] seasons = parts[3].split(";");

                Fragrance fragrance = new Fragrance(name, price, seasons[0]);
                for (int i = 1; i < seasons.length; i++) {
                    fragrance.addSeason(seasons[i]);
                }
                fragrance.setRank(rank);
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
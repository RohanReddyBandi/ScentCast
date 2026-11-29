import java.util.Scanner;

public class Main {
    void main() {
        Scanner scanner = new Scanner(System.in);
        FragranceManager shelf = new FragranceManager();

        WeatherService weather = new WeatherService();
        FragranceRecommender recommender = new FragranceRecommender();

        CSVHandler csv = new CSVHandler("fragrances.csv");
        for (Fragrance fragrance : csv.loadFragrances()) {
            shelf.addFragrance(fragrance);
        }

        boolean running = true;
        while (running) {
            IO.println("Welcome to ScentCast!");
            IO.println("______________________________");
            IO.println("1. Add fragrance");
            IO.println("2. View fragrances");
            IO.println("3. Remove fragrance");
            IO.println("4. Rank fragrance");
            IO.println("5. View ranked fragrances");
            IO.println("6. Recommend fragrance");
            IO.println("7. Quit");
            IO.println("______________________________");
            IO.println("Enter your choice: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                try {
                    IO.println("Please enter the name of the fragrance you want to add: ");
                    String name = scanner.nextLine();
                    for(int j = 0; j < name.length(); j++){
                        if(name.charAt(j) == ','){
                            throw new IllegalArgumentException();
                        }
                    }
                    IO.println("Please enter the price of the fragrance you want to add: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    if(price <= 0) {
                        throw new NumberFormatException("");
                    }

                    IO.println("Please enter the season(s) this fragrance works best in(\"Summer, Spring, Fall, Winter\"): ");
                    String[] seasons = scanner.nextLine().split("\\s*,\\s*");
                    Fragrance fragrance = new Fragrance(name, price, seasons[0]);

                    for (int i = 1; i < seasons.length; i++) {
                        fragrance.addSeason(seasons[i]);
                    }

                    shelf.addFragrance(fragrance);
                    csv.saveFragrances(shelf.getFragrances());
                } catch (NumberFormatException e) {
                    IO.println("Price must be a positive number!");
                } catch (IllegalArgumentException ex) {
                    IO.println("Do not include a comma in your fragrance's name");
                }

            }  else if (choice.equals("2")) {
                if (shelf.getFragrances().isEmpty()) {
                    IO.println("Your shelf is empty. Add some Fragrances!");
                } else {
                    for (Fragrance fragrance : shelf.getFragrances()) {
                        IO.println(fragrance);
                    }
                }
            }   else if (choice.equals("3")) {
                IO.println("Please enter the name of the fragrance you want to remove: ");
                String name = scanner.nextLine();

                if (shelf.removeFragrance(name)) {
                    IO.println("Removed the fragrance " + name);
                    csv.saveFragrances(shelf.getFragrances());
                } else {
                    IO.println("Fragrance not found.");
                }
            } else if (choice.equals("4")) {
                IO.println("Please enter the name of the fragrance you want to rank: ");
                String name = scanner.nextLine();

                Fragrance selected = shelf.findFragrance(name);

                if (selected == null) {
                    IO.println("Fragrance not found.");
                    continue;
                }

                try {
                    IO.println("What would you like to rank " + name + "?");
                    int rank = Integer.parseInt(scanner.nextLine());

                    if (shelf.rankFragrance(name, rank)) {
                        IO.println("Successfully ranked " + name + " at #" + rank);
                        csv.saveFragrances(shelf.getFragrances());
                    } else {
                        IO.println("Invalid rank!");
                    }
                } catch (NumberFormatException e) {
                    IO.println("Please enter a number!");
                }
            } else if (choice.equals("5")) {
                if (shelf.getFragrances().isEmpty()) {
                    IO.println("Your shelf is empty. Add some fragrances!");
                } else {
                    for (Fragrance fragrance : shelf.getSortedFragrances()) {
                        IO.println(fragrance);
                    }
                }
            } else if (choice.equals("6")) {
                double temperature = weather.getTemperature(40.4259, -86.9081);

                if (Double.isNaN(temperature)) {
                    IO.println("Weather unavailable.");
                    continue;
                }

                IO.println("Current temperature: " + temperature + "°F");
                Fragrance recommended = recommender.recommendFragrance(shelf, temperature);

                if (recommended == null) {
                    IO.println("No recommended fragrance!");
                } else {
                    IO.println("Try out " + recommended.getName() + " today!");
                }

            } else if (choice.equals("7")) {
                running = false;
            } else {
                IO.println("Invalid choice. Please try again.");
            }
        }
    }
}
import java.util.Scanner;

/**
 * Main class for ScentCast.
 * Handles user input, displays the menu, and connects fragrance management,
 * CSV storage, weather retrieval, and fragrance recommendations.
 */
public class Main {
    /**
     * Runs the application, loads saved fragrances, and processes
     * user choices until the user decides to quit.
     */
    void main() {
        Scanner scanner = new Scanner(System.in);
        FragranceManager shelf = new FragranceManager();

        /* Initialize weather and fragrance reccomndation engine */
        WeatherService weather = new WeatherService();
        FragranceRecommender recommender = new FragranceRecommender();

        /* Load saved fragrances from the CSV file. */
        CSVHandler csv = new CSVHandler("fragrances.csv");
        for (Fragrance fragrance : csv.loadFragrances()) {
            shelf.addFragrance(fragrance);
        }

        boolean running = true;
        IO.println("Welcome to ScentCast!");

        /* Display the main menu until the user chooses to quit. */
        while (running) {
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

            /* Option 1: Add a new fragrance to the collection. */
            if (choice.equals("1")) {
                try {
                    IO.println("Please enter the name of the fragrance you want to add: ");
                    String name = scanner.nextLine();

                    /* Prevent commas in names because commas separate CSV values. */
                    for(int j = 0; j < name.length(); j++){
                        if(name.charAt(j) == ','){
                            throw new IllegalArgumentException();
                        }
                    }

                    IO.println("Please enter the price of the fragrance you want to add: ");
                    double price = Double.parseDouble(scanner.nextLine());

                    /* Make sure the price is greater than zero. */
                    if(price <= 0) {
                        throw new NumberFormatException("");
                    }

                    IO.println("Please enter the season(s) this fragrance works best in(\"Summer, Spring, Fall, Winter\"): ");

                    /* Separate the user's season input into individual seasons. */
                    String[] seasons = scanner.nextLine().split("\\s*,\\s*");

                    /* Create the fragrance and save the collection.*/
                    Fragrance fragrance = new Fragrance(name, price, seasons[0]);
                    for (int i = 1; i < seasons.length; i++) {
                        fragrance.addSeason(seasons[i]);
                    }

                    /* Ask the user which occasions the fragrance works best for. */
                    IO.println("Enter suitable occasions (Casual, Formal, Date Night, Office, Party, Gym): ");
                    String[] occasions = scanner.nextLine().split("\\s*,\\s*");

                    /* Add each occasion to the fragrance. */
                    for (String occasion : occasions) {
                        if (!occasion.isBlank()) {
                            fragrance.addOccasion(occasion.trim());
                        }
                    }

                    shelf.addFragrance(fragrance);
                    csv.saveFragrances(shelf.getFragrances());
                } catch (NumberFormatException e) {
                    IO.println("Price must be a positive number!");
                } catch (IllegalArgumentException ex) {
                    IO.println("Do not include a comma in your fragrance's name");
                }

                /* Option 2: Display all fragrances in the collection. */
            }  else if (choice.equals("2")) {
                if (shelf.getFragrances().isEmpty()) {
                    IO.println("Your shelf is empty. Add some Fragrances!");
                } else {
                    for (Fragrance fragrance : shelf.getFragrances()) {
                        IO.println(fragrance);
                    }
                }

                // Option 3: Remove a fragrance by its name.
            }   else if (choice.equals("3")) {
                IO.println("Please enter the name of the fragrance you want to remove: ");
                String name = scanner.nextLine();

                /* Save the collection only if the fragrance was successfully removed. */
                if (shelf.removeFragrance(name)) {
                    IO.println("Removed the fragrance " + name);
                    csv.saveFragrances(shelf.getFragrances());
                } else {
                    IO.println("Fragrance not found.");
                }

                // Option 4: Assign or change a fragrance's ranking.
            } else if (choice.equals("4")) {
                IO.println("Please enter the name of the fragrance you want to rank: ");
                String name = scanner.nextLine();

                Fragrance selected = shelf.findFragrance(name);

                /* Return to the menu if the fragrance does not exist. */
                if (selected == null) {
                    IO.println("Fragrance not found.");
                    continue;
                }

                try {
                    IO.println("What would you like to rank " + name + "?");
                    int rank = Integer.parseInt(scanner.nextLine());

                    /* validates the rank and adjusts other rankings. */
                    if (shelf.rankFragrance(name, rank)) {
                        IO.println("Successfully ranked " + name + " at #" + rank);
                        csv.saveFragrances(shelf.getFragrances());
                    } else {
                        IO.println("Invalid rank!");
                    }
                } catch (NumberFormatException e) {
                    IO.println("Please enter a number!");
                }

                /* Option 5: Display fragrances by rank, with unranked fragrances last. */
            } else if (choice.equals("5")) {
                if (shelf.getFragrances().isEmpty()) {
                    IO.println("Your shelf is empty. Add some fragrances!");
                } else {
                    for (Fragrance fragrance : shelf.getSortedFragrances()) {
                        IO.println(fragrance);
                    }
                }

                /* Option 6: Recommend a fragrance based on the current temperature and occasion. */
            } else if (choice.equals("6")) {

                /* Get the current temperature in West Lafayette, Indiana. */
                double temperature = weather.getTemperature(40.4259, -86.9081);

                if (Double.isNaN(temperature)) {
                    IO.println("Weather unavailable.");
                    continue;
                }

                IO.println("Current temperature: " + temperature + "°F");

                /* Ask the user for an optional occasion. */
                IO.println("Enter your occasion (or press Enter to skip): ");
                String occasion = scanner.nextLine().trim();

                Fragrance recommended;

                /* Find the highest-ranked suitable fragrance based on the user's input. */
                if (occasion.isEmpty()) {
                    recommended = recommender.recommendFragrance(shelf, temperature);
                } else {
                    recommended = recommender.recommendFragrance(shelf, temperature, occasion);
                }

                if (recommended == null) {
                    IO.println("No recommended fragrance!");
                } else {
                    IO.println("Try out " + recommended.getName() + " today!");
                }

                /* Option 7: End the menu loop and exit the application. */
            } else if (choice.equals("7")) {
                running = false;
            } else {
                IO.println("Invalid choice. Please try again.");
            }
        }
    }
}
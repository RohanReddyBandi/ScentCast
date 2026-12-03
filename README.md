# ScentCast

A Java application that helps me manage, rank, and choose fragrances based on the weather and occasion.

## The Problem

As someone who enjoys collecting fragrances, I sometimes struggle to decide which fragrance to wear on a given day. Different fragrances work better in different weather conditions and occasions, and as my collection grows, it becomes harder to keep track of everything. I wanted to create a program that helps me organize my collection and recommends fragrances based on the weather, occasion, and my personal rankings.

## How It Works

ScentCast uses an interactive console menu that allows users to add, remove, rank, and view their fragrances. Whenever a change is made, the collection is automatically saved to a CSV file and loaded back in when the program starts. The program uses the Open-Meteo API to retrieve the current temperature in West Lafayette and Gson to extract the temperature from the JSON response. Based on the temperature, the user's rankings, and an optional occasion, the program recommends the highest-ranked fragrance that matches those conditions.

![System Diagram](system-diagram.png)

## Features

- Add and remove fragrances from a personal collection.
- Store fragrance names, prices, seasons, and occasion tags.
- Assign and update personal fragrance rankings.
- Automatically adjust rankings when fragrances are removed or reranked.
- View fragrances in ranked order.
- Automatically save and load the collection using a CSV file.
- Retrieve current temperature using a weather API.
- Recommend fragrances based on weather and personal rankings.
- Optionally filter recommendations by occasion.
- Support multiple seasons and occasions for each fragrance.

## Tech Stack

- Java 25+
- Gson (included in `lib/`)
- CSV file storage
- Open-Meteo weather API
- Git and GitHub

## Project Structure

- `Main.java` - Handles the menu, user input, and connects all the classes.
- `Fragrance.java` - Stores the information for each fragrance.
- `FragranceManager.java` - Handles adding, removing, searching, ranking, and sorting fragrances.
- `CSVHandler.java` - Handles saving and loading the fragrance collection.
- `WeatherService.java` - Retrieves weather data and extracts the current temperature using Gson.
- `FragranceRecommender.java` - Recommends fragrances based on temperature, occasion, and personal rankings.

## Setup

1. Install Java 25 or newer.

2. Clone the repository:

   ```bash
   git clone https://github.com/RohanReddyBandi/ScentCast.git
   ```

3. Navigate to the project folder:

   ```bash
   cd ScentCast
   ```

4. Compile the program:

   ```bash
   javac -cp "lib/*" -d out src/*.java
   ```

5. Run the program:

   ```bash
   java -cp "out:lib/*" Main
   ```

For Windows, use a semicolon instead of a colon:

```bash
java -cp "out;lib/*" Main
```

An internet connection is required for weather-based recommendations.
All other features work offline.

## Main Menu

```text
Welcome to ScentCast!
______________________________
1. Add fragrance
2. View fragrances
3. Remove fragrance
4. Rank fragrance
5. View ranked fragrances
6. Recommend fragrance
7. Quit
______________________________
Enter your choice:
```

## Recommendation Logic

The program determines which fragrance seasons are suitable based on the current temperature.

| Temperature (Fahrenheit) | Suitable Seasons |
|--------------------------|------------------|
| Below 40°F               | Winter           |
| 40°F to below 60°F       | Winter, Fall     |
| 60°F to below 80°F       | Spring           |
| 80°F and above           | Summer           |

The program then searches through the fragrance collection in ranked order and returns the first fragrance that matches the weather conditions. If the user enters an occasion, the program also checks whether the fragrance is suitable for that occasion. If no ranked fragrance matches, an unranked fragrance can still be recommended.

## Example

<img width="459" height="652" alt="IMG_9459" src="https://github.com/user-attachments/assets/c0e90eb7-40e7-4555-b3ea-dd319b9e6f5c" />


## Roadmap

- [x] Add and remove fragrances
- [x] Rank and sort fragrances
- [x] Dynamic rank adjustments
- [x] Save and load fragrances using CSV
- [x] Support multiple seasons
- [x] Weather-based recommendations
- [x] Occasion tags
- [x] Weather and occasion-based recommendations
- [ ] Custom location selection
- [ ] Wear history
- [ ] Search by fragrance notes
- [ ] Graphical user interface

## Demo

https://drive.google.com/file/d/1cm36ZVVP2_7gW5uZfe_vxkeJCHS2zaRf/view?usp=drivesdk

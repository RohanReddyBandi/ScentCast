# ScentCast

A Java application that helps me manage, rank, and choose fragrances based on the weather.

## The Problem

As someone who enjoys collecting fragrances, I sometimes struggle to decide which fragrance to wear on a given day. Certain fragrances work better in different weather conditions, and as my collection grows, it becomes harder to keep track of everything. I wanted to create a program that helps me organize my fragrances and recommends one based on the weather and my personal rankings.

## How It Works

ScentCast uses an interactive console menu that allows users to add, remove, rank, and view their fragrances. Whenever a change is made, the collection is saved to a CSV file and is automatically loaded the next time the program runs. The program uses the Open-Meteo API to retrieve the current temperature of West Lafayette and Gson to parse the JSON response. Based on the temperature, it determines suitable seasons and recommends the highest-ranked fragrance that matches.

![System Diagram](system-diagram.png)

## Tech Stack

- Java 25+
- Gson (included in `lib/`)
- CSV file storage
- Open-Meteo weather API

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

## Example

<img width="459" height="652" alt="image" src="https://github.com/user-attachments/assets/33c2f30e-f88a-425e-969f-0d4af12f1a30" />


## Roadmap

- [x] Add and remove fragrances
- [x] Rank and sort fragrances
- [x] Save and load fragrances using CSV
- [x] Weather-based fragrance recommendations
- [ ] Fragrance scheduling
- [ ] Custom location selection
- [ ] Occasion tags
- [ ] Wear history
- [ ] Search by notes

## Demo

ADD VIDEO DEMO LINK

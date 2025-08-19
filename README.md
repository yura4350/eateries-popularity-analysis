# 9th Street Eatery Popularity Analysis

## Project Overview

This Java project analyzes the popularity of restaurants along 9th Street in Durham, NC by processing data about people's dining preferences. The project demonstrates object-oriented programming concepts, data analysis, and dynamic data processing from web sources.

**Author:** Iurii Beliaev  
**Version:** 1.0  
**Date:** Fall 2024

## Project Goals

* Implement and modify Java classes to represent people and their dining preferences
* Process both static (local files) and dynamic (web URLs) data sources
* Analyze geographic data to find nearby people and calculate distances
* Create algorithms to find the most popular eateries and people farthest apart
* Demonstrate proficiency with Java programming, data structures, and algorithms

## Project Components

### Core Classes

- **Person201.java** - Represents a person with name, location coordinates, and favorite eatery
- **Person201Utilities.java** - Utility methods for reading data files and calculating distances
- **Person201Demo.java** - Demonstrates Person201 class functionality with sample data

### Analysis Programs

- **Person201Nearby.java** - Finds people within a specified distance of a given location
- **Person201Farthest.java** - Identifies the two people farthest apart geographically
- **CountEateries.java** - Counts preferences for each eatery from local data files
- **Popularity.java** - **Challenge Program** - Analyzes dynamic web data to find the most popular eateries

### Data Sources

- **Local Files:** `data/foodlarge.txt` and `data/foodsmall.txt` containing sample person data
- **Dynamic Web Data:** Live data from Duke CS201 server via PeopleDownloader
- **Data Format:** Each line contains person information in JSON format with coordinates and eatery preferences

## How to Run

### Prerequisites
- Java JDK 8 or higher
- VS Code (recommended) or any Java IDE
- Internet connection (for dynamic data features)

### Running the Programs

1. **Person201Demo.java** - Basic functionality demonstration
   ```
   Run the main method to see sample person data and distance calculations
   ```

2. **Person201Nearby.java** - Geographic proximity analysis
   ```
   Finds people within a threshold distance of Ricardo's location
   Modify the threshold variable to find exactly 3 nearby people
   ```

3. **CountEateries.java** - Eatery preference counting
   ```
   Analyzes local data files to count preferences for each restaurant
   ```

4. **Person201Farthest.java** - Maximum distance calculation
   ```
   Finds the two people with the greatest geographic separation
   ```

5. **Popularity.java** - Dynamic popularity analysis
   ```
   Downloads live data from the web and finds the top 10 most popular eateries
   ```

## Key Features

### Geographic Analysis
- Calculates distances between people using latitude/longitude coordinates
- Finds people within specified radius of a location
- Identifies the most geographically separated individuals

### Data Processing
- Reads from multiple data sources (local files and web URLs)
- Handles JSON-formatted data with error handling
- Processes dynamic data that updates in real-time

### Popularity Ranking
- Counts preferences for all 33 9th Street eateries
- Ranks eateries by popularity
- Provides detailed breakdowns and statistics

## 9th Street Eateries Analyzed

The project analyzes preferences for restaurants including:
- Juju, Lime and Lemon, Dain's Place, Banh's Cuisine
- Blue Corn Cafe, Monuts, Alpaca, Kiichi Ramen
- Bali Hai Mongolian Grill, Burger Bach, Vin Rouge
- Devil's Pizzeria, The Loop, Elmo's Diner, Local 22
- And many more Durham favorites...

## Technical Implementation

### Data Structures Used
- **Arrays** for storing Person201 objects
- **HashMaps** for counting eatery preferences
- **TreeMaps** for sorted data organization
- **ArrayLists** for dynamic collections

### Algorithms Implemented
- **Distance Calculation** using Haversine formula
- **Sorting Algorithms** for ranking eateries by popularity
- **Search Algorithms** for finding nearby people
- **Data Parsing** for JSON and text file formats

### Design Patterns
- **Object-Oriented Design** with proper encapsulation
- **Utility Classes** for common functionality
- **Exception Handling** for robust error management
- **Static Methods** for utility functions

## Project Structure

```
person/
├── src/                    # Java source files
│   ├── Person201.java     # Core person class
│   ├── Person201Demo.java # Demonstration program
│   ├── Person201Nearby.java # Proximity analysis
│   ├── Person201Farthest.java # Distance analysis
│   ├── CountEateries.java # Preference counting
│   ├── Popularity.java    # Challenge program
│   └── Person201Utilities.java # Utility methods
├── data/                  # Data files
│   ├── foodlarge.txt     # Large dataset
│   └── foodsmall.txt     # Small dataset
├── docs/                  # Documentation
└── README.md             # This file
```

## Learning Outcomes

This project demonstrates:
- **Java Programming** - Classes, objects, methods, and data structures
- **Data Analysis** - Processing and analyzing real-world data
- **Geographic Computing** - Working with coordinates and distances
- **Dynamic Data** - Processing live data from web sources
- **Algorithm Design** - Implementing efficient search and sorting algorithms

## Future Enhancements

Potential improvements for future versions:
- Interactive web interface for real-time analysis
- Machine learning algorithms for preference prediction
- Integration with restaurant review APIs
- Real-time map visualization of popular locations
- Mobile app for on-the-go eatery recommendations

---

**Note:** This project was originally inspired by educational materials but has been completely reimagined and implemented as a personal project for analyzing dining preferences and geographic data in Durham, NC.

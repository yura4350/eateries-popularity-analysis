# 9th Street Eatery Popularity Analysis - Implementation Guide

## Project Overview

This document provides detailed implementation information for the **9th Street Eatery Popularity Analysis** project, a Java-based data analysis application that processes dining preferences and geographic data. The project demonstrates advanced Java programming concepts including object-oriented design, data structures, algorithms, and dynamic data processing.

**Author:** Iurii Beliaev  
**Project Type:** Personal Java Programming Project  
**Domain:** Data Analysis, Geographic Computing, Restaurant Popularity

## Project Architecture

### Core Design Principles

The project follows these key design principles:
- **Separation of Concerns:** Each class has a single, well-defined responsibility
- **Data Abstraction:** Person201 objects encapsulate person data and behavior
- **Utility Functions:** Static methods provide reusable functionality across classes
- **Error Handling:** Robust exception handling for file I/O and data processing
- **Extensibility:** Modular design allows easy addition of new analysis features

### Class Relationships

```
Person201 (Core Data Model)
    ↓
Person201Utilities (Utility Functions)
    ↓
Analysis Programs (Person201Nearby, Person201Farthest, CountEateries, Popularity)
```

## Implementation Details

### Person201.java - Core Data Model

The `Person201` class represents a person with the following characteristics:

**Instance Variables:**
- `name` (String): Person's name
- `latitude` (double): Geographic latitude coordinate
- `longitude` (double): Geographic longitude coordinate  
- `eatery` (String): Favorite 9th Street restaurant

**Constructors:**
1. **Parameterized Constructor:** Creates a Person201 with all specified values
2. **Default Constructor:** Creates a Person201 with predefined default values

**Key Methods:**
- `name()`: Returns the person's name
- `latitude()`: Returns the latitude coordinate
- `longitude()`: Returns the longitude coordinate
- `eatery()`: Returns the favorite eatery
- `equals()`: Determines if two Person201 objects are equal
- `toString()`: Returns formatted string representation

**Implementation Notes:**
- Uses record-like structure for immutable data
- Implements proper equals() method for object comparison
- Provides meaningful default values in default constructor

### Person201Utilities.java - Utility Functions

This utility class provides static methods for common operations:

**File Operations:**
- `readFile(String filename)`: Reads Person201 data from local text files
- `readURL(String urlString)`: Reads Person201 data from web URLs

**Geographic Calculations:**
- `distance(Person201 a, Person201 b)`: Calculates distance between two people using Haversine formula
- Coordinate validation and error handling

**Data Processing:**
- JSON parsing for web data
- Text file parsing for local data
- Error handling for malformed data

### Analysis Programs

#### Person201Nearby.java
**Purpose:** Finds people within a specified geographic radius of a target location

**Algorithm:**
1. Load Person201 data from specified source (file or URL)
2. Define query person (Ricardo) and threshold distance
3. Calculate distance from query person to each data person
4. Filter results to people within threshold distance
5. Display results with count and details

**Key Features:**
- Configurable threshold distance
- Support for multiple data sources
- Efficient distance calculation
- Detailed output formatting

#### Person201Farthest.java
**Purpose:** Identifies the two people with the greatest geographic separation

**Algorithm:**
1. Load Person201 data from foodlarge.txt
2. Compare all possible pairs of people
3. Calculate distance for each pair
4. Track maximum distance and corresponding people
5. Output the two people farthest apart

**Implementation Notes:**
- Uses nested loops for pair comparison
- Efficient distance calculation
- Handles edge cases (null objects, empty data)

#### CountEateries.java
**Purpose:** Analyzes eatery preferences from local data files

**Algorithm:**
1. Read Person201 data from specified file
2. Extract unique eatery names using TreeSet
3. Count occurrences of each eatery
4. Sort results alphabetically
5. Display counts and total

**Key Features:**
- Efficient counting using loops
- Alphabetical sorting of results
- Total calculation
- Clean output formatting

#### Popularity.java (Challenge Program)
**Purpose:** Analyzes dynamic web data to find the most popular eateries

**Algorithm:**
1. Download live data from Duke CS201 server using PeopleDownloader
2. Parse JSON-formatted person data
3. Count preferences for each eatery using HashMap
4. Sort eateries by popularity using TreeMap with custom comparator
5. Display top 10 eateries with rankings
6. Provide detailed breakdown of all eateries

**Advanced Features:**
- Dynamic data processing from web sources
- Real-time popularity analysis
- Custom sorting algorithms
- Comprehensive statistical output
- Error handling for network issues

## Data Sources and Formats

### Local Data Files

**foodlarge.txt:**
- Contains 97+ Person201 records
- Format: JSON strings per line
- Used for comprehensive analysis

**foodsmall.txt:**
- Contains subset of Person201 records
- Format: JSON strings per line
- Used for testing and validation

### Web Data Source

**Duke CS201 Server:**
- URL: `https://courses.cs.duke.edu/compsci201/fall24/data/p0/compsci201.log`
- Format: IP address + "<>" + JSON string per line
- Dynamic data that updates in real-time
- Requires internet connection

### Data Format Specifications

**JSON Structure:**
```json
{
  "name": "string",
  "latitude": double,
  "longitude": double,
  "eatery": "string"
}
```

**File Format:**
- One JSON object per line
- UTF-8 encoding
- Line-based parsing for efficiency

## Technical Implementation

### Data Structures

**Arrays:**
- Store Person201 objects from file/URL sources
- Efficient random access for analysis algorithms
- Used in all major programs

**HashMaps:**
- Count eatery preferences efficiently
- O(1) average case lookup time
- Used in Popularity.java for counting

**TreeSets:**
- Maintain unique, sorted eatery names
- Automatic deduplication
- Used in CountEateries.java

**TreeMaps:**
- Sort eateries by popularity
- Custom comparator for ranking
- Used in Popularity.java for sorting

**ArrayLists:**
- Dynamic collections for top eateries
- Flexible size management
- Used for result storage

### Algorithms

**Distance Calculation (Haversine Formula):**
```java
public static double distance(Person201 a, Person201 b) {
    // Convert coordinates to radians
    // Apply Haversine formula
    // Return distance in miles
}
```

**Popularity Ranking:**
```java
// Custom comparator for TreeMap
(e1, e2) -> {
    int countCompare = eateryCounts.get(e2).compareTo(eateryCounts.get(e1));
    return countCompare != 0 ? countCompare : e1.compareTo(e2);
}
```

**Eatery Counting:**
```java
for (Person201 person : people) {
    String eatery = person.eatery();
    eateryCounts.put(eatery, eateryCounts.getOrDefault(eatery, 0) + 1);
}
```

### Error Handling

**File I/O Errors:**
- IOException handling for file operations
- Graceful degradation for missing files
- User-friendly error messages

**Network Errors:**
- Exception handling for URL operations
- Timeout handling for slow connections
- Fallback to local data when possible

**Data Validation:**
- JSON parsing error handling
- Coordinate validation
- Null object checking

## Performance Considerations

### Time Complexity
- **Distance Calculation:** O(n²) for all-pairs analysis
- **Eatery Counting:** O(n) for single pass counting
- **Popularity Ranking:** O(n log n) for sorting
- **File Reading:** O(n) for linear file processing

### Space Complexity
- **Person201 Storage:** O(n) for n people
- **Eatery Counts:** O(k) for k unique eateries
- **Temporary Storage:** O(n) for intermediate results

### Optimization Techniques
- Single-pass algorithms where possible
- Efficient data structure selection
- Minimal object creation
- Stream processing for large datasets

## Testing and Validation

### Test Cases
1. **Empty Data:** Handle files with no valid records
2. **Single Record:** Process single Person201 object
3. **Large Datasets:** Performance with 100+ records
4. **Edge Cases:** Invalid coordinates, malformed JSON
5. **Network Issues:** Handle URL access failures

### Validation Methods
- Compare results with known datasets
- Verify distance calculations manually
- Check eatery counts against raw data
- Validate geographic coordinate ranges

## Future Enhancements

### Planned Features
- **Interactive GUI:** JavaFX or Swing interface
- **Real-time Updates:** WebSocket connections for live data
- **Advanced Analytics:** Machine learning for preference prediction
- **Map Integration:** Google Maps API for visual representation

### Performance Improvements
- **Parallel Processing:** Multi-threaded distance calculations
- **Caching:** Local storage of frequently accessed data
- **Database Integration:** Persistent storage for large datasets
- **API Optimization:** Efficient web data retrieval

### User Experience
- **Command Line Interface:** CLI options for batch processing
- **Configuration Files:** JSON/YAML settings
- **Logging:** Comprehensive activity logging
- **Export Options:** CSV, JSON, XML output formats

## Conclusion

This project demonstrates advanced Java programming concepts through practical application in data analysis and geographic computing. The modular design, comprehensive error handling, and efficient algorithms provide a solid foundation for future enhancements and real-world applications.

The combination of static and dynamic data sources, along with sophisticated analysis algorithms, makes this project an excellent example of modern Java development practices and data processing techniques.

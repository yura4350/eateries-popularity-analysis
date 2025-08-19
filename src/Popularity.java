import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Comparator;

/**
 * Popularity class that determines the most chosen ninth-street eateries
 * by processing dynamic data from the PeopleDownloader URL.
 * This program finds the top 10 most popular eateries among students.
 * 
 * @author Iurii Beliaev
 * @version 1.0
 */
public class Popularity {
    
    /**
     * Counts the occurrences of each eatery in the given array of Person201 objects
     * @param people array of Person201 objects to analyze
     * @return HashMap mapping eatery names to their counts
     */
    public static HashMap<String, Integer> countEateries(Person201[] people) {
        HashMap<String, Integer> eateryCounts = new HashMap<>();
        
        for (Person201 person : people) {
            String eatery = person.eatery();
            eateryCounts.put(eatery, eateryCounts.getOrDefault(eatery, 0) + 1);
        }
        
        return eateryCounts;
    }
    
    /**
     * Finds the top N most popular eateries from the eatery counts
     * @param eateryCounts HashMap of eatery names to counts
     * @param topN number of top eateries to return
     * @return ArrayList of eatery names sorted by popularity (most popular first)
     */
    public static ArrayList<String> findTopEateries(HashMap<String, Integer> eateryCounts, int topN) {
        // Sort eateries by count (descending) and then alphabetically for ties
        TreeMap<String, Integer> sortedEateries = new TreeMap<>(
            (e1, e2) -> {
                int countCompare = eateryCounts.get(e2).compareTo(eateryCounts.get(e1));
                return countCompare != 0 ? countCompare : e1.compareTo(e2);
            }
        );
        sortedEateries.putAll(eateryCounts);
        
        // Get top N eateries
        ArrayList<String> topEateries = new ArrayList<>();
        int count = 0;
        for (String eatery : sortedEateries.keySet()) {
            if (count >= topN) break;
            topEateries.add(eatery);
            count++;
        }
        
        return topEateries;
    }
    
    /**
     * Main method that downloads dynamic data and finds the most popular eateries
     */
    public static void main(String[] args) {
        try {
            System.out.println("=== Popularity Analysis of 9th Street Eateries ===\n");
            System.out.println("Downloading dynamic data from Duke CS201 server...");
            
            // Download data using PeopleDownloader
            Person201[] people = PeopleDownloader.loadData(PeopleDownloader.URL);
            System.out.printf("Successfully loaded %d people from the server\n\n", people.length);
            
            // Count eateries
            HashMap<String, Integer> eateryCounts = countEateries(people);
            System.out.printf("Found %d unique eateries\n\n", eateryCounts.size());
            
            // Find top 10 eateries
            ArrayList<String> topEateries = findTopEateries(eateryCounts, 10);
            
            System.out.println("=== TOP 10 MOST POPULAR EATERIES ===");
            System.out.println("Rank | Count | Eatery Name");
            System.out.println("-----|-------|-------------");
            
            for (int i = 0; i < topEateries.size(); i++) {
                String eatery = topEateries.get(i);
                int count = eateryCounts.get(eatery);
                System.out.printf("%4d | %5d | %s\n", i + 1, count, eatery);
            }
            
            System.out.println("\n=== DETAILED BREAKDOWN ===");
            // Sort all eateries by count for detailed view
            TreeMap<String, Integer> sortedAll = new TreeMap<>(
                (e1, e2) -> {
                    int countCompare = eateryCounts.get(e2).compareTo(eateryCounts.get(e1));
                    return countCompare != 0 ? countCompare : e1.compareTo(e2);
                }
            );
            sortedAll.putAll(eateryCounts);
            
            for (Map.Entry<String, Integer> entry : sortedAll.entrySet()) {
                System.out.printf("%3d: %s\n", entry.getValue(), entry.getKey());
            }
            
            System.out.printf("\nTotal people analyzed: %d\n", people.length);
            
        } catch (Exception e) {
            System.err.println("Error processing data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
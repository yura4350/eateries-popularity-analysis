import java.io.IOException;
import java.util.TreeSet;

/**
 * Eatery preference analysis program for counting dining choices.
 * This program reads person data and analyzes dining preferences by counting
 * the frequency of each eatery choice, providing insights into popular dining locations.
 * 
 * @author Iurii Beliaev
 * @version 1.0, Fall 2024
 */
public class CountEateries {

    /**
     * Counts the number of people who prefer a specific eatery.
     * This method iterates through the people array and counts occurrences
     * of the specified eatery preference.
     * 
     * @param people array of Person201 objects to analyze
     * @param eatery the eatery name to count preferences for
     * @return the count of people who prefer the specified eatery
     */
    public int countEateries(Person201[] people, String eatery) {
        int count = 0;
        for(int i = 0; i < people.length; i++){
            if(people[i].eatery().equals(eatery)){
                count++;
            }
        }
        return count;
    }

    /**
     * Analyzes a data file to count preferences for each unique eatery.
     * This method reads person data, identifies unique eateries, counts preferences
     * for each, and displays results in alphabetical order with preference counts.
     * 
     * @param filename path to the data file containing Person201 objects
     * @throws IOException if the file cannot be read or processed
     */
    public void doWork(String filename) throws IOException{
        Person201[] people = Person201Utilities.readFile(filename);
        TreeSet<String> eateries = new TreeSet<>();
        for(Person201 p : people){
            eateries.add(p.eatery());
        }
        int total = 0;
        for(String eat : eateries){
            int count = countEateries(people, eat);
            total += count;
            System.out.printf("%d:\t%s\n",count,eat);
        }
        System.out.printf("--------\ntotal = %d\n",total);
    }
    public static void main(String[] args) throws IOException{
        CountEateries eats = new CountEateries();
        String fname = "data/foodlarge.txt";
        eats.doWork(fname);
    }
}

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


import java.net.*;
import com.google.gson.*;

/**
 * Data retrieval utility for downloading and parsing Person201 objects from web sources.
 * This class handles HTTP requests to retrieve JSON-formatted person data from URLs,
 * parses the data using Gson, and returns structured Person201 objects for analysis.
 * The class processes data that includes IP address prefixes separated by delimiters.
 * 
 * @author Iurii Beliaev
 * @version 1.0, Fall 2024
 */

public class PeopleDownloader {
    private final static String DELIM = "<>";
    private static ArrayList<Person201>
            ourList = new ArrayList<>();

    public static String URL = "https://courses.cs.duke.edu/compsci201/fall24/data/p0/compsci201.log";


    /**
     * Read the info in the specified URL, a text file which
     * should contain one json string per line, where
     * the json string comes after an arbitrary string followed
     * by "<>" -- this string "<>" delimits the json from
     * other information, e.g., the IP address that posted the info.
     * @param address is the URL of a file storing valid
     *                json strings, one per line after "<>"
     * @return a Person201[] array where each entry represents
     * a Person 201 object formed by parsing the json on each line,
     * first line at index 0. Invalid json strings are silently
     * ignored
     * @throws IOException if reading the URL fails
     */
    public static Person201[] loadData(String address) throws Exception {
        URI uri = new URI(address);
        URL url = uri.toURL();
        Scanner s = new Scanner(url.openStream());
        ourList.clear();
        Gson gs = new Gson();


        while (s.hasNextLine()) {
            String line = s.nextLine();
            //System.err.println(line);
            String[] data = line.split(DELIM);
            if (data.length > 1) {
                try {
                    String json = data[1];
                    Person201 p = gs.fromJson(json, Person201.class);
                    if (! ourList.contains(p)) {
                        ourList.add(p);
                    }
                }
                catch (JsonParseException jspe) {
                    // silently avoid bad json syntax
                    System.err.println("**ERROR "+jspe);
                }
            }
        }
        s.close();
        return ourList.toArray(new Person201[0]);
    }

    public static void main(String[] args){
        try {
            Person201[] pa = PeopleDownloader.loadData(URL);
            for(Person201 p : pa) {
                System.out.println(p);
            }
            System.out.printf("total = %d\n",pa.length);
        }
        catch (Exception e) {
            System.err.println("problem loading data");
            e.printStackTrace();
        }
    }
}

import java.net.*;
import java.io.*;
import java.net.http.*;
import com.google.gson.*;

/**
 * HTTP client utility for posting Person201 data to REST servers.
 * This class provides functionality to serialize Person201 objects to JSON format
 * and send them via HTTP POST requests to specified endpoints, enabling
 * data submission to web services.
 * 
 * @author Iurii Beliaev
 * @version 1.0, Fall 2024
 */

public class PostPerson {

    static String URL = "https://courses.cs.duke.edu/compsci201/fall24/data/p0/upload201.php";

    /**
     * Create a post request to the specified URL and
     * send a json string corresponding to the specified Person201
     * object.
     * @param url is the URL of a rest server accepting json
     * @param p is the Person201 object sent to server
     */
    public void postJson(String url, Person201 p) {
        Gson gs = new Gson();
        String str = gs.toJson(p);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.ofString(str))
                .build();
        try {
            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());
            System.out.println("printing response from POST request");
            System.out.println(response.body());
            System.out.printf("code = %d\n",response.statusCode());
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            System.err.println("post request likely failed");
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        PostPerson pp = new PostPerson();

        Person201 p = new Person201("Zebra",87.87,-24.925,"Cosmic Cantina");
        pp.postJson(URL,p);
    }
}

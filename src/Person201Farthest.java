import java.io.IOException;

public class Person201Farthest {
    public static void main(String[] args) throws IOException {
        String file = "data/foodlarge.txt";
        Person201[] people = Person201Utilities.readFile(file);
        double max = 0;
        Person201 a = null;
        Person201 b = null;

        for(Person201 p : people){
            for(Person201 q : people){
                double d = Person201Utilities.distance(p,q);
                if(d > max){
                    a = p;
                    b = q;
                    max = d;
                }
            }
        }

        System.out.printf("farthest distance is %3.2f between %s and %s\n",max,a.name(),b.name());

    }
}

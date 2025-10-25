import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Assignment1 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();

        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Chennai");
        cities.add("Kolkata");

        cities.add(2, "Bangalore");

        for(String city: cities){
            System.out.println(city);
        }

        if (cities.contains("Mumbai")) System.out.println("Mumbai is present in the list");
        else System.out.println("Mumbai is not present in the list");

        Collections.sort(cities);
        System.out.println(cities);

        cities.clear();

        System.out.println(cities.size());
    }
}

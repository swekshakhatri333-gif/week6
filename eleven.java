package week6;
import java.util.HashMap;
public class eleven {
    public static void printMap(HashMap<String, String> map) {
        for (String country : map.keySet()) {
            System.out.println(country + " -> " + map.get(country));
        }
    }

    public static String getCapital(HashMap<String, String> map, String country) {
        return map.get(country);
    }

    public static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }

    public static void main(String[] args) {

        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("Nepal", "Kathmandu");
        countryCapitals.put("India", "New Delhi");
        countryCapitals.put("China", "Beijing");
        countryCapitals.put("Japan", "Tokyo");
        countryCapitals.put("USA", "Washington DC");

        System.out.println("All Country-Capital Pairs:");
        printMap(countryCapitals);

        System.out.println("\nCapital of India: " + getCapital(countryCapitals, "India"));

        System.out.println("\nContains capital Tokyo? " + containsCapital(countryCapitals, "Tokyo"));

        System.out.println("\nIterating using entrySet:");
        for (var entry : countryCapitals.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
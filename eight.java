package week6;
import java.util.TreeSet;
public class eight {
    public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();

        names.add("Sweksha");
        names.add("Yana");
        names.add("Kripa");
        names.add("Sam");
        names.add("Sweksha");

        System.out.println("Names in alphabetical order: " + names);
    }
}
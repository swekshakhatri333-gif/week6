package week6;
import java.util.*;
public class four {
    public static void main(String[] args) {

        LinkedList<String> colors = new LinkedList<>();

        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Black");

        System.out.println("Colors in the list:");
        for (String color : colors) {
            System.out.println(color);
        }

        if (colors.contains("Red")) {
            System.out.println("Red exists in the list.");
        } else {
            System.out.println("Red does not exist.");
        }

        Collections.shuffle(colors);
        System.out.println("After shuffling: " + colors);

        Collections.sort(colors);
        System.out.println("Sorted (Ascending): " + colors);
    }
}
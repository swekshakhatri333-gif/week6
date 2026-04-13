package week6;
import java.util.*;
public class one {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Sweksha");
        students.add("Shristika");
        students.add("Nishma");
        students.remove("Nishma");
        System.out.println("Students: " + students);
    }
}
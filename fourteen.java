package week6;
import java.util.ArrayList;
import java.util.Collections;
public class fourteen {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(5);
        list.add(20);
        list.add(15);
        list.add(30);

        Collections.sort(list);
        int key = 15;
        int result = Collections.binarySearch(list, key);
        if (result >= 0) {
            System.out.println(key + " found at index " + result);
        } else {
            System.out.println(key + " not found in the list");
        }
    }
}
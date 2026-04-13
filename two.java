package week6;
import java.util.LinkedList;

public class two  {
    public static void main(String[] args) {
        
        LinkedList<String> list = new LinkedList<>();
        if (list.isEmpty()) {
            System.out.println("The linked list is empty.");
        }

        list.addFirst("Apple");
        list.addLast("Banana");

        list.addFirst("Mango");
        list.addLast("Orange");

        if (!list.isEmpty()) {
            System.out.println("The linked list is not empty.");
        }
        System.out.println("Linked List: " + list);
    }
}
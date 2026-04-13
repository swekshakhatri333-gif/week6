package week6;
import java.util.ArrayDeque;

public class seven {
    public static void main(String[] args) {

        ArrayDeque<String> queue = new ArrayDeque<>();

        queue.add("Document1");
        queue.add("Document2");
        queue.add("Document3");
        System.out.println("Queue after adding Document1, Document2, Document3: " + queue);

        String removed = queue.remove();
        System.out.println("Dequeued: " + removed);

        queue.add("Document4");
        queue.add("Document5");
        System.out.println("Queue after adding Document4 and Document5: " + queue);

        String next = queue.peek();
        System.out.println("Next print job: " + next);

        System.out.println("Final Queue: " + queue);
    }
}
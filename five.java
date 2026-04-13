package week6;
import java.util.Stack;
public class five {
    public static void main(String[] args) {

        Stack<String> tasks = new Stack<>();

        tasks.push("Read");
        tasks.push("Write");
        tasks.push("Code");
        System.out.println("Stack after pushing Read, Write, Code: " + tasks);

        String removedTask = tasks.pop();
        System.out.println("Popped task: " + removedTask);

        tasks.push("Debug");
        tasks.push("Test");
        System.out.println("Stack after pushing Debug and Test: " + tasks);

        String topTask = tasks.peek();
        System.out.println("Top task (peek): " + topTask);
        System.out.println("Final Stack: " + tasks);
    }
}

package week6;
import java.util.Stack;
public class six {
    public static void main(String[] args) {
        
        String sentence = "Hello World";

        String[] words = sentence.split(" ");

        Stack<String> stack = new Stack<>();

        for (String word : words) {
            stack.push(word);
        }

        String reversedSentence = "";
        while (!stack.isEmpty()) {
            reversedSentence += stack.pop() + " ";
        }

        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + reversedSentence.trim());
    }
}
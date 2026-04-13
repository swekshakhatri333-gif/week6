package week6;
import java.util.HashMap;
public class ten {
    public static void main(String[] args) {

        HashMap<String, String> contacts = new HashMap<>();

        contacts.put("Sweksha", "9842000001");
        contacts.put("Semmi", "9812345678");
        contacts.put("Holly", "9801122334");

        System.out.println("Contact List: " + contacts);

        System.out.println("Sweksha's number: " + contacts.get("Sweksha"));

        System.out.println("All contacts:");

        for (String name : contacts.keySet()) {
            System.out.println(name + " -> " + contacts.get(name));
        }
    }
}
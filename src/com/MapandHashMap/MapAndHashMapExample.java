import java.util.HashMap;
import java.util.Map;

public class MapAndHashMapExample {

    public static void main(String[] args) {
        // Create a HashMap using the Map interface
        Map<String, Integer> studentScores = new HashMap<>();

        // 1. Adding key-value pairs
        studentScores.put("Alice", 85);
        studentScores.put("Bob", 92);
        studentScores.put("Charlie", 78);

        // If the key already exists, put() will update the value
        studentScores.put("Alice", 90); // Updates Alice's score

        // 2. Retrieving a value by key
        System.out.println("Bob's score: " + studentScores.get("Bob"));

        // 3. Checking if a key or value exists
        if (studentScores.containsKey("Charlie")) {
            System.out.println("Charlie is in the map.");
        }
        if (studentScores.containsValue(92)) {
            System.out.println("Someone scored 92.");
        }

        // 4. Removing a key-value pair
        studentScores.remove("Charlie");

        // 5. Iterating over the map entries
        System.out.println("\nAll student scores:");
        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }

        // 6. Iterating over keys only
        System.out.println("\nStudent names:");
        for (String name : studentScores.keySet()) {
            System.out.println(name);
        }

        // 7. Iterating over values only
        System.out.println("\nScores only:");
        for (Integer score : studentScores.values()) {
            System.out.println(score);
        }

        // 8. Size of the map
        System.out.println("\nTotal students: " + studentScores.size());

        // 9. Clearing the map
        studentScores.clear();
        System.out.println("Map after clearing: " + studentScores);
    }
}
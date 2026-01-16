import java.util.*;

public class hashmap {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        // Insert
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);

        // Display
        for(Map.Entry<String, Integer> entry : map.entrySet())
            System.out.println(entry.getKey() + ": " + entry.getValue());

        // Search
        System.out.println("Bob age: " + map.get("Bob"));
        System.out.println("David age: " + map.getOrDefault("David", 0));

        // Delete
        map.remove("Charlie");
    }
}

package Collections;

import java.util.LinkedHashMap;
import java.util.Map;

public class pra26 {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> map = new LinkedHashMap<Integer, String>();

        // 1. put() - Adds key-value pairs in insertion order
        map.put(101, "nisha");
        map.put(102, "grey");
        map.put(103, "free");
        map.put(104, "max");
        map.put(null, "tyson");

        System.out.println("Initial Map: " + map);
        System.out.println("Get key 101: " + map.get(101));

        // 2. putIfAbsent() - Adds entry only if the key is not already present
        map.putIfAbsent(105, "alex");
        map.putIfAbsent(101, "changed"); // Ignored since 101 exists
        System.out.println("After putIfAbsent: " + map);

        // 3. containsKey() & containsValue() - Checks existence
        System.out.println("Contains key 102? " + map.containsKey(102));
        System.out.println("Contains value 'max'? " + map.containsValue("max"));

        // 4. getOrDefault() - Returns value for key, or default if key is missing
        System.out.println("Get 999 or default: " + map.getOrDefault(999, "Not Found"));

        // 5. replace() - Updates the value for an existing key
        map.replace(103, "freedom");
        System.out.println("After replace(103): " + map);

        // 6. size() & isEmpty() - Checks count and emptiness
        System.out.println("Map size: " + map.size());
        System.out.println("Is map empty? " + map.isEmpty());

        // 7. keySet(), values(), and entrySet() - Views for iteration
        System.out.println("All Keys: " + map.keySet());
        System.out.println("All Values: " + map.values());

        System.out.println("Iterating using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("  Key: " + entry.getKey() + " -> Value: " + entry.getValue());
        }

        // 8. remove() - Deletes an entry by key
        map.remove(null);
        System.out.println("After removing null key: " + map);

        // 9. clear() - Removes all entries from the map
        map.clear();
        System.out.println("After clear(): " + map);
    }
}

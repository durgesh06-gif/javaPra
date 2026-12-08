package Collections;

import java.util.TreeMap;

public class pra27 {

    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<Integer, String>();

        // Adds entries in sorted ascending order by key
        map.put(103, "free");
        map.put(101, "nisha");
        map.put(104, "max");
        map.put(102, "grey");
        // map.put(null, "tyson"); // Throws NullPointerException in TreeMap!

        System.out.println("Sorted Map: " + map);

        // 1. firstKey() & lastKey() - Gets lowest and highest keys
        System.out.println("First Key: " + map.firstKey());
        System.out.println("Last Key: " + map.lastKey());

        // 2. firstEntry() & lastEntry() - Gets lowest and highest key-value pairs
        System.out.println("First Entry: " + map.firstEntry());
        System.out.println("Last Entry: " + map.lastEntry());

        // 3. lowerKey() & higherKey() - Strictly less than (<) or greater than (>) given key
        System.out.println("Lower Key than 103: " + map.lowerKey(103));   // 102
        System.out.println("Higher Key than 102: " + map.higherKey(102)); // 103

        // 4. floorKey() & ceilingKey() - Less/equal (<=) or greater/equal (>=) given key
        System.out.println("Floor Key for 103: " + map.floorKey(103));     // 103
        System.out.println("Ceiling Key for 102: " + map.ceilingKey(102)); // 102

        // 5. headMap(), tailMap(), and subMap() - Range views
        System.out.println("HeadMap (< 103): " + map.headMap(103));
        System.out.println("TailMap (>= 103): " + map.tailMap(103));
        System.out.println("SubMap (101 to 104): " + map.subMap(101, 104)); // 104 excluded

        // 6. descendingMap() - Reverses the sorting order
        System.out.println("Descending Map: " + map.descendingMap());

        // 7. pollFirstEntry() & pollLastEntry() - Retrieves AND removes first/last entries
        System.out.println("Polled First: " + map.pollFirstEntry());
        System.out.println("Polled Last: " + map.pollLastEntry());
        System.out.println("Map after polling: " + map);
    }
}

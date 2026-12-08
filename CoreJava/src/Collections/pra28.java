package Collections;

import java.util.TreeMap;

public class pra28 {

    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<Integer, String>();

        // Adds entries in sorted ascending order by key
        map.put(103, "free");
        map.put(101, "nisha");
        map.put(104, "max");
        map.put(102, "grey");
        
        System.out.println(map.size());
        
        System.out.println("Lower Key than 103: " + map.lowerKey(103));   
        System.out.println("Higher Key than 102: " + map.higherKey(102));
        
        System.out.println("Lower Key than 103: " + map.lowerEntry(103));  
        System.out.println("Higher Key than 102: " + map.higherEntry(102));
        
        System.out.println("HeadMap (< 103): " + map.headMap(103));
        System.out.println("TailMap (>= 103): " + map.tailMap(103));
        System.out.println("SubMap (101 to 104): " + map.subMap(101, 104));
        
        System.out.println("Descending Map: " + map.descendingMap());
        
        System.out.println("Polled First: " + map.pollFirstEntry());
        System.out.println("Polled Last: " + map.pollLastEntry());
        System.out.println("Map after polling: " + map);
        
        System.out.println(map.size());
        
    }
}
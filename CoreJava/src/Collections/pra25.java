package Collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class pra25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedHashMap<Integer, String> map = new LinkedHashMap<Integer, String>();
		
		map.put(101, "nisha");
		map.put(102, "grey");
		map.put(103, "free");
		map.put(104, "max");
		map.put(null, "tyson");
		
		System.out.println(map);
		
		System.out.println(map.get(101));
		System.out.println(map.getOrDefault(101,"not found"));
		map.putIfAbsent(105, "shu");
		System.out.println(map);
	    System.out.println("All Keys: " + map.keySet());
        System.out.println("All Values: " + map.values());
        
        map.keySet().forEach(k->System.out.println(k+" "+map.get(k)));
        
        System.out.println("Contains key 106? " + map.containsKey(106));
        System.out.println("Contains value 'max'? " + map.containsValue("max"));
		
        map.replace(103, "freedom");
        System.out.println("After replace(103): " + map);
		
	}

}

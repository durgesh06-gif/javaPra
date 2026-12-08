package Collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class pra24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeMap<Integer, String> map = new TreeMap<Integer, String>((a,b)->b-a);
		
		map.put(101, "nisha");
		map.put(102, "grey");
		map.put(103, "free");
		map.put(104, "max");
//		map.put(null, "tyson");
		
		System.out.println(map);
	}

}

//package Collections;
//
//import java.util.HashSet;
//
//public class pra15 {
//
//	public static void main(String[] args) {
//		HashSet<String> set = new HashSet<>();
//		set.add("red");
//		set.add("green");
//		set.add("blue");
//		set.add("red");
//		set.add("blue");
//		System.out.println(set);
//	}
//
//}


package Collections;

import java.util.Arrays;
import java.util.HashSet;

public class pra15 {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<>(Arrays.asList("red", "green", "blue", "red", "blue"));
		System.out.println(set);
	}

}

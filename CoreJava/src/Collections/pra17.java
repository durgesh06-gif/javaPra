package Collections;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class pra17 {

	public static <E> void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		set.add(10);
		set.add(20);
		set.add(50);
		set.add(60);
		set.add(10);
		set.add(null);
		
		System.out.println(set);
	}

}

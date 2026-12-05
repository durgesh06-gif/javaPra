package Collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class pra13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(12,23,44,56,23,44);
		
		HashSet<Integer> hashSet = new HashSet<Integer>(list);
		System.err.println(hashSet);
	}

}

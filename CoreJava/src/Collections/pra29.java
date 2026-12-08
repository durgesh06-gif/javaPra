package Collections;

import java.util.ArrayList;

public class pra29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(12);
		list.add(124);
		list.add(134);
		list.add(156);
		list.add(159);
		list.add(168);
		
		System.out.println(list);
		
		list.stream().forEach((n)->System.out.println(n));
		list.stream().forEach((n)->System.out.println(n));
	}

}

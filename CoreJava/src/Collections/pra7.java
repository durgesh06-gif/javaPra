package Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class pra7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


        LinkedList<Integer> i = new LinkedList<Integer>();
        i.add(23);
        i.add(34);
        i.add(45);
        i.add(75);
        i.add(83);
        i.add(29);
        
//        i.forEach((n)->System.out.println(n));
//        i.removeIf(n -> n < 50);
//        System.out.println(i);
        
        Iterator<Integer> iterator = i.iterator();
        while(iterator.hasNext()) {
        	System.out.println(iterator.next());
        }
        }

}

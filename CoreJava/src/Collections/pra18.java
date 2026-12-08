package Collections; 

import java.util.TreeSet; 

public class pra18 { 
    public static void main(String[] args) { 
        TreeSet<Integer> set = new TreeSet<Integer>(); 
        
        set.add(10); 
        set.add(50); 
        set.add(100); 
        set.add(60); 
        set.add(40); 
        
        System.out.println("Set: " + set); 
        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
        System.out.println("Higher than 50: " + set.higher(50));
        System.out.println("Lower than 50: " + set.lower(50));
        System.out.println("Ceiling of 45: " + set.ceiling(45));
        System.out.println("Floor of 45: " + set.floor(45));
        System.out.println("Size: " + set.size());
        System.out.println("Contains 60: " + set.contains(60));
        System.out.println("HeadSet: " + set.headSet(50));
        System.out.println("TailSet: " + set.tailSet(50));
        System.out.println("SubSet: " + set.subSet(40, 100));
        System.out.println("Descending Set: " + set.descendingSet());
        System.out.println("Poll First: " + set.pollFirst());
        System.out.println("Poll Last: " + set.pollLast());
        System.out.println("Set After Polls: " + set);
        
        set.clear();
        System.out.println("Is Empty: " + set.isEmpty());
    } 
}

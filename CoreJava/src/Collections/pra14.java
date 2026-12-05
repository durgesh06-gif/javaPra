package Collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Arrays;

public class pra14 {
    public static void main(String[] args) {
        // 1. Create a HashSet
        HashSet<String> set = new HashSet<>();

        // 2. add(E e) - Adds unique elements (duplicates are ignored)
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");
        set.add("Apple"); // Duplicate, will not be added
        System.out.println("Initial Set: " + set);

        // 3. contains(Object o) - Checks if an element exists
        System.out.println("Contains 'Banana'? " + set.contains("Banana"));

        // 4. size() - Returns the number of elements
        System.out.println("Size of set: " + set.size());

        // 5. remove(Object o) - Removes a specific element
        set.remove("Banana");
        System.out.println("After removing 'Banana': " + set);

        // 6. Iterating through a HashSet
        System.out.print("Iterating (for-each): ");
        for (String fruit : set) {
            System.out.print(fruit + " ");
        }
        System.out.println();

        System.out.print("Iterating (Iterator): ");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 7. Bulk / Set Operations (addAll, retainAll, removeAll)
        HashSet<String> otherSet = new HashSet<>(Arrays.asList("Cherry", "Date", "Elderberry"));

        // Union: addAll()
        HashSet<String> union = new HashSet<>(set);
        union.addAll(otherSet);
        System.out.println("Union (addAll): " + union);

        // Intersection: retainAll()
        HashSet<String> intersection = new HashSet<>(set);
        intersection.retainAll(otherSet);
        System.out.println("Intersection (retainAll): " + intersection);

        // Difference: removeAll()
        HashSet<String> difference = new HashSet<>(set);
        difference.removeAll(otherSet);
        System.out.println("Difference (removeAll): " + difference);

        // 8. clear() & isEmpty() - Empties the set and checks if empty
        set.clear();
        System.out.println("Is set empty after clear()? " + set.isEmpty());
    }
}

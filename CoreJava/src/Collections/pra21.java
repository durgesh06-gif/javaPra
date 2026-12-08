package Collections;

import java.util.ArrayDeque;

public class pra21 {

    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<Integer>();
        
        // --- 1. ADD METHODS (Inserting elements) ---
        deque.add(24);         // Adds to the tail (back)
        deque.add(94);
        deque.add(74);
        deque.add(94);
        deque.add(27);
        
        deque.addFirst(324);   // Inserts at the front
        deque.addLast(500);    // Inserts at the back (same as add)
        
        // offer methods return false instead of throwing an exception if the deque is full
        deque.offerFirst(111); // Inserts at the very front
        deque.offerLast(999);  // Inserts at the very back

        System.out.println("Initial Deque: " + deque);
        
        // --- 2. PEEK METHODS (Looking at elements without removing them) ---
        System.out.println("\nFirst Element (peekFirst): " + deque.peekFirst());
        System.out.println("Last Element (peekLast): " + deque.peekLast());
        System.out.println("Head Element (element): " + deque.element()); // Throws exception if empty

        // --- 3. REMOVE METHODS (Extracting elements) ---
        System.out.println("\nRemoved from Front (pollFirst): " + deque.pollFirst());
        System.out.println("Removed from Back (pollLast): " + deque.pollLast());
        
        // removeFirst/removeLast will throw an NoSuchElementException if the deque is empty
        System.out.println("Removed First (removeFirst): " + deque.removeFirst()); 
        
        System.out.println("Deque after removals: " + deque);

        // --- 4. UTILITY METHODS ---
        System.out.println("\nContains 74? " + deque.contains(74));
        System.out.println("Size of Deque: " + deque.size());
        
        // Remove a specific occurrence
        deque.removeFirstOccurrence(94); // Removes the first 94 it finds
        System.out.println("After removing first occurrence of 94: " + deque);

        // Clear everything
        deque.clear();
        System.out.println("Is Deque empty after clear()? " + deque.isEmpty());
    }
}

package Collections;

import java.util.LinkedList;

public class pra2 {

    public static void main(String[] args) {

        LinkedList<Integer> i = new LinkedList<Integer>();
        i.add(23);
        i.add(34);
        i.add(45);
        i.add(75);
        i.add(83);
        i.add(29);

        System.out.println("Initial list: " + i);                 // [23, 34, 45, 75, 83, 29]

        // --- Add / Insert ---
        i.add(10);
        System.out.println("After add(10): " + i);                // [23, 34, 45, 75, 83, 29, 10]

        i.add(0, 20);
        System.out.println("After add(0, 20): " + i);             // [20, 23, 34, 45, 75, 83, 29, 10]

        i.addFirst(5);
        System.out.println("After addFirst(5): " + i);          // [5, 20, 23, 34, 45, 75, 83, 29, 10]

        i.addLast(30);
        System.out.println("After addLast(30): " + i);          // [5, 20, 23, 34, 45, 75, 83, 29, 10, 30]

        // --- Read / Get ---
        System.out.println("get(1): " + i.get(1));              // 20
        System.out.println("getFirst(): " + i.getFirst());      // 5
        System.out.println("getLast(): " + i.getLast());        // 30
        System.out.println("peek(): " + i.peek());              // 5
        System.out.println("peekLast(): " + i.peekLast());      // 30

        // --- Update ---
        i.set(1, 99);
        System.out.println("After set(1, 99): " + i);           // [5, 99, 23, 34, 45, 75, 83, 29, 10, 30]

        // --- Search & Info ---
        System.out.println("size(): " + i.size());              // 10
        System.out.println("isEmpty(): " + i.isEmpty());        // false
        System.out.println("contains(10): " + i.contains(10));  // true
        System.out.println("indexOf(10): " + i.indexOf(10));    // 8
        System.out.println("lastIndexOf(10): " + i.lastIndexOf(10)); // 8

        // --- Remove / Delete ---
        System.out.println("remove(): " + i.remove());          // 5  -> [99, 23, 34, 45, 75, 83, 29, 10, 30]
        System.out.println("remove(1): " + i.remove(1));        // 23 -> [99, 34, 45, 75, 83, 29, 10, 30]

        i.remove(Integer.valueOf(99));
        System.out.println("After remove(value 99): " + i);     // [34, 45, 75, 83, 29, 10, 30]

        i.add(40);
        i.add(50);
        i.add(60);
        System.out.println("List refilled: " + i);              // [34, 45, 75, 83, 29, 10, 30, 40, 50, 60]

        System.out.println("removeFirst(): " + i.removeFirst()); // 34 -> [45, 75, 83, 29, 10, 30, 40, 50, 60]
        System.out.println("removeLast(): " + i.removeLast());   // 60 -> [45, 75, 83, 29, 10, 30, 40, 50]
        System.out.println("poll(): " + i.poll());               // 45 -> [75, 83, 29, 10, 30, 40, 50]
        System.out.println("pollLast(): " + i.pollLast());       // 50 -> [75, 83, 29, 10, 30, 40]

        // --- Stack Operations ---
        i.push(50);
        System.out.println("After push(50): " + i);             // [50, 75, 83, 29, 10, 30, 40]
        System.out.println("pop(): " + i.pop());                // 50 -> [75, 83, 29, 10, 30, 40]

        // --- Clear ---
        i.add(100);
        i.clear();
        System.out.println("After clear(): " + i);              // []
        System.out.println("isEmpty() now: " + i.isEmpty());    // true
    }
}

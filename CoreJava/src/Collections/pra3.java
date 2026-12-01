package Collections;

import java.util.LinkedList;

public class pra3 {

    public static void main(String[] args) {

        LinkedList<String> product = new LinkedList<String>();
        product.add("Laptop");
        product.add("Mouse");
        product.add("Keyboard");
        product.add("Monitor");
        product.add("Printer");
        product.add("Scanner");

        System.out.println("Initial list: " + product);

        // --- Add / Insert ---
        product.add("Headset");
        System.out.println("After add(Headset): " + product);

        product.add(0, "Webcam");
        System.out.println("After add(0, Webcam): " + product);

        product.addFirst("Charger");
        System.out.println("After addFirst(Charger): " + product);

        product.addLast("Speaker");
        System.out.println("After addLast(Speaker): " + product);

        // --- Read / Get ---
        System.out.println("get(1): " + product.get(1));                 // Webcam
        System.out.println("getFirst(): " + product.getFirst());         // Charger
        System.out.println("getLast(): " + product.getLast());           // Speaker
        System.out.println("peek(): " + product.peek());                 // Charger
        System.out.println("peekLast(): " + product.peekLast());         // Speaker

        // --- Update ---
        product.set(1, "Smartwatch");
        System.out.println("After set(1, Smartwatch): " + product);

        // --- Search & Info ---
        System.out.println("size(): " + product.size());                 // 10
        System.out.println("isEmpty(): " + product.isEmpty());           // false
        System.out.println("contains(Mouse): " + product.contains("Mouse")); // true
        System.out.println("indexOf(Mouse): " + product.indexOf("Mouse"));   // 3
        System.out.println("lastIndexOf(Mouse): " + product.lastIndexOf("Mouse")); // 3

        // --- Remove / Delete ---
        System.out.println("remove(): " + product.remove());             // Charger
        System.out.println("remove(1): " + product.remove(1));           // Laptop

        product.remove("Smartwatch");
        System.out.println("After remove(Smartwatch): " + product);

        product.add("Tablet");
        product.add("Router");
        product.add("Cable");
        System.out.println("List refilled: " + product);

        System.out.println("removeFirst(): " + product.removeFirst());   // Mouse
        System.out.println("removeLast(): " + product.removeLast());     // Cable
        System.out.println("poll(): " + product.poll());                 // Keyboard
        System.out.println("pollLast(): " + product.pollLast());         // Router

        // --- Stack Operations ---
        product.push("SSD");
        System.out.println("After push(SSD): " + product);
        System.out.println("pop(): " + product.pop());                   // SSD

        // --- Clear ---
        product.add("USB");
        product.clear();
        System.out.println("After clear(): " + product);                 // []
        System.out.println("isEmpty() now: " + product.isEmpty());       // true
    }
}

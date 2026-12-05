package Collections;

import java.util.ArrayList;


public class pra5 {
    public static void main(String[] args) {
        ArrayList<Products> pro = new ArrayList<Products>();
        pro.add(new Products(12, "laptop", 45000));
        pro.add(new Products(13, "mobile", 40000));
        pro.add(new Products(14, "pc", 55000));
        pro.add(new Products(15, "pod", 2500));

        // Sort by price (ascending) using a Lambda Expression
        pro.sort((o1, o2) -> Integer.compare(o1.getPrice(), o2.getPrice()));
        
        pro.sort((o1, o2) -> Integer.compare(o1.getName(), o2.getName()));


        // Print the sorted list
        for (Products p : pro) {
            System.out.println(p);
        }
    }
}

package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import Encapsulation.Products; // Ensure the class name matches your file (Products vs product)

public class pra6 {
    public static void main(String[] args) {
        ArrayList<Products> pro = new ArrayList<Products>();
        pro.add(new Products(12, "laptop", 45000));
        pro.add(new Products(13, "mobile", 40000));
        pro.add(new Products(14, "pc", 55000));
        pro.add(new Products(15, "pod", 2500));

        // Sort the list using an anonymous Comparator class (sorting by price ascending)
        Collections.sort(pro, new Comparator<Products>() {
            @Override
            public int compare(Products o1, Products o2) {
                // Replace getPrice() with o1.price if the field is public
                return Integer.compare(o1.getPrice(), o2.getPrice());
            }
        });

        // Print the sorted products
        for (Products p : pro) {
            System.out.println(p);
        }
    }
}

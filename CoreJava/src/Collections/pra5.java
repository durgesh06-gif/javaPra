package Collections;

import java.util.ArrayList;

public class pra5 {
    public static void main(String[] args) {

        ArrayList<Products> pro = new ArrayList<Products>();
        pro.add(new Products(12, "laptop", 45000));
        pro.add(new Products(13, "mobile", 40000));
        pro.add(new Products(14, "pc", 55000));
        pro.add(new Products(15, "pod", 2500));

     
        System.out.println("Total products: " + pro.size())

       
        int totalPrice = 0;
        for (Products p : pro) {
            totalPrice += p.getPrice();
        }
        System.out.println("Total price: " + totalPrice);
    }
}

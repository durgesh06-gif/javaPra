package Collections;

import java.util.concurrent.CompletableFuture;

public class Products2 implements Comparable<Products2> {
	

    private int id = 12;
    private String name = "name";
    private int price = 1200;

    public Products2() {
        super();
    }

    public Products2(int id, String name, int price) {
        super();
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Products [id=" + id + ", name=" + name + ", price=" + price + "]";
    }

	@Override
	public int compareTo(Products2 o) {
		// TODO Auto-generated method stub
		return this.price-o.price;
	}
}

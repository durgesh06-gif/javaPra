package Collections;

import java.util.HashSet;
import java.util.Scanner;

public class pra16 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashSet<String> set = new HashSet<>();

		System.out.print("How many colors do you want to enter? ");
		int n = sc.nextInt();

		System.out.println("Enter " + n + " colors:");
		for (int i = 0; i < n; i++) {
			set.add(sc.next());
		}

		System.out.println("Unique colors :");
		for (String color : set) {
			System.out.println(color.toLowerCase());
		}

		sc.close();
	}

}

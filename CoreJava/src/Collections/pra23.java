package Collections;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Scanner;

public class pra23 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	ArrayDeque<Patient> patients = new ArrayDeque<Patient>();
	
	for(int i=1;i<=3;i++)
	{
		System.out.println("Enter name");
		String name = sc.nextLine();
		
		
		
		System.out.println("Is it emegency ??? y/n");
		char isEmergency = sc.next().charAt(0);
		
		sc.nextLine();
		
		boolean emergency=isEmergency=='y'? true:false;
		
		if(emergency)
			patients.addFirst(new Patient(name,emergency ));
		else
			patients.add(new Patient(name,emergency ));
				
		
		
		
	}
	
	patients.forEach(p->System.out.println(p));
	
	
}
}

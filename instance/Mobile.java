package com.instance;

public class Mobile {
	public static String Store;
	String brand;
	int price;
	void showDetails() {
		System.out.println("Store Name:"+Store);
		System.out.println("Mobile Brand:"+brand);
		System.out.println("Mobile Price:"+price);
	}
	
	public static void main(String[] args) {
		Store = "Prasad Tech IN Telugu";
		Mobile m1= new Mobile();
		m1.brand ="Apple";
		m1.price =12000;
		
		Mobile m2= new Mobile();
		m2.brand ="Samsung";
		m2.price =90000;
		
		m1.showDetails();
		m2.showDetails();
		
		
		

	}

}

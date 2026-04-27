package com.Practice1;

public class ATMBalance {
	public static void printATM(String name ,double Balance) {
		System.out.println("Account Holder Name: " +name);
		System.out.println("Account Balance: " +Balance);
		
		
	}

	public static void main(String[] args) {
		printATM("Ravi",100000.00);
		printATM("Ram",6580000.00);
		printATM("Bhargava",8666283.00);
		printATM("Rupa",875000.00);
		
		
	}

}

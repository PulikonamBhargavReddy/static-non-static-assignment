package com.Practice1;

public class FoodBill {
	public static void billgenerate(String item,int quantity,double price) {
		double total = quantity*price;
		System.out.println(total);
	}

	public static void main(String[] args) {
		billgenerate("Dosa",10,30.0);
		billgenerate("Pizza",2,100.00);
		billgenerate("Vada",12,30.0);
		billgenerate("Burger with extra cheese",5,150.0);
		

	}

}

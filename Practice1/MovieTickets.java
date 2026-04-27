package com.Practice1;

public class MovieTickets {
	static void generateticket(String MovieName,int Tickets,double Price) {
		double total = Tickets * Price;
		
		System.out.println("Movie Name:"+MovieName);
		System.out.println("No of Tickets:"+ Tickets);
		System.out.println("Cost Each:"+ Price);
		System.out.println("Total Cost:"+  total);
		
	}

	public static void main(String[] args) {
		generateticket("jersey", 5 ,150.0);
		

	}

}

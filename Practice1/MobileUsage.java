package com.Practice1;

public class MobileUsage {
	static void telecome(String Name,double usedData,double total) {
        double remaining = total - usedData;
        System.out.println("User Name: " + Name);
        System.out.println("Total Data: " + total + " GB");
        System.out.println("Used Data: " + usedData + " GB");
        System.out.println("Remaining Data: " + remaining + " GB");
		
	}

	public static void main(String[] args) {
		telecome("Bhargava", 6.5 ,12);
		

	}

}

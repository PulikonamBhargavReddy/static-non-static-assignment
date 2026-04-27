package com.instance;

public class LibraryRecords {
	static String LibraryName;
	String tittle;
	String author;
	void displayinfo() {
		System.out.println("Library Name:"+ LibraryName);
		System.out.println("Book Name:"+ tittle);
		System.out.println("Book Author:"+ author);
	}
	
	public static void main(String[] args) {
		LibraryName = "AustinLibrary";
		LibraryRecords B1= new LibraryRecords();
		B1.tittle = "Letters to love";
		B1.author = "Kadali";
		
		LibraryRecords B2= new LibraryRecords();
		B2.tittle = "The Book of understanding";
		B2.author = "Osho";
		
		B1.displayinfo();
		
		
		

	}

}

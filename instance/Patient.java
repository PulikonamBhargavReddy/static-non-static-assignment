package com.instance;

public class Patient {
	public static String hospitalName;
	String patientName;
	int age;
	void printDetails() {
		System.out.println("Hospital Name:"+hospitalName);
		System.out.println("PatientName:"+patientName);
		System.out.println("Patient Age:"+age);
	}
	

	public static void main(String[] args) {
		hospitalName ="City Care Hospital";
		Patient p1= new Patient();
		p1.patientName ="John Doe";
		p1.age = 45;
		
		Patient p2= new Patient();
		p2.patientName ="John Doe";
		p2.age = 45;
		
		p1.printDetails();
		p2.printDetails();
		
		

	}

}

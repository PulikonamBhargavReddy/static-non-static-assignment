package com.Practice1;

public class Salaryslip {
	static void generateSalary(String name, double basic) {
        double hra = basic * 0.20;
        double da = basic * 0.10;
        double total = basic + hra + da;
	
	System.out.println("Employee Name: " + name);
    System.out.println("Basic Salary: " + basic);
    System.out.println("HRA (20%): " + hra);
    System.out.println("DA (10%): " + da);
    System.out.println("Total Salary: " + total);
}


	public static void main(String[] args) {
		generateSalary("Bhargava",100000.0);
		generateSalary("Sai",90000.0);
		generateSalary("Lakshmi",200000.0);

	}

}

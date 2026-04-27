package com.Practice1;

public class Percentage {
	public static void studPercentage(String name,int a,int b,int c) {
		double studPercentage = (a+b+c)/3;
		System.out.println("Percentage= "+studPercentage);
	}

	public static void main(String[] args) {
		studPercentage("Bhargava",76,83,92);
		studPercentage("Yashwitha",86,94,88);
		studPercentage("Sai",41,91,81);
		studPercentage("Rakshith",81,91,93);
		studPercentage("Akshit",93,91,89);

	}

}

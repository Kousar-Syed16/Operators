package com.codegnan.operators;

import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your salary:");
		double sal = scanner.nextDouble();
		double tax = (sal<300000)?sal*0.05:(300000>=sal&&sal<=1000000)?sal*0.10:sal*0.15;
		double bonus = (sal>2000000)?tax*0.99:tax;
		System.out.println("Tax:"+tax+"Bonus:"+bonus);
		

	}

}

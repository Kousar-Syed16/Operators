package com.codegnan.operators;

import java.util.Scanner;

public class CalculateRemainingAmount {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the purchase Amount:");
		double purchaseAmount = scanner.nextDouble();	
		double discount = (purchaseAmount >= 100)?0.2:(purchaseAmount >= 50)?0.1:0.0;
		double discountAmount = purchaseAmount * discount;
		double remainingAmount = purchaseAmount - discountAmount;
		System.out.println("After discount pay the remaining amount is:"+remainingAmount);
	}

}

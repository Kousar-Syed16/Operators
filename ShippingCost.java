package com.codegnan.operators;

import java.util.Scanner;

public class ShippingCost {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter weight:");
		double weight = scanner.nextDouble();
		System.out.println("Enter distance:");
		double distance = scanner.nextDouble();
		double baseCost = (weight > 10)?150:(weight >= 5 && weight <= 10 && distance >= 100 && distance <= 500)?100:
			(weight < 5&& distance < 100)?50:0;
		double totalCost = (distance > 500)? baseCost * 1.10: baseCost;
		System.out.println("Total Shipping Cost:"+totalCost);

	}

}

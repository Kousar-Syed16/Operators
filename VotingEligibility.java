package com.codegnan.operators;

import java.util.Scanner;

public class VotingEligibility {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = scanner.nextInt();
		
		//exp1?exp2:exp3
		String eligible = age>=18?"eligible":"not eligible";
		System.out.println(eligible);

	}

}

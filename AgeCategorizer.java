package com.codegnan.operators;

import java.util.Scanner;

public class AgeCategorizer {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Age:");
		int age = scanner.nextInt();
		String category = (age<12)?"child":(age>=12&&age<=19)?"teenager":(age>=20&&age<=64)?"adult":"senior";
		System.out.println(category);
		

	}

}

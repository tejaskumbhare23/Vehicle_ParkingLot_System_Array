package com.expo.vps.validation;

import java.util.Scanner;

public class Validation {

	
	public static int vehicleNumber() {
		System.out.println("Enter Vehicle Number ;");
		Scanner sc=new Scanner(System.in);
		int number=sc.nextInt();
		if(number>999 && number<10000) {
			return number;
		}
		else {
			System.out.println("Invalid Number ,Plz added 4 digit Vehicle Number");
			return vehicleNumber();
		}
		
	}
}

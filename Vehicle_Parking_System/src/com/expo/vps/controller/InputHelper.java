package com.expo.vps.controller;

import java.util.Scanner;

import com.expo.vps.service.ParkingService;
import com.expo.vps.service.ParkingServiceImpl;

public class InputHelper {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ParkingService ps = new ParkingServiceImpl();
		boolean flag = true;
		while (flag) {

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.println("///PARKING LOT MANAGEMENT SYSTEM ///");
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.println("================================");
			System.out.println("|| 1.ADD VEHICLE              ||");
			System.out.println("|| 2.DISPLAY ALL VEHICLES     ||");
			System.out.println("|| 3.SEARCH VEHICLE BY NUMBER ||");
			System.out.println("|| 4.COUNT VEHICLES BY  TYPE  ||");
			System.out.println("|| 5.EXIT                     ||");
			System.out.println("================================");

			System.out.println("Select the Option in Between 1 To 5");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				ps.addVehicle();
				break;

			case 2:
				ps.displayVehicle();
				break;

			case 3:
				ps.searchVehicle();
				break;

			case 4:
				ps.countVehicleByType();
				break;

			case 5:
				flag = false;
				break;

			default:
				System.out.println("Invalid Choice, Plz Enter Correct Choice...");

			}

		}
		System.out.println("Thanks For Visiting Parking Lot Management System");
		System.out.println("Do Visit Again...");
		System.out.println("^^^^^  HAPPY JOURNEY  ^^^^^");

	}
}

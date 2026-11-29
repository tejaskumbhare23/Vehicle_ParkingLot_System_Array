package com.expo.vps.service;

import java.util.Scanner;

import com.expo.vps.model.Vehicle;
import com.expo.vps.validation.Validation;

public class ParkingServiceImpl implements ParkingService {

	Scanner sc=new Scanner(System.in);
	Vehicle[] arrayOfVehicle=new Vehicle[3];
	boolean isAdded=false;
	int count=0;
	
	@Override
	public void addVehicle() {

		if(count<arrayOfVehicle.length) {
		
			Vehicle vehicle=new Vehicle();

			int vehicleNumber = Validation.vehicleNumber();
			vehicle.setVehicleNumber(vehicleNumber);
			
			System.out.println("Enter Owner Name :");
			vehicle.setOwnerName(sc.next());
			
			System.out.println("Enter Vehicle Type :");
			vehicle.setVehicleType(sc.next());
			
			arrayOfVehicle[count]=vehicle;
			count++;
			isAdded=true;
			System.out.println("Vehicle Added Successfully....");
			System.out.println("Parking Space Available Now is "+(arrayOfVehicle.length-count));
		}else {
			System.out.println("Currently Parking Lot is Full !!!");
		}
	}

	@Override
	public void displayVehicle() {

		if(isAdded) {
			for(Vehicle v:arrayOfVehicle) {
				if(v!=null) {
				System.out.println("Vehicle Number :"+v.getVehicleNumber());
				System.out.println("Owner Name :"+v.getOwnerName());
				System.out.println("Vehicle Type :"+v.getVehicleType());
				System.out.println("---------------------");
			}
		}
		}else {
			System.out.println("No Vehicle Is Present in Parking Lot...");
		}
	}

	@Override
	public void searchVehicle() {

		if(count>0) {
			System.out.println("Enter Vehicle Number To Search ");
			int number=sc.nextInt();
			boolean isFound=false;
			for(Vehicle v:arrayOfVehicle) {
				if(v!=null && v.getVehicleNumber()==number) {
					System.out.println("Vehicle found of Number = "+number);
					System.out.println("Vehicle Number :"+v.getVehicleNumber());
					System.out.println("Owner Name :"+v.getOwnerName());
					System.out.println("Vehicle Type :"+v.getVehicleType());
					isFound=true;
					break;
				}
			}if(!isFound) {
					System.out.println("No such Vehicle with number "+number+" is present");
				}
			
		}else {
			System.out.println("No Vehicle Is Present in Parking Lot...");
		}
		
	}

	@Override
	public void countVehicleByType() {

		if(isAdded) {
			System.out.println("Enter Vehicle Type ");
			String type=sc.next();
			int count=0;
			for(Vehicle v:arrayOfVehicle) {
				if(v!=null && v.getVehicleType().equalsIgnoreCase(type)) {
					count++; 
					
				}
			}	
				if(count>0) {
				System.out.println(count +" "+type+" are Presents ");
				}else {
					System.out.println("No such type of Vehicle is present");
				}
			
			
		}else {
			System.out.println("No Vehicle Is Present in Parking Lot...");

		}
	}
}
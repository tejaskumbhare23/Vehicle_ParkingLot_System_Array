package com.expo.vps.model;

public class Vehicle {

	private int vehicleNumber;
	private String ownerName;
	private String vehicleType;

	
	
	public int getVehicleNumber() {
		return vehicleNumber;
	}



	public void setVehicleNumber(int vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}



	public String getOwnerName() {
		return ownerName;
	}



	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}



	public String getVehicleType() {
		return vehicleType;
	}



	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}



	@Override
	public String toString() {
		return "Vehicle [vehicleNumber=" + vehicleNumber + ", ownerName=" + ownerName + ", vehicleType=" + vehicleType
				+ "]";
	}
	
	
}

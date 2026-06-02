package com.demo.model;

public class ElectricVehicle extends Vehicle {
	
	private double batteryCapacity;
	private double chargingTime;
	
	

	public ElectricVehicle(int vehicleId, String vehiclename, double price, String status, double batteryCapacity,
			double chargingTime) {
		super(vehicleId, vehiclename, price, status);
		this.batteryCapacity = batteryCapacity;
		this.chargingTime = chargingTime;
	}



	@Override
	public String toString() {
		return "ElectricVehicle [" + super.toString() + ", batteryCapacity=" + batteryCapacity + ", chargingTime=" + chargingTime + "]";
	}
	
	
	
	

}

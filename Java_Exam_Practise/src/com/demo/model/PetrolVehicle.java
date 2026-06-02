package com.demo.model;

public class PetrolVehicle extends Vehicle {
	
	private String fuelType;
	private double mileage;
	
	public PetrolVehicle(int vehicleId, String vehiclename, double price, String status, String fuelType,
			double mileage) {
		super(vehicleId, vehiclename, price, status);
		this.fuelType = fuelType;
		this.mileage = mileage;
	}

	@Override
	public String toString() {
		return "PetrolVehicle [" + super.toString() + ",fuelType=" + fuelType + ", mileage=" + mileage + "]";
	}
	
	
	
	

}

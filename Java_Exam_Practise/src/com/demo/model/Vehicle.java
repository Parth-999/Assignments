package com.demo.model;

public abstract class Vehicle {
	
	private int vehicleId;
	private String vehiclename;
	private double price;
	private String status;
	

	public Vehicle(int vehicleId, String vehiclename, double price, String status) {
		
		this.vehicleId = vehicleId;
		this.vehiclename = vehiclename;
		this.price = price;
		this.status = status;
	}


	public int getVehicleId() {
		return vehicleId;
	}


	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}


	public String getVehiclename() {
		return vehiclename;
	}


	public void setVehiclename(String vehiclename) {
		this.vehiclename = vehiclename;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}
	
	public int hashcode()
	{
		return vehicleId;
	}
	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Vehicle))
			return false;
		Vehicle v = (Vehicle) obj;
		return this.vehicleId == v.vehicleId;
	
	}


	@Override
	public String toString() {
		return "Vehicle [vehicleId=" + vehicleId + ", vehiclename=" + vehiclename + ", price=" + price + ", status="
				+ status + "]";
	}
	
	
	

}

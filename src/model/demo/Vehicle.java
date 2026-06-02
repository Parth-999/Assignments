package model.demo;

public abstract class Vehicle {
	
	private int vehicleId;
	private String vehicleName;
	private double price;
	private String status;
	
	public Vehicle(int vehicleId, String vehicleName, double price, String status) {
		super();
		this.vehicleId = vehicleId;
		this.vehicleName = vehicleName;
		this.price = price;
		this.status = status;
	}
	public int getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getVehicleName() {
		return vehicleName;
	}
	public void setVehicleName(String vehicleName) {
		this.vehicleName = vehicleName;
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
	@Override
	public String toString() {
		return "Vehicle [vehicleId=" + vehicleId + ", vehicleName=" + vehicleName + ", price=" + price + ", status="
				+ status + "]";
	}
	
	

}

package model.demo;

public class PetrolVehicle extends Vehicle{
	
	private String fuelType;
	private double mileage;
	
	
	public PetrolVehicle(int vehicleId, String vehicleName, double price, String status, String fuelType,
			double mileage) {
		super(vehicleId, vehicleName, price, status);
		this.fuelType = fuelType;
		this.mileage = mileage;
	}
	public String getFuelType() {
		return fuelType;
	}
	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	public double getMileage() {
		return mileage;
	}
	public void setMileage(double mileage) {
		this.mileage = mileage;
	}
	@Override
	public String toString() {
		return "PetrolVehicle [" + super.toString() + ",fuelType=" + fuelType + ", mileage=" + mileage + "]";
	}
	
	

}

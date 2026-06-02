package model.demo;

public class ElectricVehicle extends Vehicle{
	
	private double batteryCapacity;
	private double chargingTime;
	
	public ElectricVehicle(int vehicleId, String vehicleName, double price, String status, double batteryCapacity,
			double chargingTime) {
		super(vehicleId, vehicleName, price, status);
		this.batteryCapacity = batteryCapacity;
		this.chargingTime = chargingTime;
	}

	public double getBatteryCapacity() {
		return batteryCapacity;
	}

	public void setBatteryCapacity(double batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}

	public double getChargingTime() {
		return chargingTime;
	}

	public void setChargingTime(double chargingTime) {
		this.chargingTime = chargingTime;
	}

	@Override
	public String toString() {
		return "ElectricVehicle [" + super.toString() + ",batteryCapacity=" + batteryCapacity + ", chargingTime=" + chargingTime + "]";
	}
	
	

}

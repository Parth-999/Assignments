package model.demo;

public abstract class Flight {
	
	private int flightId;
	private String flightname;
	private int capacity;
	private double fare;
	private String status;
	
	
	public Flight(int flightId, String flightname, int capacity, double fare, String status) {
		this.flightId = flightId;
		this.flightname = flightname;
		this.capacity = capacity;
		this.fare = fare;
		this.status = status;
	}
	public int getFlightId() {
		return flightId;
	}
	public void setFlightId(int flightId) {
		this.flightId = flightId;
	}
	public String getFlightname() {
		return flightname;
	}
	public void setFlightname(String flightname) {
		this.flightname = flightname;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	public double getFare() {
		return fare;
	}
	public void setFare(double fare) {
		this.fare = fare;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Flight [flightId=" + flightId + ", flightname=" + flightname + ", capacity=" + capacity + ", fare="
				+ fare + ", status=" + status + "]";
	}
	
	

}

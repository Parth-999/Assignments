package model.demo;

public class InternationalFlight extends Flight {
	
	private String countryName;
	private String passportRequired;
	
	
	public InternationalFlight(int flightId, String flightname, int capacity, double fare, String status,
			String countryName, String passportRequired) {
		super(flightId, flightname, capacity, fare, status);
		this.countryName = countryName;
		this.passportRequired = passportRequired;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}
	public String isPassportRequired() {
		return passportRequired;
	}
	public void setPassportRequired(String passportRequired) {
		this.passportRequired = passportRequired;
	}
	@Override
	public String toString() {
		return "InternationalFlight [" + super.toString() + ",countryName=" + countryName + ", passportRequired=" + passportRequired + "]";
	}
	
	

}

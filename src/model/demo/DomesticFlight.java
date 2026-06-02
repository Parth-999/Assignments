package model.demo;

public class DomesticFlight extends Flight {
	
	private String stateName;
	private String terminalNumber;
	
	
	public DomesticFlight(int flightId, String flightname, int capacity, double fare, String status, String stateName,
			String terminalNumber) {
		super(flightId, flightname, capacity, fare, status);
		this.stateName = stateName;
		this.terminalNumber = terminalNumber;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
	public String getTerminalNumber() {
		return terminalNumber;
	}
	public void setTerminalNumber(String terminalNumber) {
		this.terminalNumber = terminalNumber;
	}
	@Override
	public String toString() {
		return "DomesticFlight [" + super.toString() + ",stateName=" + stateName + ", terminalNumber=" + terminalNumber + "]";
	}
	
	

}

package service.demo;

import java.util.List;

import model.demo.Flight;

public interface FlightService {

	boolean addFlight(int ch);

	boolean removeById(int fid);

	boolean updateFare(int fid, double udf);

	boolean updateStatus(int fid);

	boolean updateCancelStatus(int fid);

	List<Flight> displayAll();

	List<Flight> displayByType(int fty);

	List<Flight> displayByFareRange(double fareLimit);

	List<Flight> sortByFare();

	List<Flight> searchByName(String fnm);

}

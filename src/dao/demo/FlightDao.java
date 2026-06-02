package dao.demo;

import java.util.List;

import model.demo.Flight;

public interface FlightDao {

	boolean save(Flight f);

	boolean deleteById(int fid);

	boolean modifyFare(int fid, double udf);

	boolean modifyStatus(int fid);

	boolean modifyCancelStatus(int fid);

	List<Flight> getAll();

	List<Flight> getByType(int fty);

	List<Flight> getByFareRange(double fareLimit);

	List<Flight> listByFare();

	List<Flight> getByName(String fnm);

}

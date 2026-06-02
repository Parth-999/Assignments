package service.demo;

import java.util.List;

import model.demo.Vehicle;

public interface VehicleService {

	boolean addVehicle(int ch);

	boolean removeById(int vid);

	boolean updatePrice(int vid, double nvp);

	boolean updateSellStatus(int vid);

	boolean updatePurchaseStatus(int vid);

	List<Vehicle> displayAll();

	List<Vehicle> displayByType(int vty);

	List<Vehicle> displayByPrice(double vp);

	List<Vehicle> sortByPrice();

	List<Vehicle> findByName(String vnm);

}

package dao.demo;

import java.util.List;

import model.demo.Vehicle;

public interface VehicleDao {

	boolean save(Vehicle v);

	boolean deleteById(int vid);

	boolean modifyPrice(int vid, double nvp);

	boolean modifySellStatus(int vid);

	boolean modifyPurchaseStatus(int vid);

	List<Vehicle> getAll();

	List<Vehicle> getByType(int vty);

	List<Vehicle> getByPrice(double vp);

	List<Vehicle> priceSort();

	List<Vehicle> getByName(String vnm);

}

package dao.demo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import model.demo.ElectricVehicle;
import model.demo.PetrolVehicle;
import model.demo.Vehicle;

public class VehicleDaoImpl implements VehicleDao {
	
	Scanner sc = new Scanner(System.in);
	
	Set<Vehicle> vset = new HashSet<>();

	@Override
	public boolean save(Vehicle v) {
		
		vset.add(v);
		
		return true;
	}

	@Override
	public boolean deleteById(int vid) {
		
		boolean remove = vset.removeIf(e-> e.getVehicleId()==vid);
		if(remove)
		{
			return true;
		}
		
		return false;
	}

	@Override
	public boolean modifyPrice(int vid, double nvp) {
		
		for(Vehicle v : vset)
		{
			if(v.getVehicleId()==vid)
			{
				v.setPrice(nvp);
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean modifySellStatus(int vid) {
		for(Vehicle v : vset)
		{
			if(v.getVehicleId()==vid)
			{
				if(v.getStatus().equalsIgnoreCase("Available"))
				{
					v.setStatus("Sold");
					return true;
				}
				
			}
		}
		return false;
	}

	@Override
	public boolean modifyPurchaseStatus(int vid) {
		for(Vehicle v : vset)
		{
			if(v.getVehicleId()==vid)
			{
				if(v.getStatus().equalsIgnoreCase("Not Available"))
				{
					v.setStatus("Purchased");
					return true;
				}
				
			}
		}
		return false;
	}

	@Override
	public List<Vehicle> getAll() {
		List<Vehicle> lv = new ArrayList<Vehicle>();
		
		for(Vehicle v : vset)
		{
			lv.add(v);
		}
		
		return lv;
	}

	@Override
	public List<Vehicle> getByType(int vty) {
		
		List<Vehicle> lv = new ArrayList<>();
		
		for(Vehicle v : vset)
		{
			if(vty==1 && v instanceof ElectricVehicle)
			{
				lv.add(v);
			}
			else if(vty==2 && v instanceof PetrolVehicle)
			{
				lv.add(v);
			}
		}
		return lv;
	}

	@Override
	public List<Vehicle> getByPrice(double vp) {
		
		List<Vehicle> ls = new ArrayList<>();
		
		for(Vehicle v : vset)
		{
			if(v.getPrice()<=vp)
			{
				ls.add(v);
			}
		}
		return ls;
	}

	@Override
	public List<Vehicle> priceSort() {
		
		List<Vehicle> sl = new ArrayList<>();
		
		for(Vehicle v : vset)
		{
			sl.add(v);
		}
		
		sl.sort(Comparator.comparingDouble(Vehicle::getPrice));
		
		return sl;
	}

	@Override
	public List<Vehicle> getByName(String vnm) {
		
		List<Vehicle> vnl = new ArrayList<>();
		
		for(Vehicle v : vset)
		{
			if(v.getVehicleName().equalsIgnoreCase(vnm))
			{
				vnl.add(v);
			}
		}
		return vnl;
	}
	
	

}

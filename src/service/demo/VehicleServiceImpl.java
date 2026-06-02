package service.demo;

import java.util.List;
import java.util.Scanner;

import dao.demo.VehicleDao;
import dao.demo.VehicleDaoImpl;
import model.demo.ElectricVehicle;
import model.demo.PetrolVehicle;
import model.demo.Vehicle;

public class VehicleServiceImpl implements VehicleService {
	
	Scanner sc = new Scanner(System.in);
	private VehicleDao vdao ;
	
	public VehicleServiceImpl()
	{
		vdao = new VehicleDaoImpl();
	}

	@Override
	public boolean addVehicle(int ch) {
		
		System.out.println("Enter Vehicle ID");
		int vid = sc.nextInt();
		
		System.out.println("Enter Vehicle Name:");
		sc.nextLine();
		String vnm = sc.nextLine();
		
		System.out.println("Enter Vehicle Price");
		int vp = sc.nextInt();
		
		System.out.println("Enter Vehicle Status:");
		sc.nextLine();
		String vs = sc.nextLine();
		
		Vehicle v = null;
		
		if(ch==1)
		{
			System.out.println("Enter Battery Capacity");
			double bc = sc.nextDouble();
			System.out.println("Enter Charging Time");
			double ct = sc.nextDouble();
			
			v = new ElectricVehicle(vid,vnm,vp,vs,bc,ct);
			
		}else
		{
			System.out.println("Enter Fuel Type");
			String ft = sc.nextLine();
			System.out.println("Enter Mileage");
			double vm = sc.nextDouble();
			
			v = new PetrolVehicle(vid,vnm,vp,vs,ft,vm);
		}
		
		return vdao.save(v);
	}

	@Override
	public boolean removeById(int vid) {
		return vdao.deleteById(vid);
	}

	@Override
	public boolean updatePrice(int vid, double nvp) {
		return vdao.modifyPrice(vid,nvp);
	}

	@Override
	public boolean updateSellStatus(int vid) {
		return vdao.modifySellStatus(vid);
	}

	@Override
	public boolean updatePurchaseStatus(int vid) {
		return vdao.modifyPurchaseStatus(vid);
	}

	@Override
	public List<Vehicle> displayAll() {
		return vdao.getAll();
	}

	@Override
	public List<Vehicle> displayByType(int vty) {
		return vdao.getByType(vty);
	}

	@Override
	public List<Vehicle> displayByPrice(double vp) {
		return vdao.getByPrice(vp);
	}

	@Override
	public List<Vehicle> sortByPrice() {
		return vdao.priceSort();
	}

	@Override
	public List<Vehicle> findByName(String vnm) {
		return vdao.getByName(vnm);
	}
	
	

}

package service.demo;

import java.util.List;
import java.util.Scanner;

import dao.demo.FlightDao;
import dao.demo.FlightDaoImpl;
import model.demo.DomesticFlight;
import model.demo.Flight;
import model.demo.InternationalFlight;

public class FlightServiceImpl implements FlightService {
	
	Scanner sc = new Scanner(System.in);
	
	private FlightDao fdao;
	
	public FlightServiceImpl()
	{
		fdao = new FlightDaoImpl();
	}

	@Override
	public boolean addFlight(int ch) {
		System.out.println("Enter Flight ID");
		int fid = sc.nextInt();
		
		System.out.println("Enter Flight Name");
		sc.nextLine();
		String fnm = sc.nextLine();
		
		System.out.println("Enter Flight Capacity");
		int fc = sc.nextInt();
		
		System.out.println("Enter Flight Fare");
		double ff = sc.nextDouble();
		
		System.out.println("Enter Flight Status");
		sc.nextLine();
		String fs = sc.nextLine();
		
		Flight f = null;
		
		if(ch==1)
		{
			System.out.println("Enter State Name :");
			String snm = sc.nextLine();
			
			System.out.println("Enter Terminal Number");
			String tno = sc.nextLine();
			
			f = new DomesticFlight(fid,fnm,fc,ff,fs,snm,tno);
		}
		else if(ch==2)
		{
			{
				System.out.println("Enter Country Name :");
				String cnm = sc.nextLine();
				
				System.out.println("Passport Required ");
				String pr = sc.next();
				
				f = new InternationalFlight(fid,fnm,fc,ff,fs,cnm,pr);
			}
		}
		
		return fdao.save(f);
		
	}

	@Override
	public boolean removeById(int fid) {
		return fdao.deleteById(fid);
	}

	@Override
	public boolean updateFare(int fid, double udf) {
		return fdao.modifyFare(fid,udf);
	}

	@Override
	public boolean updateStatus(int fid) {
		return fdao.modifyStatus(fid);
	}

	@Override
	public boolean updateCancelStatus(int fid) {
		return fdao.modifyCancelStatus(fid);
	}

	@Override
	public List<Flight> displayAll() {
		return fdao.getAll();
	}

	@Override
	public List<Flight> displayByType(int fty) {
		return fdao.getByType(fty);
	}

	@Override
	public List<Flight> displayByFareRange(double fareLimit) {
		return fdao.getByFareRange(fareLimit);
	}

	@Override
	public List<Flight> sortByFare() {
		return fdao.listByFare();
	}

	@Override
	public List<Flight> searchByName(String fnm) {
		return fdao.getByName(fnm);
	}
	
	

}

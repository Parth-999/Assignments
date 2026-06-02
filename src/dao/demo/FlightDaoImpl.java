package dao.demo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import model.demo.DomesticFlight;
import model.demo.Flight;
import model.demo.InternationalFlight;

public class FlightDaoImpl implements FlightDao{
	
	Scanner sc = new Scanner(System.in);
	
	List<Flight> fl = new ArrayList<>();

	@Override
	public boolean save(Flight f) {
		
		if(f!=null)
		{
			fl.add(f);
			return true;
		}
		return false;
	}

	@Override
	public boolean deleteById(int fid) {
		
		if(fid!=0)
		{
			fl.removeIf(e -> e.getFlightId()==fid);
			return true;
		}
		return false;
	}

	@Override
	public boolean modifyFare(int fid, double udf) {
		
		if(fid!=0)
		{
			for(Flight f : fl)
			{
				if(f.getFlightId()==fid)
				{
					f.setFare(udf);
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public boolean modifyStatus(int fid) {
		
		if(fid!=0)
		{
			for(Flight f : fl)
			{
				if(f.getFlightId()==fid && f.getStatus().equalsIgnoreCase("Available"))
				{
					f.setStatus("Booked");
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public boolean modifyCancelStatus(int fid) {
		
		if(fid!=0)
		{
			for(Flight f : fl)
			{
				if(f.getFlightId()==fid && f.getStatus().equalsIgnoreCase("Booked"))
				{
					f.setStatus("Available");
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public List<Flight> getAll() {
		
		return fl;
	}

	@Override
	public List<Flight> getByType(int fty) {
		
		List<Flight> nl = new ArrayList<>();
		
		for(Flight f : fl)
		{
			if(fty==1 && f instanceof DomesticFlight)
			{
				nl.add(f);
				
			}else if(fty==2 && f instanceof InternationalFlight)
			{
				nl.add(f);
			}
		}
		return nl;
	}

	@Override
	public List<Flight> getByFareRange(double fareLimit) {
		
		List<Flight> nl = new ArrayList<>();
		
		for(Flight f : fl)
		{
			if(f.getFare()<= fareLimit)
			{
				nl.add(f);
			}
		}
		return nl;
	}

	@Override
	public List<Flight> listByFare() {
		
	 fl.sort(Comparator.comparingDouble(Flight::getFare));
	 return fl;
	}

	@Override
	public List<Flight> getByName(String fnm) {
		
		List<Flight> nml = new ArrayList<>();
		
		for(Flight f : fl)
		{
			if(f.getFlightname().equalsIgnoreCase(fnm))
			{
				nml.add(f);
			}
		}
		return nml;
	}
	
	

}

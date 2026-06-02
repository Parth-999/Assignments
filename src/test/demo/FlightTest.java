package test.demo;

import java.util.List;
import java.util.Scanner;

import model.demo.Flight;
import service.demo.FlightService;
import service.demo.FlightServiceImpl;

public class FlightTest {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		FlightService fservice = new FlightServiceImpl();
		
		
		int choice;
		
		do
		{
			System.out.println("1.Add new Flight :");
			System.out.println("2.Remove flight using flightId :");
			System.out.println("3.Update flight fare :");
			System.out.println("4.Book fligh :");
			System.out.println("5.Cancel booking :");
			System.out.println("6.Display all flights :");
			System.out.println("7.Display flights by type :");
			System.out.println("8.Display flights within fare range :");
			System.out.println("9.Sort flights by fare :");
			System.out.println("10.Search flight by name :");
			System.out.println("11.Exit :");
			
			System.out.println("Enter Your Choice");
			choice = sc.nextInt();
			
			switch(choice)
			{
			case 1->{
				System.out.println("Choose 1.Domestic or 2.International");
				int ch = sc.nextInt();
				
				boolean status = fservice.addFlight(ch);
				if(status)
				{
					System.out.println("Flight Added Successfully");
				}
				else
				{
					System.out.println("Flight Not Added");
				}
			}
			
			case 2->{
				System.out.println("Enter Flight ID");
				int fid = sc.nextInt();
				
				boolean status = fservice.removeById(fid);
				if(status)
				{
					System.out.println("Flight Removed Successfully");
				}
				else
				{
					System.out.println("Flight Not Found");
				}
			}
			
			case 3->{
				System.out.println("Enter Flight ID");
				int fid = sc.nextInt();
				
				System.out.println("Enter Flight Update Fare");
				double udf = sc.nextDouble();
				
				boolean status = fservice.updateFare(fid,udf);
				if(status)
				{
					System.out.println("Flight Fare Updated");
				}
				else
				{
					System.out.println("Flight Not Found");
				}
			}
			
			case 4->{
				System.out.println("Enter Flight ID");
				int fid = sc.nextInt();
				
				boolean status = fservice.updateStatus(fid);
				if(status)
				{
					System.out.println("Flight Booking Status Updated");
				}
				else
				{
					System.out.println("Flight Not Found");
				}
			}
			
			case 5->{
				System.out.println("Enter Flight ID");
				int fid = sc.nextInt();
				
				boolean status = fservice.updateCancelStatus(fid);
				if(status)
				{
					System.out.println("Flight Cancel Status Updated");
				}
				else
				{
					System.out.println("Flight Not Found");
				}
			}
			
			case 6->{
				List<Flight> fl = fservice.displayAll();
				
				if(!fl.isEmpty())
				{
					fl.forEach(System.out::println);
				}
				else
				{
					System.out.println("No Flights");
				}
			}
			
			case 7->{
				System.out.println("Choose 1.DomesticFlights or 2.InternationalFlights");
				int fty = sc.nextInt();
				
				List<Flight> fl = fservice.displayByType(fty);
				
				if(!fl.isEmpty())
				{
					fl.forEach(System.out::println);
				}
				else
				{
					System.out.println("No Flights");
				}
			}
			
			case 8->{
				
				System.out.println("Enter Fare limit");
				double fareLimit = sc.nextDouble(); 
				
				List<Flight> fl = fservice.displayByFareRange(fareLimit);
				
				if(!fl.isEmpty())
				{
					fl.forEach(System.out::println);
				}
				else
				{
					System.out.println("No Flights");
				}
			}
			
			case 9->{
				
				List<Flight> fl = fservice.sortByFare();
				
				if(!fl.isEmpty())
				{
					fl.forEach(System.out::println);
				}
				else
				{
					System.out.println("No Flights");
				}
			}
			
			case 10->{
				System.out.println("Enter Flight Name");
				sc.nextLine();
				String fnm = sc.nextLine();
				
				List<Flight> fl = fservice.searchByName(fnm);
				
				if(!fl.isEmpty())
				{
					fl.forEach(System.out::println);
				}
				else
				{
					System.out.println("No Flights");
				}
			}
			
			case 11->{
				System.out.println("Thank You");
				break;
			}
				
			default->{
				System.out.println("Invalid Choice");
				sc.close();
			}
			
			
		  }
		}while(choice!=11);

	}

}

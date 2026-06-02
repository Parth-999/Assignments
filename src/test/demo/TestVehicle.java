package test.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.demo.Vehicle;
import service.demo.VehicleService;
import service.demo.VehicleServiceImpl;

public class TestVehicle {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		VehicleService vservice = new VehicleServiceImpl();
		
		int choice;
		
		do
		{
			System.out.println("1.Add New Vehicle :");
			System.out.println("2.Remove vehicle using vehicleId :");
			System.out.println("3.Update vehicle price :");
			System.out.println("4.Sell vehicle :");
			System.out.println("5.Purchase vehicle :");
			System.out.println("6.Display all vehicles :");
			System.out.println("7.Display vehicles by type :");
			System.out.println("8.Display vehicles within price range :");
			System.out.println("9.Sort vehicles by price :");
			System.out.println("10.Search vehicle by name :");
			System.out.println("11.Exit :");
			
			choice = sc.nextInt();
			
			switch(choice)
			{
			case 1->{
				System.out.println("Add new Vehicle 1.Electric Type or 2.Petrol Type");
				int ch = sc.nextInt();
				
				boolean status = vservice.addVehicle(ch);
				if(status)
				{
					System.out.println("Vehicle Added Successfully");
				}
				else
				{
					System.out.println("Vehicle Not Added");
				}
			}
			
			
			case 2->{
				System.out.println("Enter Vehicle ID to Remove");
				int vid = sc.nextInt();
				
				boolean status = vservice.removeById(vid);
				if(status)
				{
					System.out.println("Vehicle removed Successfully");
				}
				else
				{
					System.out.println("Vehicle Not Removed");
				}
			}
			
			case 3->{
				System.out.println("Enter Vehicle ID to Update Price");
				int vid = sc.nextInt();
				
				System.out.println("Enter New Price");
				sc.nextLine();
				double nvp = sc.nextDouble();
				
				boolean status = vservice.updatePrice(vid,nvp);
				if(status)
				{
					System.out.println("Vehicle Price Updated");
				}
				else
				{
					System.out.println("Vehicle Not Found");
				}
			}
			
			case 4->{
				System.out.println("Enter Vehicle ID ");
				int vid = sc.nextInt();
				
				boolean status = vservice.updateSellStatus(vid);
				if(status)
				{
					System.out.println("Vehicle Sold ");
				}
				else
				{
					System.out.println("Vehicle Not Found");
				}
			}
			
			case 5->{
				System.out.println("Enter Vehicle ID ");
				int vid = sc.nextInt();
				
				boolean status = vservice.updatePurchaseStatus(vid);
				if(status)
				{
					System.out.println("Vehicle Purchased ");
				}
				else
				{
					System.out.println("Vehicle Not Found");
				}
			}
			
			case 6->{
				List<Vehicle> lv = vservice.displayAll();
				
				lv.forEach(System.out::println);
			}
			
			case 7->{
				System.out.println("Enter Vehicle Type 1.ElectricVehicle or 2.PetrolVehicle ");
				int vty = sc.nextInt();
				
				List<Vehicle> lv = vservice.displayByType(vty);
				
				if(!lv.isEmpty())
				{
					lv.forEach(System.out::println);
				}
				else
				{
					System.out.println("List is Empty");
				}
			}
			
			case 8->{
				System.out.println("Enter Vehicle Price For Searching ");
				double vp = sc.nextDouble();
				
				List<Vehicle> lv = vservice.displayByPrice(vp);
				
				if(!lv.isEmpty())
				{
					lv.forEach(System.out::println);
				}
				else
				{
					System.out.println("List is Empty");
				}
			}
			
			case 9->{
				
				List<Vehicle> lv = vservice.sortByPrice();
				
				if(!lv.isEmpty())
				{
					lv.forEach(System.out::println);
				}
				else
				{
					System.out.println("List is Empty");
				}
			}
			
			case 10->{
				System.out.println("Enter Vehicle Name");
				sc.nextLine();
				String vnm = sc.nextLine();
				List<Vehicle> lv = vservice.findByName(vnm);
				
				if(!lv.isEmpty())
				{
					lv.forEach(System.out::println);
				}
				else
				{
					System.out.println("List is Empty");
				}
			}
			
			case 11->{
				System.out.println("Thank You");
				sc.close();
			}
			}
		}while(choice!=11);

	}

}

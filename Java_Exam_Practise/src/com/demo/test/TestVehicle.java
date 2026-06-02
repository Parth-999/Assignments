package com.demo.test;

import com.demo.model.*;
import java.util.*;

public class TestVehicle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<Vehicle> vehicles = new HashSet<>();

        while (true) {

            System.out.println("\n--- MENU ---");
            System.out.println("1.Add 2.Remove 3.Update Price 4.Sell 5.Purchase");
            System.out.println("6.Display All 7.By Type 8.Price Range");
            System.out.println("9.Sort 10.Search 11.Exit");

            int choice = sc.nextInt(); 
            switch (choice) {

                case 1:
                    System.out.println("1.Electric   2.Petrol ");
                    int type = sc.nextInt();

                    System.out.println("ID :");
                    int id = sc.nextInt();
                    System.out.println("Name :");
                    String name = sc.next();
                    System.out.println("Price :");
                    double price = sc.nextDouble();

                    if (type == 1) {
                        System.out.println("Battery Capacity :");
                        double bc = sc.nextDouble();
                        System.out.println("Charging Time :");
                        double ct = sc.nextDouble();

                        vehicles.add(new ElectricVehicle(id, name, price, "Available", bc, ct));

                    } else {
                        System.out.println("Fuel Type :");
                        String fuelType = sc.next();
                        System.out.println("Mileage :");
                        double mil = sc.nextDouble();

                        vehicles.add(new PetrolVehicle(id, name, price, "Available", fuelType, mil));
                    }
                    break;

                case 2:
                    System.out.println("Enter Vehicle ID :");
                    int rid = sc.nextInt();
                    vehicles.removeIf(v -> v.getVehicleId() == rid);
                    break;

                case 3:
                    System.out.println("Enter Vehicle ID :");
                    int vid = sc.nextInt();
                    System.out.println("Enter Updated Price:");
                    double up = sc.nextDouble();

                    for (Vehicle v : vehicles) {
                        if (v.getVehicleId() == vid) {
                            v.setPrice(up);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Enter Id :");
                    int sid = sc.nextInt();
                    for (Vehicle v : vehicles) {
                        if (v.getVehicleId() == sid) {
                            v.setStatus("Sold");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Enter Id :");
                    int pid = sc.nextInt();
                    for (Vehicle v : vehicles) {
                        if (v.getVehicleId() == pid) {
                            v.setStatus("Available");
                        }
                    }
                    break;

                case 6:
                    vehicles.forEach(System.out::println);
                    break;

                case 7:
                    System.out.println("ElectricVehicle / PetrolVehicle");
                    String t = sc.next();
                    for (Vehicle v : vehicles) {
                        if (v.getClass().getSimpleName().equalsIgnoreCase(t)) {
                            System.out.println(v);
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter min & max price: ");
                    double min = sc.nextDouble();
                    double max = sc.nextDouble();
                    for (Vehicle v : vehicles) {
                        if (v.getPrice() >= min && v.getPrice() <= max) {
                            System.out.println(v);
                        }
                    }
                    break;

                case 9:
                    List<Vehicle> list = new ArrayList<>(vehicles);
                    list.sort(Comparator.comparingDouble(Vehicle::getPrice));
                    list.forEach(System.out::println);
                    break;

                case 10:
                    System.out.print("Enter name: ");
                    String search = sc.next();
                    for (Vehicle v : vehicles) {
                        if (v.getVehiclename().equalsIgnoreCase(search)) { 
                            System.out.println(v);
                        }
                    }
                    break;

                case 11:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0); // ✅ proper exit

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
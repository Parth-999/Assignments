package com.demo.test;
import com.demo.model.*;
import java.util.*;

public class TestProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        HashMap<Integer, Product> map = new HashMap<>();

        int ch;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1.Add 2.Remove 3.Update 4.Mark Unavailable");
            System.out.println("5.Purchase 6.Display All 7.By Type");
            System.out.println("8.Quantity < value 9.Sort by Price 10.Search 11.Exit");

            ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.println("1.Electronic 2.Grocery");
                    int type = sc.nextInt();

                    System.out.print("ID Name Price Quantity: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    double price = sc.nextDouble();
                    int qty = sc.nextInt();

                    if (type == 1) {
                        System.out.print("Warranty Brand: ");
                        int w = sc.nextInt();
                        String b = sc.next();

                        map.put(id, new ElectronicProduct(id, name, price, qty, "Available", w, b));
                    } else {
                        System.out.print("Expiry Weight: ");
                        String exp = sc.next();
                        double wt = sc.nextDouble();

                        map.put(id, new GroceryProduct(id, name, price, qty, "Available", exp, wt));
                    }
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int rid = sc.nextInt();

                    Product removed = map.remove(rid);

                    if (removed != null) {
                        System.out.println("Product removed");
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    if (map.containsKey(uid)) {
                        System.out.print("New price & quantity: ");
                        Product p = map.get(uid);
                        p.setPrice(sc.nextDouble());
                        p.setQuantity(sc.nextInt());
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    
                    //System.out.println(map.get(sid));

                    if (map.containsKey(sid)) {
                        map.get(sid).setStatus("Unavailable");
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 5:
                    System.out.println("1.Electronic 2.Grocery");
                    int t = sc.nextInt();

                    System.out.print("Enter min & max price: ");
                    double min = sc.nextDouble();
                    double max = sc.nextDouble();

                    for (Product p : map.values()) {
                        if (p.getPrice() >= min && p.getPrice() <= max) {

                            if (t == 1 && p instanceof ElectronicProduct)
                                System.out.println("Purchased: " + p);

                            else if (t == 2 && p instanceof GroceryProduct)
                                System.out.println("Purchased: " + p);
                        }
                    }
                    break;

                case 6:
                    map.values().forEach(System.out::println);
                    break;

                case 7:
                    System.out.println("1.Electronic 2.Grocery");
                    int ty = sc.nextInt();

                    for (Product p : map.values()) {
                        if (ty == 1 && p instanceof ElectronicProduct)
                            System.out.println(p);
                        else if (ty == 2 && p instanceof GroceryProduct)
                            System.out.println(p);
                    }
                    break;

                case 8:
                    System.out.print("Enter quantity: ");
                    int q = sc.nextInt();

                    for (Product p : map.values()) {
                        if (p.getQuantity() < q)
                            System.out.println(p);
                    }
                    break;

                case 9:
                    List<Product> list = new ArrayList<>(map.values());
                    list.sort(Comparator.comparingDouble(Product::getPrice));
                    list.forEach(System.out::println);
                    break;

                case 10:
                    System.out.print("Enter name: ");
                    String search = sc.next();

                    for (Product p : map.values()) {
                        if (p.getproductName().equalsIgnoreCase(search))
                            System.out.println(p);
                    }
                    break;

                case 11:
                    System.out.println("Thank You");
                    sc.close();
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (ch != 11);
    }


	}


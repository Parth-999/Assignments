package com.demo.model;

public class ElectronicProduct extends Product {

	 private int warrantyPeriod;
	 private String brand;
	 
	 public ElectronicProduct(int productId, String productName, double price, double quantity, String status,
			int warrantyPeriod, String brand) {
		super(productId, productName, price, quantity, status);
		this.warrantyPeriod = warrantyPeriod;
		this.brand = brand;
	 }

	 public int getWarrantyPeriod() {
		 return warrantyPeriod;
	 }

	 public void setWarrantyPeriod(int warrantyPeriod) {
		 this.warrantyPeriod = warrantyPeriod;
	 }

	 public String getBrand() {
		 return brand;
	 }

	 public void setBrand(String brand) {
		 this.brand = brand;
	 }

	 @Override
	 public String toString() {
		return "ElectronicProduct [" + super.toString() + ",warrantyPeriod=" + warrantyPeriod + ", brand=" + brand + "]";
	 }

	   
}

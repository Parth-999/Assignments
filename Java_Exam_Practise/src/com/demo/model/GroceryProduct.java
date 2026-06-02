package com.demo.model;

public class GroceryProduct extends Product {
	
	private String expiryDate;
    private double weight;
    
	public GroceryProduct(int productId, String productName, double price, double quantity, String status,
			String expiryDate, double weight) {
		super(productId, productName, price, quantity, status);
		this.expiryDate = expiryDate;
		this.weight = weight;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	@Override
	public String toString() {
		return "GroceryProduct [" + super.toString() + ",expiryDate=" + expiryDate + ", weight=" + weight + "]";
	}

    

}

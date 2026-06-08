package com.alexanderdoma.thymeleafproject.model;

public class Product {
	private int id;
	private String name;
	private String sku;
	
	public Product () {
		
	}

	public Product(int id, String name, String sku) {
		super();
		this.id = id;
		this.name = name;
		this.sku = sku;
	}
	public Product(String name, String sku) {
		super();
		this.name = name;
		this.sku = sku;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	@Override
	public String toString() {
		return "The product is " + name + ", his sku is " + sku;
	}
}

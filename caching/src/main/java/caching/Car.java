package caching;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import javax.persistence.*;
@Entity
@Cacheable
@Cache(usage=CacheConcurrencyStrategy.READ_WRITE)
public class Car {
	@Id
	private int modelNo;
	private double price;
	private String brand;
	public int getModelNo() {
		return modelNo;
	}
	public void setModelNo(int modelNo) {
		this.modelNo = modelNo;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public Car() {
		super();
	}
	public Car(int modelNo, double price, String brand) {
		super();
		this.modelNo = modelNo;
		this.price = price;
		this.brand = brand;
	}
	@Override
	public String toString() {
		return "Car [modelNo=" + modelNo + ", price=" + price + ", brand=" + brand + "]";
	}
	
}
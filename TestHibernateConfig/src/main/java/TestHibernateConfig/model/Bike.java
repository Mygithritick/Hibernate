package TestHibernateConfig.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Bike {
	@Id
	private int modelNo;
	private String brand;
	
	public int getModelNo() {
		return modelNo;
	}
	public void setModelNo(int modelNo) {
		this.modelNo = modelNo;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public Bike() {
		super();
	}
	public Bike(int modelNo, String brand) {
		super();
		this.modelNo = modelNo;
		this.brand = brand;
	}
	@Override
	public String toString() {
		return "Bike [modelNo=" + modelNo + ", brand=" + brand + "]";
	}
	
	

}

package onetoone;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Car {
	@Id
	@Column(name = "model_no")//@Column(name = "model_no") means that in your database table, the column will be named model_no, even though your Java field is called modelNo.
	
	private int modelNo;
	private String brand;
	private double price;
	
	/*
	 *  To establish connection between Car and Engine
	 *  First we need to declare Engine type reference inside Car class 
	 */
	// -> Then top of this variable we need to add @OneToOne annotation
	@OneToOne
	private Engine e ;

	//Over ride toString() method  -> optional
	@Override
	public String toString() {
		return "Car [modelNo=" + modelNo + ", brand=" + brand + ", price=" + price + "]";
	}

	//Parameterized constructor  -> optional
	public Car(int modelNo, String brand, double price) {
		super();
		this.modelNo = modelNo;
		this.brand = brand;
		this.price = price;
	}


	//getters and setters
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

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Engine getE() {
		return e;
	}

	public void setE(Engine e) {
		this.e = e;
	}

	
	// No argument constructor
	public Car() {
		super();
	}
}
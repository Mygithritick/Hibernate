package keyautogenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
@Entity
public class Ship {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="ship_myseq")
	@SequenceGenerator(name="ship_myseq",initialValue=500)
	@Column(insertable=false)
	private int shipId;
	private String shipName;
	private String shipType;
	public int getShipId() {
		return shipId;
	}
	public void setShipId(int shipId) {
		this.shipId = shipId;
	}
	public String getShipName() {
		return shipName;
	}
	public void setShipName(String shipName) {
		this.shipName = shipName;
	}
	public String getShipType() {
		return shipType;
	}
	public void setShipType(String shipType) {
		this.shipType = shipType;
	}
	public Ship() {}
	@Override
	public String toString() {
		return "Ship [shipId=" + shipId + ", shipName=" + shipName + ", shipType=" + shipType + "]";
	}
	public Ship(String shipName, String shipType) {
		super();
		this.shipName = shipName;
		this.shipType = shipType;
	}
	
	

}

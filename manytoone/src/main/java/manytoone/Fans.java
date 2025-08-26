package manytoone;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="fans_info")
public class Fans {
	@Id
	private int id;
	@Column(name="name_of_the_fans")
	private String name;
	private int age;
	@ManyToOne(fetch=FetchType.LAZY)
	private Actors actor;
	public Actors getActor() {
		return actor;
	}
	public void setActor(Actors actor) {
		this.actor = actor;
	}
	@Override
	public String toString() {
		return "Fans [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	public Fans(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public Fans() {
		super();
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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	

}

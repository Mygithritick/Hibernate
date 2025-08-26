package caching;

import javax.persistence.*;
public class TestToFind {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("hritick");
		EntityManager em=emf.createEntityManager();
		EntityManager em1=emf.createEntityManager();
		Car c=em.find(Car.class,2);
		Car c2=em1.find(Car.class,2);
		System.out.println(c);
		System.out.println(c2);
	}
}
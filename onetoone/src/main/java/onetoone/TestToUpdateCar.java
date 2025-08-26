package onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToUpdateCar {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		//Find Car object with the primary key 1
		Car c = em.find(Car.class, 1);
		//set Engine object to the Car
		c.setE(em.find(Engine.class,101));
		
		//Update the car record in DB by using merge method
		et.begin();
		em.merge(c);
		et.commit();
	}
}
package onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSave {
	
	/*
	 * Save Car and Engine records(data)
	 * For saving most recommended practice is persist() method 
	 */
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		// Create Car and Engine objects
		Car c = new Car(2,"TATA",7000000);
		Engine e = new Engine(102,120,"Petrol");
		
		/*
		 * If we want to establish the connection between Car and Engine object 
		 * -> use setEngine() method of Car object and pass this Engine object
		 */
		c.setE(e);
		
		
		//----------------------------------------
		//Now pass this objects to persist() method
		et.begin();
		em.persist(c);
		em.persist(e);
		et.commit();
		
	}

}
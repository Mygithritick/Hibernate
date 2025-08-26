package onetoonebi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToUpdate {
	public static void main(String args[]) {
	 EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
     EntityManager em = emf.createEntityManager();
     EntityTransaction et = em.getTransaction();
     Aadhar a = em.find(Aadhar.class, 123456789012L);
     Person p=a.getPerson();
     p.setName("Ram");
     et.begin();
     em.merge(p); // Cascades merge to Person
     et.commit();

	}
     
	

}

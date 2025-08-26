package onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToUpdateEngine {
	//We need to find engine object with id 101 then update hp to 110 
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Engine e = em.find(Engine.class, 101);
		e.setHp(110);
		
		et.begin();
		em.merge(e);
		et.commit();
		
	}
}
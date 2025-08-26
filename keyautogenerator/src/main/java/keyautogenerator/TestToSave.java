package keyautogenerator;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class TestToSave {
	public static void main(String args[]) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("hritick");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	Movie m=new Movie("Jawan",1200);
	Ship s=new Ship("Titanic","Business");
	et.begin();
	em.persist(m);
	em.persist(s);
	et.commit();

	

}
}

package onetomanybi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToDelete {
	public static void main(String args[])
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        et.begin();
        Bank b=em.find(Bank.class, "SBI");
        em.remove(b);
        et.commit();

}
}

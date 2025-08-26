package onetomanybi;

import java.util.Arrays;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSave2 {
    public static void main(String[] args) {
    	try {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Bank b = new Bank("ICICI", 30);
        Accounts a1 = new Accounts(123, "akash");
        Accounts a2 = new Accounts(456, "Rahul");

        // Set One-to-Many side
        b.setAccounts(Arrays.asList(a1, a2));

        // Set Many-to-One side (important in bidirectional mapping)
        a1.setBank(b);
        a2.setBank(b);

        et.begin();
        em.persist(b); // Cascade should persist accounts too
        et.commit();

        em.close();
        emf.close();
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
}

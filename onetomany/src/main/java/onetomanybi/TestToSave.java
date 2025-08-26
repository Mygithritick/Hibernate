package onetomanybi;

import java.util.Arrays;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSave {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Bank b = new Bank("SBI", 30);
        Accounts a1 = new Accounts(123, "Hritick");
        Accounts a2 = new Accounts(456, "Modak");

        // Set One-to-Many side
        b.setAccounts(Arrays.asList(a1, a2));

        // Set Many-to-One side (important in bidirectional mapping)
        a1.setBank(b);
        a2.setBank(b);

        et.begin();
        em.persist(b); // Cascade should persist accounts too
        em.persist(a1);
        em.persist(a2);
        et.commit();

        em.close();
        emf.close();
    }
}

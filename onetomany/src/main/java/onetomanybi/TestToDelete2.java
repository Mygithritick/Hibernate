package onetomanybi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestToDelete2 {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();

            // Step 1: Unlink Accounts from Bank
            Query q1 = em.createQuery(
                "update Accounts a set a.bank = null where a.bank.bankname = :name"
            );
            q1.setParameter("name", "SBI");
            q1.executeUpdate();

            // Step 2: Delete the Bank
            Query q2 = em.createQuery(
                "delete from Bank b where b.bankname = :name"
            );
            q2.setParameter("name", "SBI");
            q2.executeUpdate();

            et.commit();
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}

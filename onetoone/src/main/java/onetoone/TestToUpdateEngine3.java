package onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestToUpdateEngine3 {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        String jpql = "UPDATE Engine en SET en.hp = :newHp " +
                      "WHERE en.engineId = (SELECT c.e.engineId FROM Car c WHERE c.modelNo = :modelno)";

        Query q = em.createQuery(jpql);

        // Get new HP from user input and set parameters
        System.out.println("Enter new HP and Car model number:");
        q.setParameter("newHp", TestToUpdateEngine2.s.nextDouble());  // input for new HP
        q.setParameter("modelno", TestToUpdateEngine2.s.nextInt()); // hardcoded model number (you can make this user input too)

        // Begin transaction and execute the update
        et.begin();
        int updatedRows = q.executeUpdate(); // returns how many rows were updated
        et.commit();

        System.out.println("Updated rows: " + updatedRows);

        // Cleanup
        em.close();
        emf.close();
    }
}

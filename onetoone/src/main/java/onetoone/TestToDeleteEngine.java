package onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

// Target :-> To delete Engine with id 102
// Since engine id 102 is still referenced with Car Table,
// ---> So before removing Engine record, remove the connection from Car table 
public class TestToDeleteEngine {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        // Step 1: Find Car that is using Engine 102
        Car c = em.find(Car.class, 2);

        // Step 2: Remove reference to Engine from Car (break the link)
        c.setE(null);

        // Step 3: Find Engine with ID 102
        Engine e = em.find(Engine.class, 102);

        // Step 4: Start transaction, update Car and delete Engine
        et.begin();
        em.merge(c);   // Updates the Car in DB to set engine_id = null
        em.remove(e);  // Now safely delete Engine
        et.commit();
    }
}

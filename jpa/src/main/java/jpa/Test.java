package jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test {
    public static void main(String[] args) {
        // Step 1: Create EntityManagerFactory using persistence unit name defined in persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");

        // Step 2: Create EntityManager which is used to interact with the database
        EntityManager em = emf.createEntityManager();

        // Step 3: Create a new Student object to be inserted into the database
        Student s = new Student(2, "tuntun", "dholakpur");

        // Step 4: Get the transaction object from EntityManager
        EntityTransaction et = em.getTransaction();

        try {
            // Step 5: Begin the transaction (required for any data-changing operations)
            et.begin();

            // Step 6: Insert the Student object into the database
            em.persist(s);

            // Step 7: Commit the transaction to save changes permanently
            et.commit();

            // Step 8: Print confirmation message
            System.out.println("Inserted successfully");
        } catch (Exception e) {
            // Step 9: Rollback the transaction in case of any errors
            if (et.isActive()) {
                et.rollback();
            }
            e.printStackTrace(); // Print the error stack trace for debugging
        } finally {
            // Step 10: Close EntityManager and EntityManagerFactory to free resources
            em.close();
            emf.close();
        }
    }
}


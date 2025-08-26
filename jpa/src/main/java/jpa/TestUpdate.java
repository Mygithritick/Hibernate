package jpa;

import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestUpdate {
    public static void main(String[] args) {
        // Step 1: Create EntityManagerFactory using persistence unit name from persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");

        // Step 2: Create EntityManager to perform database operations
        EntityManager em = emf.createEntityManager();

        // Step 3: Use Scanner to take user input
        Scanner sc = new Scanner(System.in);

        try {
            // Step 4: Ask for Student ID to update
            System.out.print("Enter student ID to update address: ");
            int id = sc.nextInt();
            sc.nextLine(); // Consume newline

            // Step 5: Fetch the student record from the database using primary key
            Student s = em.find(Student.class, id);

            // Step 6: Check if student exists
            if (s != null) {
                System.out.println("Current Student Record: " + s);
                System.out.print("Enter new address: ");
                String newAddress = sc.nextLine();

                // Step 7: Set the new address
                s.setAddress(newAddress);

                // Step 8: Begin transaction, merge the updated entity, and commit
                EntityTransaction et = em.getTransaction();
                et.begin();
                em.merge(s); // Not strictly necessary here since 's' is a managed entity
                et.commit();

                System.out.println("Address updated successfully!");
            } else {
                // Step 9: Handle case where no record is found
                System.out.println("Student with ID " + id + " does not exist.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Step 10: Close EntityManager and EntityManagerFactory
            em.close();
            emf.close();
            sc.close(); // Close the Scanner
        }
    }
}

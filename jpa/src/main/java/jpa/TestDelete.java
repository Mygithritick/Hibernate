package jpa;

import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestDelete {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        try {
            // Take ID input from user
            System.out.print("Enter Student ID to delete: ");
            int id = sc.nextInt();

            // Find the student by ID
            Student s = em.find(Student.class, id);

            if (s != null) {
                // Begin transaction and delete
            	//hibernate will support executing multiple task together by default
                et.begin();//this line is same as c.setAtucommit(false)
                em.remove(s);
                et.commit();//this line same as c.commit()
                System.out.println("Student with ID " + id + " deleted successfully.");
            } else {
                System.out.println("Student with ID " + id + " does not exist.");
            }
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback(); // Rollback in case of any failure
            }
            System.out.println("Error occurred while deleting student:");
            e.printStackTrace();
        } finally {
            // Close resources
            em.close();
            emf.close();
            sc.close();
        }
    }
}

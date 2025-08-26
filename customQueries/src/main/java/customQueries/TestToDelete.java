package customQueries;

import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
public class TestToDelete {
    public static void main(String args[]) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        Scanner sc = new Scanner(System.in);

        try {
            emf = Persistence.createEntityManagerFactory("hritick");
            em = emf.createEntityManager();

            System.out.println("Enter name of the student to delete:");
            String nameToDelete = sc.nextLine();

            String jpql = "DELETE FROM Student s WHERE s.name = :sname";
            Query q = em.createQuery(jpql);
            q.setParameter("sname", nameToDelete);

            em.getTransaction().begin();
            int rowsAffected = q.executeUpdate();
            em.getTransaction().commit();

            if (rowsAffected > 0)
                System.out.println("Successfully deleted the student record.");
            else
                System.out.println("No student record found with that name.");

        } catch (Exception e) {
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            sc.close();
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
}


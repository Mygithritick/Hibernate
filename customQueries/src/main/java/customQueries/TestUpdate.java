package customQueries;

import java.util.Scanner;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestUpdate {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("User enter new name: ");
            String newName = sc.nextLine();

            // You can also take id input from user
            int id = 1;

            String jpql = "update Student s set s.name = ?1 where s.id = ?2";
            em.getTransaction().begin();
            Query q = em.createQuery(jpql);
            q.setParameter(1, newName);
            q.setParameter(2, id);

            int rows = q.executeUpdate();
            em.getTransaction().commit();

            if (rows > 0) System.out.println("Successfully updated");
            else System.out.println("No record found");

        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            sc.close();
            em.close();
            emf.close();
        }
    }
}

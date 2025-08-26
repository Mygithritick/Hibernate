package customQueries;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestToFind {
    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("hritick");
            em = emf.createEntityManager();

            String jpql = "SELECT s FROM Student s WHERE s.name = :sname";
            Query query = em.createQuery(jpql); // using generic Query interface
            query.setParameter("sname", "Sinchan");

            Student student = (Student) query.getSingleResult(); // cast needed here
            System.out.println(student);
        } catch (NoResultException e) {
            System.out.println("No student found with name 'Sinchan'.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
}
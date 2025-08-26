package onetoonebi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DeletePersonAndAadhar {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        long mobileToDelete = 987654321057L;

        et.begin();

        // Step 1: Get the Aadhar ID associated with the Person
        Query getAadharId = em.createQuery("SELECT p.aadhar.aadharID FROM Person p WHERE p.mobileNo = :mob");
        getAadharId.setParameter("mob", mobileToDelete);
        Long aadharId = (Long) getAadharId.getSingleResult();

        // Step 2: Delete Person first (owning side)
        Query deletePerson = em.createQuery("DELETE FROM Person p WHERE p.mobileNo = :mob");
        deletePerson.setParameter("mob", mobileToDelete);
        int personDeleted = deletePerson.executeUpdate();

        // Step 3: Delete Aadhar now (inverse side)
        Query deleteAadhar = em.createQuery("DELETE FROM Aadhar a WHERE a.aadharID = :aid");
        deleteAadhar.setParameter("aid", aadharId);
        int aadharDeleted = deleteAadhar.executeUpdate();

        et.commit();

        System.out.println("Person deleted: " + personDeleted);
        System.out.println("Aadhar deleted: " + aadharDeleted);

        em.close();
        emf.close();
    }
}

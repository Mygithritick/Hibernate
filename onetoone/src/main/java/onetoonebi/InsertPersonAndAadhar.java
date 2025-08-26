package onetoonebi;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class InsertPersonAndAadhar {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        // Create Aadhar
        Aadhar aadhar = new Aadhar(123456789042L);

        // Create Person
        Person person = new Person(987654321057L, "Hritick3", "Kolkata");

        // Set both sides
        person.setAadhar(aadhar);
        aadhar.setPerson(person);

        // Persist
        et.begin();
        em.persist(aadhar);  // Persist Aadhar first to avoid transient error
        et.commit();

        em.close();
        emf.close();

        System.out.println("Data inserted successfully.");
    }
}

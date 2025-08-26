package caching;

import javax.persistence.*;

public class TestToSave {
    public static void main(String[] args) {

        // Make sure this matches persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");

        // Insert a Car
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Car c1 = new Car(2, 20000, "Honda");

        et.begin();
        em.persist(c1);
        et.commit();
        em.close();

       
    }
}

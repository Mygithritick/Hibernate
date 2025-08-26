package manytoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSave {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        //create Fans objects
        Fans f1=new Fans(101,"Priyangshu",5);
        Fans f2=new Fans(102,"Gourav",21);
        //create actors object
        Actors a1=new Actors("Superstar","Rajni");
        f1.setActor(a1);
        f2.setActor(a1);
        et.begin();
        em.persist(a1);
        em.persist(f1);
        em.persist(f2);
        et.commit();
        
        

	}

}

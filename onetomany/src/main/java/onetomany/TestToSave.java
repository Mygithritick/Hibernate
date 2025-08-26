package onetomany;
import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
public class TestToSave
{
	public static void main(String args[])
	{

EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        
        //create secret donar object
        SecretDonar sd=new SecretDonar("Devil","Devi Lal",999999);
        //create 2 orphanges object
        Orphange o1=new Orphange("Durga Orphange",23,21,9000);
        Orphange o2=new Orphange("Modak",12,8,5000);
        sd.setOrphanges(Arrays.asList(o1,o2));
        et.begin();
        em.persist(sd);
        em.persist(o1);
        em.persist(o2);
        et.commit();
	}
}
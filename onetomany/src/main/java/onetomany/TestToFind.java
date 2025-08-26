package onetomany;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

//Task ->to find SecretDonor and his/her related orphanages info
public class TestToFind {
	public static void main(String args[])
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
         
        SecretDonar sd=em.find(SecretDonar.class, "Devil");
        if(sd!=null)
        {
        	List<Orphange>orphanges=sd.getOrphanges();
        	for(Orphange o:orphanges)
        		System.out.println(o);
        }
        
	}
	

}

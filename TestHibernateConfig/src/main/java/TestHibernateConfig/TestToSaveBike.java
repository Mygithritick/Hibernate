package TestHibernateConfig;

import TestHibernateConfig.model.Bike;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSaveBike {
	public static void main(String args[])
	{
		 EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
	        EntityManager em = emf.createEntityManager();
	        EntityTransaction et=em.getTransaction();
	        et.begin();
	        Bike b=new Bike(1,"TVSXL");//Transient stage
	        em.persist(b);//persist stage
	        et.commit();
	        em.close();//detach stage
	        
	        

	}

}

package onetomanybi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestToFind {
	public static void main(String args[])
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();
        Bank b=em.find(Bank.class,"SBI" );
        System.out.println(b);
        if(b!=null)
        {
        	for(Accounts a:b.getAccounts())
        		System.out.println(a);
        }
        

	}

}

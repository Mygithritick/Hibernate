package jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test2 {
	public static void main(String args[])
	{
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("hritick");
	EntityManager em=emf.createEntityManager();
	Student s=new Student(1,"Hritick","Kolkata");
	EntityTransaction et=em.getTransaction();
	et.begin();
	em.persist(s);
	et.commit();
	System.out.println("Done");

}
}

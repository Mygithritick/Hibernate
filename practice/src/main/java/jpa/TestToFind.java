package jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

public class TestToFind {
	public static void main(String args[])
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("hritick");
		EntityManager em=emf.createEntityManager();
		String jpql="select s from Student s where s.name=:sname";
		/*Query q=em.createQuery(jpql);
		q.setParameter("sname","Hritick");
		Student student=(Student)q.getSingleResult();*/
		TypedQuery<Student>q=em.createQuery(jpql,Student.class);
		q.setParameter("sname","Hritick");
		Student s=q.getSingleResult();
		System.out.println(s);
	}

}

package jpa;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestCustomQuery {
	//select *from tableName->SQL query
	//select EntityClassName from EntityClassname
	//select s from student s==select * from student
	public static void main(String args[])
	{
		//create EntityManagerfactory object
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("hritick");
		//create EntityManager object 
		EntityManager em=emf.createEntityManager();
		//for custom queries we need to create query object
		Query q=em.createQuery("select s from Student s");
		List<Student>students=q.getResultList();
		for(Student s:students)System.out.println(s);
		
		
	}

}

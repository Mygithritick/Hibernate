package jpa;

import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test {
	public static void main(String args[])
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("hritick");
		EntityManager em=emf.createEntityManager();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student ID to update address");
		int id=sc.nextInt();
		sc.nextLine();
		Student s=em.find(Student.class,id);	
		if(s!=null)
		{
			System.out.println("Enter new address");
			String newAddress=sc.nextLine();
			s.setAddress(newAddress);
			EntityTransaction et=em.getTransaction();
			et.begin();
			em.merge(s);
			et.commit();
			
		}
	}

}

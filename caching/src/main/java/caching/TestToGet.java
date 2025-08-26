package caching;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class TestToGet {
	public static void main(String[] args) {
		SessionFactory sf=(SessionFactory)new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session s=sf.openSession();
		Session s1=sf.openSession();
		System.out.println(s.get(Car.class, 1)); 
		System.out.println(s1.get(Car.class, 1)); 
	}
}
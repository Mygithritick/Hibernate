package TestHibernateConfig.repository;

import TestHibernateConfig.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeRepository {
    
    private static  EntityManagerFactory emf = 
            Persistence.createEntityManagerFactory("hritick");
    
    // Save an Employee entity
    public  void save() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
            et.begin();
            em.persist(new Employee("Akash",42000));   // pass the entity object
            et.commit();
       
    }
}

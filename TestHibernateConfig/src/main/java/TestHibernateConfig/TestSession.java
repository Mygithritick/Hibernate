package TestHibernateConfig;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import TestHibernateConfig.model.Bike;

public class TestSession {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        // Step 1: Create SessionFactory (reads hibernate.cfg.xml)
        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        // Step 2: Open Session
        Session s = sf.openSession();

        // Step 3: Begin Transaction
        Transaction t = s.beginTransaction();

        // -------------------------------
        // CREATE
        // -------------------------------
        Bike b1 = new Bike(1, "Yamaha");
        Bike b2 = new Bike(2, "Honda");
        s.save(b1);
        s.save(b2);
        System.out.println(" Bikes saved!");

        // -------------------------------
        // READ (find by ID)
        // -------------------------------
        Bike foundBike = s.get(Bike.class, 2);
        if (foundBike != null) {
            System.out.println("Found Bike: " + foundBike);
        } else {
            System.out.println("No Bike found with ID 2");
        }

        // -------------------------------
        // UPDATE
        // -------------------------------
        if (foundBike != null) {
            foundBike.setBrand("Honda Updated");
            s.update(foundBike); // or just commit after setting, Hibernate tracks changes
            System.out.println("Bike updated: " + foundBike);
        }

        // -------------------------------
        // DELETE
        // -------------------------------
        Bike deleteBike = s.get(Bike.class, 1);
        if (deleteBike != null) {
            s.delete(deleteBike);
            System.out.println(" Deleted Bike: " + deleteBike);
        }

        // Step 4: Commit transaction
        t.commit();

        // Step 5: Close session & factory
        s.close();
        sf.close();

        System.out.println(" All operations done!");
    }
}

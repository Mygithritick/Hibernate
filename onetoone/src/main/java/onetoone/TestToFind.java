package onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestToFind {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();

        // Find Car by primary key
        Car car = em.find(Car.class, 1);

        if (car != null) {
            System.out.println("Car details: " + car);

            // Access Engine (since unidirectional, Car owns the relationship)
            Engine engine = car.getE();
            if (engine != null) {
                System.out.println("Engine details: " + engine);
            } else {
                System.out.println("No engine linked to this car.");
            }
        } else {
            System.out.println("Car not found.");
        }

        em.close();
        emf.close();
    }
}

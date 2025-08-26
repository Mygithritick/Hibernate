package onetoone;

import java.util.InputMismatchException;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToUpdateEngine2 {
    
    // Static Scanner to get input from the user
    public static Scanner s = new Scanner(System.in);

    public static void main(String args[]) {
        try {
            // Step 1: Create EntityManagerFactory and EntityManager
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
            EntityManager em = emf.createEntityManager();
            EntityTransaction et = em.getTransaction();

            // Step 2: Ask user to enter Car ID
            System.out.println("User, please enter the Car ID:");
            
            // Step 3: Find the Engine associated with the given Car ID
            // em.find(Car.class, id) → returns Car object
            // .getE() → gets the associated Engine
            Engine e = em.find(Car.class, s.nextInt()).getE();

            // Step 4: Ask user to enter new HP (horsepower) value
            System.out.println("Enter new HP (horsepower) for this engine:");
            e.setHp(s.nextDouble()); // Update the HP of the engine

            // Step 5: Begin transaction and update engine using merge
            et.begin();
            em.merge(e); // Persist the updated engine to the database
            et.commit(); // Commit the changes

        } catch (NullPointerException | InputMismatchException e) {
            // Catch errors if:
            // - Car is not found (NullPointerException)
            // - User input is invalid (InputMismatchException)

            if (e instanceof NullPointerException)
                System.out.println("Invalid Car ID. Please enter a valid Car ID.");
            else
                System.out.println("Invalid input. Please enter numbers only.");
        }
    }
}

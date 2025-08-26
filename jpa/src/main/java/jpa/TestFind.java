package jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestFind {
    public static void main(String args[]) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hritick");
        EntityManager em = emf.createEntityManager();

        try {
            Student s = em.find(Student.class, 1);
            if (s != null) {
                System.out.println(s);
            } else {
                System.out.println("Student with id 1 not found.");
            }
        } finally {
            em.close();
            emf.close();
        }
    }
}



package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Get the SessionFactory from our utility class
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        // --- CREATE ---
        System.out.println("--- CREATING NEW STUDENT ---");
        Student studentToCreate = new Student("John", "Doe", "john.doe@email.com");

        // Use try-with-resources to auto-close the session
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(studentToCreate); // Save the student
            transaction.commit();
            System.out.println("Student created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- READ (by ID) ---
        System.out.println("\n--- READING STUDENT BY ID (ID: " + studentToCreate.getId() + ") ---");
        try (Session session = sessionFactory.openSession()) {
            // Get the student with the primary key (ID)
            Student retrievedStudent = session.get(Student.class, studentToCreate.getId());
            System.out.println("Retrieved student: " + retrievedStudent);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- UPDATE ---
        System.out.println("\n--- UPDATING STUDENT (ID: " + studentToCreate.getId() + ") ---");
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            // First, retrieve the student you want to update
            Student studentToUpdate = session.get(Student.class, studentToCreate.getId());

            // Modify the object
            studentToUpdate.setEmail("john.doe.updated@email.com");

            // Hibernate automatically detects the change and updates the DB on commit
            transaction.commit();
            System.out.println("Student updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- READ (All Students) ---
        System.out.println("\n--- READING ALL STUDENTS ---");
        try (Session session = sessionFactory.openSession()) {
            // Use HQL (Hibernate Query Language) to fetch all students
            List<Student> students = session.createQuery("FROM Student", Student.class).list();

            for (Student s : students) {
                System.out.println(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- DELETE ---
        System.out.println("\n--- DELETING STUDENT (ID: " + studentToCreate.getId() + ") ---");
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            // First, retrieve the student
            Student studentToDelete = session.get(Student.class, studentToCreate.getId());

            // Delete the student
            if (studentToDelete != null) {
                session.remove(studentToDelete);
                System.out.println("Student deleted successfully!");
            }
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Don't forget to shut down the session factory at the end
        HibernateUtil.shutdown();
    }
}
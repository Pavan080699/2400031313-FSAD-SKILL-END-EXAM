package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();

        // 1. Insert Operation (Persistent Object)
        insertBook(sf);

        // 2. Update Operation
        updateBookStatus(sf, 1, false);

        sf.close();
    }

    public static void insertBook(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction t = session.beginTransaction();

        Library lib = new Library();
        lib.setBookName("Hibernate Mastery");
        lib.setAuthor("Java Expert");
        lib.setGenre("Technology");
        lib.setAvailable(true);

        session.persist(lib); // Object is now in Persistent state
        t.commit();
        System.out.println("Book saved successfully!");
        session.close();
    }

    public static void updateBookStatus(SessionFactory sf, int id, boolean status) {
        Session session = sf.openSession();
        Transaction t = session.beginTransaction();

        // Retrieving a persistent object
        Library lib = session.get(Library.class, id);
        if (lib != null) {
            lib.setAvailable(status); // Automatic Dirty Checking will update the DB
            t.commit();
            System.out.println("Book status updated!");
        } else {
            System.out.println("Book not found.");
        }
        session.close();
    }
}
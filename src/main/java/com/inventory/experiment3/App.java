package com.inventory.experiment3;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Insert Data
        session.save(new Product("Pen", 10.0, 50, "Stationery"));
        session.save(new Product("Book", 100.0, 20, "Education"));
        session.save(new Product("Bag", 500.0, 5, "Accessories"));

        tx.commit();

        // HQL Example
        List<Product> products = session
                .createQuery("FROM Product ORDER BY price ASC", Product.class)
                .getResultList();

        System.out.println("Products sorted by price:");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
        factory.close();
    }
}

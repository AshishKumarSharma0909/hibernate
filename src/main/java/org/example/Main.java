package org.example;

import org.example.models.Brand;
import org.example.models.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Main Start");

        SessionFactory sessionFactory = new Configuration()
                .configure("Hibernate.cfg.xml")  // ✅ correct filename
                .buildSessionFactory();

        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        // ✅ Example: saving a Brand object
        Brand brand = new Brand();
        Product product=new Product();

        brand.setName("Nike");
        product.setName("jordan");
        brand.setProduct(product);
        session.save(brand);

        tx.commit();
        session.close();
        sessionFactory.close();
        System.out.println("Done!");
    }
}

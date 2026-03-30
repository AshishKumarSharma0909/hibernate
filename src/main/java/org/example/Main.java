package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
     public static void main(String[] args) {
         System.out.println("Main Start");
         SessionFactory sessionFactory= new Configuration().configure("hibernate.cfg.xml") // config file load
                 .buildSessionFactory();
         Session session = sessionFactory.openSession();
         Transaction tx= session.beginTransaction();

         tx.commit();
         session.close();
    }
}

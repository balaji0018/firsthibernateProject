package com.kodnest.firsthibernateProject;


import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
        System.out.println("Enter Student name,marks,email");
        Student s1 = new Student(scan.next(),scan.nextInt(),scan.next());
        
        
        //Steps for hibernate
        //step-1 Load the configuration file
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        
        //step-2 Create sessionfactory
        SessionFactory factory =  configuration.buildSessionFactory();
        
        //step - 3 open session
        Session session = factory.openSession();
        
        //step -4 start the transcation
        Transaction transcation = session.beginTransaction();
        
        //step-5 perform operation
        session.persist(s1);
        
        //step - 6 commit the trnacstion
        transcation.commit();
        
        //step -7 close the session and session factory
        session.close();
        factory.close();
    }
}

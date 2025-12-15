package com.mulla.FifthProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner scan = new Scanner(System.in);
    	System.out.println("Enter the name,email,phone");
    	Student st = new Student(scan.next(),scan.next(),scan.next());
    	System.out.println("Enter the Street,City,State,ZipCode");
    	Address ad = new Address(scan.next(),scan.next(),scan.next(),scan.next());
    	st.setAddress(ad);
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
     Session session =   factory.openSession();
    Transaction transaction =  session.beginTransaction();
    session.persist(st);
    transaction.commit();
   session.close();
   factory.close();
   scan.close();
    
     
       
    }
}

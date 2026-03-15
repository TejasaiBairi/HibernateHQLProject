package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class AddProducts {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

Transaction tx = session.beginTransaction();

session.save(new Product("Laptop","Electronics",55000,5));
session.save(new Product("Mouse","Accessories",500,20));
session.save(new Product("Keyboard","Accessories",1500,15));
session.save(new Product("Printer","Electronics",12000,4));
session.save(new Product("Monitor","Electronics",15000,6));
session.save(new Product("Tablet","Electronics",30000,3));
session.save(new Product("Camera","Electronics",25000,2));
session.save(new Product("Speaker","Accessories",3500,10));

tx.commit();

session.close();

System.out.println("Products inserted successfully");

}

}
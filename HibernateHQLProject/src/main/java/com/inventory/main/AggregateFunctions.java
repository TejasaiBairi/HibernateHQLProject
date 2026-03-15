package com.inventory.main;

import org.hibernate.Session;

import com.inventory.util.HibernateUtil;

public class AggregateFunctions {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

Long total =
(Long)session.createQuery("SELECT COUNT(*) FROM Product").uniqueResult();

System.out.println("Total Products: "+total);

Long available =
(Long)session.createQuery("SELECT COUNT(*) FROM Product WHERE quantity>0")
.uniqueResult();

System.out.println("Products with quantity >0: "+available);

Object[] price =
(Object[])session.createQuery("SELECT MIN(price), MAX(price) FROM Product")
.uniqueResult();

System.out.println("Minimum Price: "+price[0]);
System.out.println("Maximum Price: "+price[1]);

session.close();

}

}
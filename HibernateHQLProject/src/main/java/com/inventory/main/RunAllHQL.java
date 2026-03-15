package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class RunAllHQL {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 1 Insert Products
        session.save(new Product("Laptop","Electronics",55000,5));
        session.save(new Product("Mouse","Accessories",500,20));
        session.save(new Product("Keyboard","Accessories",1500,15));
        session.save(new Product("Printer","Electronics",12000,4));
        session.save(new Product("Monitor","Electronics",15000,6));
        session.save(new Product("Tablet","Electronics",30000,3));

        System.out.println("Products Inserted\n");

        // 2 Sort Price Ascending
        System.out.println("Sort Price ASC");
        Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC",Product.class);
        List<Product> list1 = q1.list();

        for(Product p:list1){
            System.out.println(p.getName()+" "+p.getPrice());
        }

        // 3 Sort Price Descending
        System.out.println("\nSort Price DESC");
        Query<Product> q2 = session.createQuery("FROM Product ORDER BY price DESC",Product.class);

        for(Product p:q2.list()){
            System.out.println(p.getName()+" "+p.getPrice());
        }

        // 4 Sort Quantity
        System.out.println("\nSort Quantity Highest First");
        Query<Product> q3 = session.createQuery("FROM Product ORDER BY quantity DESC",Product.class);

        for(Product p:q3.list()){
            System.out.println(p.getName()+" "+p.getQuantity());
        }

        // 5 Pagination First 3
        System.out.println("\nFirst 3 Products");
        Query<Product> q4 = session.createQuery("FROM Product",Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);

        for(Product p:q4.list()){
            System.out.println(p.getName());
        }

        // 6 Pagination Next 3
        System.out.println("\nNext 3 Products");
        Query<Product> q5 = session.createQuery("FROM Product",Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);

        for(Product p:q5.list()){
            System.out.println(p.getName());
        }

        // 7 Aggregate Functions
        Long total =
        (Long)session.createQuery("SELECT COUNT(*) FROM Product").uniqueResult();

        System.out.println("\nTotal Products : "+total);

        Object[] price =
        (Object[])session.createQuery("SELECT MIN(price),MAX(price) FROM Product").uniqueResult();

        System.out.println("Minimum Price : "+price[0]);
        System.out.println("Maximum Price : "+price[1]);

        // 8 Group By Description
        System.out.println("\nGroup By Description");

        Query groupQuery =
        session.createQuery("SELECT description,COUNT(*) FROM Product GROUP BY description");

        List<Object[]> groupList = groupQuery.list();

        for(Object[] row:groupList){
            System.out.println(row[0]+" : "+row[1]);
        }

        // 9 Price Range Filter
        System.out.println("\nProducts between 1000 and 20000");

        Query<Product> q6 =
        session.createQuery("FROM Product WHERE price BETWEEN 1000 AND 20000",Product.class);

        for(Product p:q6.list()){
            System.out.println(p.getName()+" "+p.getPrice());
        }

        // 10 LIKE Query
        System.out.println("\nNames starting with M");

        Query<Product> q7 =
        session.createQuery("FROM Product WHERE name LIKE 'M%'",Product.class);

        for(Product p:q7.list()){
            System.out.println(p.getName());
        }

        tx.commit();
        session.close();

    }
}
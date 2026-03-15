package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class PaginationFirst3 {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

Query<Product> query =
session.createQuery("FROM Product", Product.class);

query.setFirstResult(0);
query.setMaxResults(3);

List<Product> list = query.list();

for(Product p : list){
System.out.println(p.getName()+" "+p.getPrice());
}

session.close();

}

}
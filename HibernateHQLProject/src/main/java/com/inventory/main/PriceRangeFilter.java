package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class PriceRangeFilter {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

Query<Product> query =
session.createQuery(
"FROM Product WHERE price BETWEEN 1000 AND 20000",
Product.class);

List<Product> list = query.list();

for(Product p:list){
System.out.println(p.getName()+" "+p.getPrice());
}

session.close();

}

}
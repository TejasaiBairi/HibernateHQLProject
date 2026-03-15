package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.util.HibernateUtil;

public class GroupByDescription {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

Query query =
session.createQuery(
"SELECT description, COUNT(*) FROM Product GROUP BY description");

List<Object[]> list = query.list();

for(Object[] row : list){
System.out.println(row[0]+" : "+row[1]);
}

session.close();

}

}
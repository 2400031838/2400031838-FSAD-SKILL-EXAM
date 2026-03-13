package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

 public static void main(String[] args) {

  SessionFactory factory = new Configuration()
      .configure()
      .addAnnotatedClass(Supplier.class)
      .buildSessionFactory();

  Session session = factory.openSession();

  session.beginTransaction();

  Supplier s = new Supplier("ABC","Electronics",new Date(),"Active");

  session.save(s);

  session.getTransaction().commit();

  System.out.println("Inserted Successfully");

  session.close();
  factory.close();
 }
}
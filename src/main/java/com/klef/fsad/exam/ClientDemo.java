package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");
cfg.addAnnotatedClass(Payment.class);

SessionFactory factory = cfg.buildSessionFactory();
Session session = factory.openSession();

Transaction tx = session.beginTransaction();


// INSERT RECORD
Payment p = new Payment("John", new Date(), "Completed", 5000);
session.save(p);

tx.commit();

System.out.println("Record Inserted Successfully");


// DELETE USING HQL WITH NAMED PARAMETER

session.beginTransaction();

Query q = session.createQuery("delete from Payment where id = :pid");
q.setParameter("pid", 1);

int result = q.executeUpdate();

session.getTransaction().commit();

System.out.println("Records Deleted : " + result);

session.close();
factory.close();

}
}
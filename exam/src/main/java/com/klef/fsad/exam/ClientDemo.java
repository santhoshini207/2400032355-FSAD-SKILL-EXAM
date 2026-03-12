package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT OPERATION
        Supplier s = new Supplier();
        s.setName("Dell");
        s.setDescription("Laptop Supplier");
        s.setDate(new Date());
        s.setStatus("Active");

        session.save(s);

        System.out.println("Supplier Inserted Successfully");

        tx.commit();

        // UPDATE OPERATION
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        Supplier sup = session.get(Supplier.class, 1);

        if(sup != null)
        {
            sup.setName("ASUS");
            sup.setStatus("active");

            session.update(sup);
            System.out.println("Supplier Updated Successfully");
        }

        tx.commit();
        session.close();
    }
}
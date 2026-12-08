package org.example.hibernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App
{
    public static void main(String[] args) {
        Student student=new Student();
        student.setName("SUNKIT");
        student.setFavColour("WHITE");
        student.setDescription("I LOVE spf PLUS");
        Certificate certificate=new Certificate();
        certificate.setTitle("SPRING BOOT CERTIFICATION");
        certificate.setAbout("THIS IS BACKEND CERTIFICATION");
        certificate.setLink("LINK");
        Certificate certificate1=new Certificate();
        certificate1.setTitle("HIBERNATE CERTIFICATE");
        certificate1.setAbout("THIS IS HIBERNATE CERTIFICATION");
        certificate1.setLink("LINK");
        certificate.setStudent(student);
        certificate1.setStudent(student);
        student.getCertificates().add(certificate);
        student.getCertificates().add(certificate1);
   SessionFactory sessionFactory=org.example.sessionfactory.SessFact.getSessionFactory();
        System.out.println(sessionFactory);
        Session session=sessionFactory.openSession();
        Transaction transaction=null;
        try
        {
          transaction=session.beginTransaction();
            session.persist(student);
          transaction.commit();
            System.out.println("STUDENT ADDED SUCCESSFULLY");
        }
        catch (Exception e)
        {
          if (transaction!=null)
          {
              transaction.rollback();
          }
            e.printStackTrace();
        }
        finally {
            session.close();
        }
}
}

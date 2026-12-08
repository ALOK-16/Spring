package org.example.sessionfactory;

import org.example.hibernate.Certificate;
import org.example.hibernate.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessFact
{
    private static SessionFactory sessionFactory;
    static
    {
        try
        {
            if (sessionFactory==null)
            {
                sessionFactory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class).addAnnotatedClass(Certificate.class).buildSessionFactory();
            }

        } catch (Exception e)
        {
            throw new RuntimeException("Error in Creating Session Factory " + e.getMessage());
        }

    }
    public static SessionFactory getSessionFactory()
    {
        return sessionFactory;
    }
}

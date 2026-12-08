package org.example.service;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.hibernate.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.springframework.stereotype.Service;
import org.example.sessionfactory.SessFact;

import java.util.List;
import java.util.Scanner;



@Service
public class HibStuSer {
    Scanner sc = new Scanner(System.in);
    private SessionFactory sessionFact = SessFact.getSessionFactory();

    //SAVE STUDENT
    public void SaveStudent(Student student) {

        try (Session session = sessionFact.openSession()) {
            session.persist(student);
            session.beginTransaction().commit();
            System.out.println("STUDENT SAVED SUCCESSFULLY");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //GET STUDENT BY ID
    public Student getStudentById(int Id) {
        try (Session session = sessionFact.openSession()) {
            Student student = session.find(Student.class, Id);
            return student;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    //UPDATE STUDENT BY ID
    public Student updateStudent(int Id, Student student) {
        try (Session session = sessionFact.openSession()) {
            Transaction transaction = session.beginTransaction();
            Student oldstudent = session.find(Student.class, Id);
            if (oldstudent != null) {
                oldstudent.setName(student.getName());
                oldstudent.setFavColour(student.getFavColour());
                oldstudent.setDescription(student.getDescription());
                oldstudent = session.merge(oldstudent);
            }
            transaction.commit();
            return oldstudent;
        }
    }
    //DELETE STUDENT BY ID
    public void deleteStudent(int Id) {
        try (Session session = sessionFact.openSession()) {
            Transaction transaction = session.beginTransaction();
            Student deleteBYId = session.find(Student.class, Id);
            if (deleteBYId != null) {
                session.remove(deleteBYId);
            }
            transaction.commit();
        }
    }

    //GET ALL STUDENT USING HQL
    public List<Student> getAllStudentsHQL() {
        try (Session session = sessionFact.openSession()) {


            String getHQL = "FROM Student";
            Query<Student> query = session.createQuery(getHQL, Student.class);
            return query.list();
        }
    }
    //GET STUDENT BY NAME
    public Student getStudentByNameHql(String name) {
        try (Session session=sessionFact.openSession())
        {
            String getNameByHql="FROM STUDENT WHERE name = : studentName";
           Query<Student> query= session.createQuery(getNameByHql,Student.class);
           query.setParameter("studentName",name);
           return query.uniqueResult();

        }
    }
    public List<Student> getStudentsByCollegeCriteria(String favColour) {
        try (Session session = sessionFact. openSession()){

        HibernateCriteriaBuilder criteriaBuilder =session.getCriteriaBuilder();
        CriteriaQuery<Student> query = criteriaBuilder. createQuery (Student.class);
        Root<Student> root = query. from(Student. class);
        query.select(root). where(criteriaBuilder.equal(root.get("favColour"),favColour)) ;
        Query<Student> query2 = session. createQuery(query);
        return query2. getResultList();
        }
}
}

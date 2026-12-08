package org.example;

import org.example.autowire.Business;
import org.example.collections.Employee;
import org.example.constructor.Person;
import org.example.reference.Test1;
import org.example.reference.Test2;
import org.example.spel.NoConfig;
import org.example.spel.SpelDemo;
import org.example.springjdbc.dao.StudentDao;
import org.example.standalonecollection.SchoolGroup;
import org.example.staticdi.Car;
import org.example.stereotype.CarCollection;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class AppTest
{
    public static void main(String[] args) {
        //ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml")
       AbstractApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
        Student std1= (Student) context.getBean("student");
        Employee emp=(Employee) context.getBean("employee");
        Test1 test1=(Test1) context.getBean("test1");
        Test2 test2=(Test2) context.getBean("test2");
        Person person=(Person) context.getBean("person");
        Business bussiness=(Business) context.getBean("business");
        SchoolGroup schoolGroup=(SchoolGroup) context.getBean("schoolgroup");
        CarCollection carCollection=(CarCollection) context.getBean(CarCollection.class);
        SpelDemo spelDemo=(SpelDemo) context.getBean(SpelDemo.class);
        ApplicationContext context1 =new AnnotationConfigApplicationContext(NoConfig.class);
        NoConfig noConfig=context1.getBean("noconfig",NoConfig.class);
        Car car=(Car) context.getBean("car");
        StudentDao studentDao= context.getBean("studentdao",StudentDao.class);
        org.example.springjdbc.entities.Student student=new org.example.springjdbc.entities.Student();
        List<org.example.springjdbc.entities.Student> students= studentDao.getAllStudents();
        System.out.println(students);
        //student.setName("ABHI");
        //student.setCity("MUMBAI");
        //int result=studentDao.insert(student);
        //System.out.println("STUDENT ADDED : " +result);
        //org.example.springjdbc.entities.Student student1=studentDao.getStudent("ALOK");
        //System.out.println(student1);
        //int del=studentDao.delete(stu,"HARSH");
        //System.out.println("NUMBER OF ROW DELETED :" +del);
        //stu.setName("ALOK");
        //stu.setCity("MUMBAI");
        //int update=studentDao.change(stu,"ALOK SHUKLA");
        //System.out.println("NUMBER OF ROW UPDATED IS :"+update);
        //System.out.println(car.carname());
        //noConfig.Con();
        //System.out.println(noConfig);
        //System.out.println(spelDemo);
        //SpelExpressionParser spelExpression=new SpelExpressionParser();
        //Expression expression=spelExpression.parseExpression("28+4");
        //System.out.println(expression.getValue());
        //System.out.println(carCollection);
        //org.example.stereotype.Employee employee1=(org.example.stereotype.Employee) context.getBean("stereoemployee",org.example.stereotype.Employee.class);
        //System.out.println(employee1);
        //System.out.println(schoolGroup);
        //System.out.println(bussiness);
        //context.registerShutdownHook();
        //Course course=(Course) context.getBean("course");
        //System.out.println(course);
        //Cycle cycle=(Cycle) context.getBean("cycle");
        //context.registerShutdownHook();
        //Machine machine=(Machine) context.getBean("machine");
        //System.out.println(machine);
        //System.out.println(cycle);
        //registering shutdown hook
        //context.registerShutdownHook();
        //System.out.println(person.toString());
        //System.out.println(test1.x());
        //System.out.println(test2.y());
        //System.out.println(emp.name());
        //System.out.println(emp.phones());
        //System.out.println(emp.addresses());
        //System.out.println(emp.courses());




    }
}

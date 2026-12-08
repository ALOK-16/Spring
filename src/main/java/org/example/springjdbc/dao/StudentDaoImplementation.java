package org.example.springjdbc.dao;

import org.example.springjdbc.entities.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;
@Component("StudentDao")
public class StudentDaoImplementation implements StudentDao
{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int insert(Student student)
    {
        int r = this.jdbcTemplate.update("insert into STUDENT(NAME,CITY) values(?,?)", student.getName(), student.getCity());
        return r;
    }
    public int change(Student student,String OldName)
    {
        String sql="UPDATE STUDENT SET NAME=?,CITY=? WHERE NAME=?";
        int r=this.jdbcTemplate.update(sql,student.getName(),student.getCity(),OldName);
        return r;
    }
    public int delete(Student student,String Name)
    {
        String sql = "DELETE FROM STUDENT WHERE NAME=?";
        int r = this.jdbcTemplate.update(sql,Name);
        return r;
    }
    public Student getStudent(String Name)
    {
        String sql="SELECT * FROM STUDENT WHERE NAME=? ";
        RowMapper<Student> rowMapper=new RowMapperImplementation();
        Student student=this.jdbcTemplate.queryForObject(sql,rowMapper,Name);
        return student;
    }
    public List<Student> getAllStudents()
    {
        String sql="SELECT * FROM STUDENT";
        List<Student> s=this.jdbcTemplate.query(sql,new RowMapperImplementation());
        return s;

    }

    public JdbcTemplate jdbcTemplate()
    {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}

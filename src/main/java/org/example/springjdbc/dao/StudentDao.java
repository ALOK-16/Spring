package org.example.springjdbc.dao;

import org.example.springjdbc.entities.Student;

import java.util.List;

public interface StudentDao
{
    public int insert(Student student);
    public int change(Student student,String OldName );
    public int delete(Student student,String Name);
    public Student getStudent(String Name);
    public List<Student> getAllStudents();
}

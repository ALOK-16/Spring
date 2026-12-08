package org.example;

public class Student
{
    private int StudentId;
    private String StudentName;
    private String StudentAddress;

    public Student(String studentName, int studentId, String studentAddress) {
        StudentName = studentName;
        StudentId = studentId;
        StudentAddress = studentAddress;
    }

    public Student()
    {
        super();
    }

    public int StudentId() {
        return StudentId;
    }

    public void setStudentId(int studentId) {
        StudentId = studentId;
    }

    public String StudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String StudentAddress() {
        return StudentAddress;
    }

    public void setStudentAddress(String studentAddress) {
        StudentAddress = studentAddress;
    }

    @Override
    public String toString() {
        return "Student{" +
                "StudentId=" + StudentId +
                ", StudentName='" + StudentName + '\'' +
                ", StudentAddress='" + StudentAddress + '\'' +
                '}';
    }
}

package org.example.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Course
{
    private String Subject;

    public String Subject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    @Override
    public String toString() {
        return "Course{" + "Subject='" + Subject + '\'' + '}';
    }
    @PostConstruct
    public void start()
    {
        System.out.println("starting course");
    }
    @PreDestroy
    public void end()
    {
        System.out.println("ending course");
    }
}

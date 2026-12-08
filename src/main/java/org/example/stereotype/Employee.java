package org.example.stereotype;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("stereoemployee")
public class Employee {
    @Value("ALOK SHUKLA")
    private String Name;
    @Value("SDE-3")
    private String Role;
    @Value("4")
    private int Experience;
    @Value("1000000000")
    private int Salary;

    public List<String> Address() {
        return Address;
    }

    public void setAddress(List<String> address) {
        Address = address;
    }

    @Value("#{add}")
    private List<String> Address;

    public String Name() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String Role() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    public int Experience() {
        return Experience;
    }

    public void setExperience(int experience) {
        Experience = experience;
    }

    public int Salary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Name='" + Name + '\'' +
                ", Role='" + Role + '\'' +
                ", Experience=" + Experience +
                ", Salary=" + Salary +
                ", Address=" + Address +
                '}';
    }
}
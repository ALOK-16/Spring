package org.example.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee
{
    private String name;
    private List<String> phones;
    private Set <String> addresses;
    private Map <String, String> courses;

    public Employee()
    {
    }



    public Employee(String name, List<String> phones, Set<String> addresses, Map<String, String> courses)
    {
        this.name = name;
        this.phones = phones;
        this.addresses = addresses;
        this.courses = courses;
    }



    public Map<String, String> courses() {
        return courses;
    }

    public void setCourses(Map<String, String> courses) {
        this.courses = courses;
    }

    public Set<String> addresses() {
        return addresses;
    }

    public void setAddresses(Set<String> addresses) {
        this.addresses = addresses;
    }

    public List<String> phones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public String name() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}

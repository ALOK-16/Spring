package org.example.hibernate;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length =100,unique = true,nullable =false)
    private String name;
    @Column(length = 50,nullable = false)
    private String favColour;
    @Lob
    private String description;
    @OneToMany(mappedBy = "student",fetch =FetchType.LAZY,cascade = CascadeType.ALL)
    private List<Certificate> certificates=new ArrayList<>();

    public List<Certificate> getCertificates() {
        return certificates;
    }

    public void setCertificates(List<Certificate> certificates) {
        this.certificates = certificates;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getFavColour()
    {
        return favColour;
    }

    public void setFavColour(String favColour)
    {
        this.favColour = favColour;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", favColour='" + favColour + '\'' +
                '}';
    }


}

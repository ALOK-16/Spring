package org.example.hibernate;

import jakarta.persistence.*;

@Entity
@Table(name = "CERTIFICATE_CLASS")

public class Certificate
{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long certificateID;
    private String title;
    private String about;
    private String link;
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public long getCertificateID() {
        return certificateID;
    }

    public void setCertificateID(long certificateID) {
        this.certificateID = certificateID;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Certificate{" +
                "certificateID=" + certificateID +
                ", title='" + title + '\'' +
                ", about='" + about + '\'' +
                ", link='" + link + '\'' +
                ", student=" + student +
                '}';
    }

}

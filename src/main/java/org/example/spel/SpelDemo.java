package org.example.spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class SpelDemo
{
    @Value("#{3+2}")
private int x;
    @Value("#{8*5}")
private int y;
    @Value("#{T(java.lang.Math).sqrt(4)}")
    private int z;
    @Value("#{T(java.lang.Math).PI}")
    private double pi;
    @Value("#{new java.lang.String('Alok shukla')}")
    private String name;
    //@Value("#{T(java.lang.Boolean).TRUE}")
    @Value("#{true}")
    private Boolean isActive;

    public Boolean isActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public int z() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public int x() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int y() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public String name() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "SpelDemo{" +
                "x=" + x +
                ", y=" + y +
                ", z=" + z +
                ", pi=" + pi +
                ", name='" + name + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}

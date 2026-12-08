package org.example.stereotype;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CarCollection
{
    @Value("Lamborghini")
    private String Name;

    public String Name() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    @Override
    public String toString() {
        return "CarCollection{" +
                "Name='" + Name + '\'' +
                '}';
    }
}

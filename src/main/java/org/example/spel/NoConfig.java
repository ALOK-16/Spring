package org.example.spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Component("noconfig")
public class NoConfig
{
    @Value("Henry")
private String name;
public void Con()
{

    System.out.println("this is annotation based !");
}
    public String name()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    @Override
    public String toString() {
        return "NoConfig{" +
                "name='" + name + '\'' +
                '}';
    }
}

package org.example.autowire;

public class Address
{
    private String State;
    private  String City;

    public String State() {
        return State;
    }

    public void setState(String state) {
        State = state;
    }

    public String City() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    @Override
    public String toString() {
        return "Address{" + "State='" + State + '\'' + ", City='" + City + '\'' + '}';
    }
}

package org.example.autowire;

import org.springframework.beans.factory.annotation.Autowired;

public class Business
{
    @Autowired
private Address address;

    public Address address() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Business(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Business{" + "address=" + address + '}';
    }
}

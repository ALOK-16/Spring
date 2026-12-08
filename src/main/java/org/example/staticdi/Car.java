package org.example.staticdi;

public class Car
{
    private static String carname;

    public static String carname() {
        return carname;
    }

    public static void setCarname(String carname) {
        Car.carname = carname;
    }

}

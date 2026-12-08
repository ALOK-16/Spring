package org.example.lifecycle;

public class Cycle
{
    private int price;
public void Cycle(){}
    public int price()
    {
        return price;
    }

    public void setPrice(int price)
    {
        System.out.println("setting price");
        this.price = price;
    }
    @Override
    public String toString() {
        return "Cycle{" + "price=" + price + '}';
    }
    public void init()
    {
        System.out.println("inside init method ");
    }
    public void destroy()
    {
        System.out.println("inside destroy method");
    }


}

package org.example.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Machine implements InitializingBean, DisposableBean
{

    private int price;

    public int price() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Machine{" + "price=" + price + '}';
    }

    @Override
    public void afterPropertiesSet() throws Exception
    {
        //init
        System.out.println("Building Machine : init");
    }

    @Override
    public void destroy() throws Exception
    {
        //destroy
        System.out.println("Stopping Testing : destroy");
    }
}

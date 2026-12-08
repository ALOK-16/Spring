package org.example.reference;
public class Test1
{
    private int x;
    private Test2 t2;

    public int x() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
    public void setT2(Test2 t2)
    {
        this.t2=t2;
    }

    @Override
    public String toString() {
        return "Test1{" + "x=" + x + ", t2=" + t2 + '}';
    }
}

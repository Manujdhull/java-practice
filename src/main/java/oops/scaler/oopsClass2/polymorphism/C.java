package oops.scaler.oopsClass2.polymorphism;

public class C extends P{
    protected int d1 = 20;
    protected int d = 200;

    @Override
    protected void fun1(){
        System.out.println("C's fun1");
    }
    @Override
    protected void fun(){
        System.out.println("C's fun");
    }
    // static method can not be over ride
    static protected void fun2(){
        System.out.println("P's sfun");
    }
}

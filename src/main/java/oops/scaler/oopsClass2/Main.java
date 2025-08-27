package oops.scaler.oopsClass2;

public class Main {
    public static void main(String[] args) {
        Dog c = new Dog(14);
//        c.name = "Bheegi Billi";
        System.out.println(c.name + "System hae " +c.legs);

        c.eat();
        c.sleep();
    }
}

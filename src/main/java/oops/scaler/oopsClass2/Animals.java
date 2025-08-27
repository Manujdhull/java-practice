package oops.scaler.oopsClass2;

public class Animals {
    public int legs;
    public String name;
    private String animalName;

    public void sleep(){
        System.out.println("I am Sleeping");
    }

    public void eat(){
        System.out.println("I am Eating");
    }

    // after i am creating a constructor with args
//    this will give the error whyy?????
    public Animals(int noLegs){
        this.legs = noLegs;
    }
}

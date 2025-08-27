package oops.scaler.oopsClass2;

public class Cat extends Animals{

    // if we caeate a args contructor it cant be extend it shows error---
    // this gives me use the super keyword but whyyy????????

    // solution: bcz we cant call the Animals constructir without passing the argument

    public Cat(int legsCount){
        // with the help of this we can call the parent Argument Constructor
        // super has to be the first line of Constructors..
        super(legsCount);
    }
}

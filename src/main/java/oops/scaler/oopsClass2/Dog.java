package oops.scaler.oopsClass2;

import org.springframework.beans.factory.annotation.Autowired;

public class Dog extends Cat{
    @Autowired
    public Dog(int legsHere){
        super(legsHere);
    }
}

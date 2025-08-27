package oops.scaler.oopsClass2.atomicIntegers;

import java.util.concurrent.atomic.AtomicInteger;

public class Count {
    private AtomicInteger count;
    public Count(AtomicInteger count) {
        this.count = count;
    }

    public AtomicInteger getValue(){
        return count;
    }

    public void setValue(AtomicInteger value){
        this.count = value;
    }
}
package oops.scaler.oopsClass2.atomicIntegers;

import java.util.concurrent.atomic.AtomicInteger;

public class Adder implements Runnable {
    private Count count;
    public Adder (Count value) {
        this.count = value;
    }

    @Override
    public void run() {
        for(int i=1;i<=1000;i++){
            count.getValue().getAndIncrement();
        }
    }
}
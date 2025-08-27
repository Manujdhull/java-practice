package oops.scaler.oopsClass2.synchronization;

import java.util.concurrent.Callable;

public class Adder implements Runnable {
    private Count count;
    public Adder (Count value){
        this.count = value;
    }

    @Override
    public void run() {
        for(int i=1;i<=1000;i++){
            count.setValue(count.getValue() + 1);
        }
    }
}

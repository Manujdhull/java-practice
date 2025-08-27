package oops.scaler.oopsClass2.atomicIntegers;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        AtomicInteger count = new AtomicInteger(10);
        Count c = new Count(count);
        Adder adder = new Adder(c);
        Subtractor subtractor = new Subtractor(c);

        Thread t1 = new Thread(adder);
        Thread t2 = new Thread(subtractor);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count.get());
    }
}

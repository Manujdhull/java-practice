package oops.scaler.oopsClass2.mutex;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Count c = new Count(10);
        ReentrantLock mutex = new ReentrantLock();
//        ReentrantLock mutex1 = new ReentrantLock(); if we can use another mutex for bith then not working syncronously

        Adder adder = new Adder(c,mutex);
        Subtractor subtractor = new Subtractor(c,mutex);

        Thread adderThread = new Thread(adder);
        Thread subtractorThread = new Thread(subtractor);

        adderThread.start();
        subtractorThread.start();

        adderThread.join();
        subtractorThread.join();

        System.out.println(c.getValue()); // this value is always a same value what we achieve the syncronization
        System.out.println(Count.okay());

    }
}

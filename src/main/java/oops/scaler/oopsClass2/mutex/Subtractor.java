package oops.scaler.oopsClass2.mutex;

import java.util.concurrent.locks.ReentrantLock;

public class Subtractor implements Runnable {
    private Count count;
    private ReentrantLock mutex;

    public Subtractor (Count value, ReentrantLock mutex) {
        this.count = value;
        this.mutex = mutex;
    }

    public void run(){
        for(int i = 1; i<=1000;i++){
//            mutex.lock();
            synchronized (Count.class){
                count.setValue(count.getValue() - 1);
            }
//            mutex.unlock();
        }
    }
}
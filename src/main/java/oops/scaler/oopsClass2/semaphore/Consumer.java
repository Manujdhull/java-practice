package oops.scaler.oopsClass2.semaphore;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable {

    private Queue<Shirt> store;
    private String name;

    Semaphore semaConsumer;
    Semaphore semaProducer;

    public Consumer(Queue<Shirt> store, String name, Semaphore producer, Semaphore consumer) {
        this.store = store;
        this.name = name;
        this.semaProducer = producer;
        this.semaConsumer = consumer;
    }

    @Override
    public void run() {
        while(true){ // while bcz i want to run continuously
//            synchronized(Consumer.class){
//                if(store.size() > 0){
//                    System.out.println("Current Size :  " + store.size() + " , removing the shirt by consumer : " + name);
//                    store.remove();
//                }
//            }
//            ----------- method 2 for synchronization with semaphore
            try {
                semaConsumer.acquire(); // consumer enters and acquire the key so key-- available for others
                System.out.println("Current Size :  " + store.size() + " , removing the shirt by consumer : " + name);
                store.remove();
                semaProducer.release();// this can increase the key with key++ for the producer so producer should enter into the cs
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

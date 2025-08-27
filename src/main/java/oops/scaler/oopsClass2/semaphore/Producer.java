package oops.scaler.oopsClass2.semaphore;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable {
    private Queue<Shirt> store;
    private String name;

    Semaphore semaProducer;
    Semaphore semaConsumer;


    public Producer(Queue<Shirt> store, String name, Semaphore producer, Semaphore consumer) {
        this.store = store;
        this.name = name;
        this.semaProducer = producer;
        this.semaConsumer = consumer;
    }

    @Override
    public void run() {
        while(true){ // while bcz i want to run continuously
//            synchronized(Producer.class){
//                if(store.size() < 5){
//                    System.out.println("Current Size :  " + store.size() + " , adding the shirt by Producer : " + name);
//                    store.add(new Shirt());
//                }
//            }
//            ----------- method 2 for synchronization with semaphore
            try {
                semaProducer.acquire(); // producer enters and aquire the key so key-- available for others
                System.out.println("Current Size :  " + store.size() + " , adding the shirt by Producer : " + name);
                store.add(new Shirt());
                semaConsumer.release(); // this can increase the key with key++ for the consumer so consumer should enter into the cs
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

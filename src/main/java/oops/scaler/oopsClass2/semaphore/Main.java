package oops.scaler.oopsClass2.semaphore;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Queue<Shirt> store = new ConcurrentLinkedDeque<>();

        // at beginning the store is empty
        Semaphore semaProducer = new Semaphore(5);// at the starting we can send 5 producers to add 5 shirts
        // value pass in semaphore means only max these threads can be enter into context switching
        Semaphore semaConsumer = new Semaphore(0);  // at time of initial we cant send any number of consumers
        // bcz at the time of starting no shirt inside
        // if 1 producer can enter then 4 more producers can go and 1 Consumer can go at the same time.

        Producer p1 = new Producer(store, "p1", semaProducer, semaConsumer);
        Producer p2 = new Producer(store, "p2", semaProducer, semaConsumer);
        Producer p3 = new Producer(store, "p3", semaProducer, semaConsumer);
        Producer p4 = new Producer(store, "p4", semaProducer, semaConsumer);
        Producer p5 = new Producer(store, "p5", semaProducer, semaConsumer);

        Thread tp1 = new Thread(p1);
        Thread tp2 = new Thread(p2);
        Thread tp3 = new Thread(p3);
        Thread tp4 = new Thread(p4);
        Thread tp5 = new Thread(p5);

        Consumer c1 = new Consumer(store, "c1", semaProducer, semaConsumer);
        Consumer c2 = new Consumer(store, "c2", semaProducer, semaConsumer);
        Consumer c3 = new Consumer(store, "c3", semaProducer, semaConsumer);
        Consumer c4 = new Consumer(store, "c4", semaProducer, semaConsumer);
        Consumer c5 = new Consumer(store, "c5", semaProducer, semaConsumer);

        Thread tc1 = new Thread(c1);
        Thread tc2 = new Thread(c2);
        Thread tc3 = new Thread(c3);
        Thread tc4 = new Thread(c4);
        Thread tc5 = new Thread(c5);

        tp1.start();
        tp2.start();

        tc1.start();
        tc2.start();

        tp3.start();
        tp4.start();

        tc3.start();
        tc4.start();

        tp5.start();
        tc5.start();
    }
}

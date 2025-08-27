package oops.scaler.oopsClass2.concurrency;

import java.sql.SQLOutput;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("Thread name is: " + Thread.currentThread().getName());
        System.out.println("Manuj Hello");

//        HelloWorldPrinter hwp = new HelloWorldPrinter();
//        Thread t = new Thread(hwp);
//        Thread t1 = new Thread(hwp);
//        t.start();
//        t1.start();
//        Executor executor = Executors.newFixedThreadPool(10);
//        for(int i=0;i<100;i++){
//            NumberPrinter printer = new NumberPrinter(i);
//            executor.execute(printer);
//        }

//        MRPCalculator mrpc = new MRPCalculator(10);
//        DiscountCalculator disc = new DiscountCalculator(10);
//
//        ExecutorService executor = Executors.newFixedThreadPool(2);
//        Future<Integer> mrp =  executor.submit(mrpc);
//
//        Future<Double> discount = executor.submit(disc);
//
//        double finalPrice = mrp.get() - (mrp.get() * discount.get()/100);
//        System.out.println("Final Price is: " + finalPrice);



    }
}

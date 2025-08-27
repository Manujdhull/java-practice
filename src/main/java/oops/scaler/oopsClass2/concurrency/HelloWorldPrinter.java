package oops.scaler.oopsClass2.concurrency;

public class HelloWorldPrinter implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello World Manuj" + Thread.currentThread().getName());
//        for(int i=0;i<10;i++){}

    }
}

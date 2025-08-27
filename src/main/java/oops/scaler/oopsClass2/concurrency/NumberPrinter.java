package oops.scaler.oopsClass2.concurrency;

public class NumberPrinter implements Runnable {

    private int x;

    public NumberPrinter(int number){
        x = number;
    }

    @Override
    public void run() {
        System.out.println("The Number is " + x + "printed by thread" + Thread.currentThread().getName());
    }
}

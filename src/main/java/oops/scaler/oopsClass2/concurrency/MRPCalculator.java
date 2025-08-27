package oops.scaler.oopsClass2.concurrency;

import java.util.concurrent.Callable;

public class MRPCalculator implements Callable<Integer> {
    private int productId;

    public MRPCalculator(int id) {
        this.productId = id;
    }

    @Override
    public Integer call() throws Exception{
        System.out.println("MRP of Product ID is: " + productId
                + ", found with the Thread is "
                + Thread.currentThread().getName());
        return 100;
    }
}

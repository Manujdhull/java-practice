package oops.scaler.oopsClass2.concurrency;

import java.util.concurrent.Callable;

public class DiscountCalculator implements Callable<Double> {

    private double productId;

    public DiscountCalculator(double pId) {
        this.productId = pId;
    }

    @Override
    public Double call() {
        System.out.println("Discount Calculator Started" + productId
                + "and there thread is "
                + Thread.currentThread().getName());
        return 20.00;
    }
}

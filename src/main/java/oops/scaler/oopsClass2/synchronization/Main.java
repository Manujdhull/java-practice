package oops.scaler.oopsClass2.synchronization;

import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

//        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Count c = new Count(0);
        Subtractor subCount = new Subtractor(c);
        Adder addCount = new Adder(c);

        Thread adderThread = new Thread(addCount);
        Thread subtractorThread = new Thread(subCount);

        adderThread.start();
        subtractorThread.start();

//        .join() kills the thread basically where we apply .join(); ----OR----
//        makes your current thread wait util the thread at which join is called isn't completed and killed
        // this is blocking call for main thread
        adderThread.join();
//        System.out.println(c.getValue());
        subtractorThread.join();


        System.out.println("value of count is :" + c.getValue());
    }
}

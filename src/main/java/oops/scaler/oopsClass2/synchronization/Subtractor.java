package oops.scaler.oopsClass2.synchronization;

public class Subtractor implements Runnable {
    private Count count;

    public Subtractor(Count value){
        this.count = value;
    }

    public void run(){
        for(int i = 1; i<=1000;i++){
            count.setValue(count.getValue() - 1);
        }
    }
}

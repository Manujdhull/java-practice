package oops.scaler.oopsClass2.synchronization;

public class Count {
    private int count;
    public Count(int count) {
        this.count = count;
    }

    public int getValue(){
        return count;
    }

    public void setValue(int value){
        this.count = value;
    }
}

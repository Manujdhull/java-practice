package oops.scaler.oopsClass2.mutex;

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

    public static boolean okay(){
        System.out.println("okay");
        return true;
    }
}

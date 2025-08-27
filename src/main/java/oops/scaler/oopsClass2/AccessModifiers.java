package oops.scaler.oopsClass2;

public class AccessModifiers {
    public static void main(String[] args){
        Students myStudent = new Students("manu", 12, 1);

        System.out.println(myStudent.name);
        System.out.println(myStudent.rank);
        System.out.println(myStudent.rollNo);

        System.out.println("----------------");
        myStudent.display();

    }
}

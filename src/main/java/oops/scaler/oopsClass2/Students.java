package oops.scaler.oopsClass2;

public class Students {
    public static void main(String[] args){}
    public String name;
    public int rollNo;
    public int rank;

    public Students(String sName, int sRollNo, int sRank){
        name = sName;
        rollNo = sRollNo;
        rank = sRank;
    }

    public void display(){
        System.out.println("Student Details :-----> ");
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Rank : " + rank);
    }
}
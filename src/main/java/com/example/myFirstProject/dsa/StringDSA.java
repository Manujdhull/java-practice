package com.example.myFirstProject.dsa;

public class StringDSA {
    public static void main(String[] args){
        String name = "Man2u67j12Dhu!@#ll";
        String palindrome = "adda";
//        int value = 0;

//        for(int i=0;i<name.length();i++){
//            value = (int)name.charAt(i);
//            if(!(value >= 'A' && value <= 'Z' || value >= 'a' && value <= 'z' || value >= '1' && value <= '9')){
//                System.out.println(name.charAt(i));
//            }
//        }
//        String data = "";
////        StringBuilder data =new StringBuilder();
//        int len =  name.length()-1;
//        while(len >=0){
////            String dd = name.charAt(len);
//            data = data + name.charAt(len);
//            len--;
//        }
//        System.out.println(data);

        // check like this 1-----
//        int i=0;
//        int y = name.length() - 1;
//        while(i<y){
//            if(name.charAt(i) != name.charAt(y)){
//                System.out.println("not a palindrome");
//                break;
//            }
//            i++;
//            y--;
//        }

        //2--- also create a new string from the last and check with the function equals
        //3--- also create a variable boolean of a char is not equal we create boolean as false in last check bool is true then palindrome other wise it is not a palindrome and by default we make this as a true;


        // option 1
        if(name.length() <= 8){
            System.out.println("low password");
        }
        else{
            boolean typeOfPass = false;
            for(int i=0;i<name.length();i++){
                if(!(name.charAt(i)>='a'&&name.charAt(i)<='z'
                        || name.charAt(i)>='A'&&name.charAt(i)<='Z'
                        || name.charAt(i)>='0'&&name.charAt(i)<='9')){
                    typeOfPass = true;
                    break;
                }
            }
            System.out.println(typeOfPass ? "strong pass" : "moderate password");
        }
        //option2 -- create 3 variable ch, di, sp if digit comes di++, same as special and alphabet
    }
}

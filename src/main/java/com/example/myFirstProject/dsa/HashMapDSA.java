package com.example.myFirstProject.dsa;

import java.util.HashMap;

public class HashMapDSA {
    public static void main(String[] args) {
//        HashMap<Integer, Character> hm = new HashMap<Integer, Character>();

//        hm.put(1,'a');
//        hm.put(2,'b');
//        hm.put(3, 'd');
//
//        System.out.println(hm);
//
//        for(Integer key: hm.keySet()){
//            System.out.println(key + " : " + hm.get(key));
            // result of upper is down
//1 : a
//2 : b
//3 : d
//        }

        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();

        int[] arr = {1,2,3,4,5,5,5,53,3,3,2,1,1,1,1,1,1,1,1,1,1,1,2,2,2,2};
        for(int i=0;i<arr.length;i++){
            if(hm.containsKey(arr[i])){
                hm.put(arr[i], (hm.get(arr[i]) + 1));
            }
            else{
                hm.put(arr[i],1);
            }
        }
        for(Integer key: hm.keySet()){
            System.out.println(key + " : " + hm.get(key));
        }
    }
}

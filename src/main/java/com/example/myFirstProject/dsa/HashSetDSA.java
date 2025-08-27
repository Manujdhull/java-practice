package com.example.myFirstProject.dsa;

import java.util.HashSet;
import java.util.concurrent.ExecutionException;

public class HashSetDSA {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        HashSet<Integer> hs = new HashSet<Integer>();

        hs.add(1);
        hs.add(-1);
        hs.add(0);
        hs.add(100);
        hs.add(-81);
        System.out.println(hs.size());
        hs.remove(100);
        for(Integer ele: hs){
            System.out.println(ele);
        }
    }
}

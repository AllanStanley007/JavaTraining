package com.qatest;

import java.util.ArrayList;

public class Arraylistss
{
    static void main(String[] args) {
        ArrayList<Integer> arraylist = new ArrayList<>();
        arraylist.add(13);
        arraylist.add(28);
        arraylist.add(16);
        arraylist.add(12);
        arraylist.add(30);
        arraylist.get(1);
        arraylist.set(1, 25) ;
        System.out.println(arraylist.size());
        //arraylist.remove(1);
        System.out.println(arraylist);
    }
}


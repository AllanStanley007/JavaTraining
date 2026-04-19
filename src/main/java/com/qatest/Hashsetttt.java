package com.qatest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Hashsetttt
{
    static void main(String[] args)

    {
        List<String> harriett = new ArrayList<String>();
        harriett.add("I");
        harriett.add("Love");
        harriett.add("You");
        harriett.add("Love");
        harriett.add("You");
        HashMap<String,String> harriet = new HashMap<>();
        harriet.put("love","Pure");
        harriet.put("God","Our Priority");
        HashSet<String> allan = new HashSet<String>();
        allan.addAll(harriett);
        for(String r:allan)
        {
            System.out.println(r);
        }

        if (allan.contains("Love"))
        {
            System.out.println("We will get reunited");
        }
        else
        {
            System.out.println("Allan forever love Harriet and that is true, Only God knows it");
        }

    }
}

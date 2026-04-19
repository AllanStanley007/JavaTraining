package com.qatest;

import com.sun.jdi.Value;

import java.util.Scanner;

public class methodparameter
{
     static int addition(int a, int b)
    {
        System.out.println("The addition of 2 numbers =" +(a+b));
        int value = a+b;
        return value;
    }
    static void main()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter two numbers");
        int one = scan.nextInt();
        int two = scan.nextInt();
        //addition(one,two);
        int result = addition(one,two);
        result = result+5;
        System.out.println("Increment 5 to the added numbers = " + result);
       /* methodparameter m1 = new methodparameter();
        m1.addition(one,two);*/
    }
}

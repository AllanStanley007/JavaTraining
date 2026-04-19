package com.qatest;

public class Hundai
{
    static void main(String[] args)
    {
        Car H = new Car();
        H.Brand = "Hundai";
        H.Amount = 1000000;
        H.Name ="I20";
        H.Weight = 1780;
        H.Display();
        displaylogo(13);
        displaylogo('H');
    }
    public static void displaylogo(char a)
    {
        System.out.println("The Logo is :"+ a);
    }

    public static void displaylogo(int a)
    {
        System.out.println("THe Logo is = "+ a);
    }
}


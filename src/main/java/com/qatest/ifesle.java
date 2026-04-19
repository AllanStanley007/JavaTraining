package com.qatest;
import java.util.Scanner;
public class ifesle
{
    static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number");
        int a = scan.nextInt();
        if(a>=5)
        {
            System.out.println("You won");
        }
        else
        {
            System.out.println("You Lost");
        }
    }
}

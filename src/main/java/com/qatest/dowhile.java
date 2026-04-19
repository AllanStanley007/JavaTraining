package com.qatest;

import java.util.Scanner;

public class dowhile
{
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number you like");
        int a = scan.nextInt();
        do
        {
         a = a+1;
            System.out.println(a);
        }
        while (a<10);
        System.out.println("The Final Answer =" + a);
        /*{
            if(a>10)
            {
                System.out.println("The number is already bigger than 10");
            }
            else
            {
                System.out.println("Your number is now greate "+ a);
            }
        }*/
    }
}

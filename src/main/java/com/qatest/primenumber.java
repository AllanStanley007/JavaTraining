package com.qatest;

import java.util.Scanner;

public class primenumber
{
    static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        //System.out.println("Enter the number you want to check whether its prime or not");
       // int a = scan.nextInt();
        //ifcase
      /*  if(a%2!=0)
        {
            System.out.println("It's prime");
        }
        else
        {
            System.out.println("Not a prime");
        }
*/
        //forloop
        for(int i=1;i<=10;i++)
        {
            if (i%2!=0)
            {
                System.out.println(i);
            }
        }
    }
}

package com.qatest;

import java.util.Scanner;

public class whileloop {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number which is greater than 50");
        boolean a = scan.nextBoolean();
        {
            while (a == scan.nextBoolean())
            {
                if(a == true)
                {
                    System.out.println("Play list repeats");
                }
                else
                {
                    System.out.println("Next Song");
                }

            }
        }
    }
}

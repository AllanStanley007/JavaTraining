package com.qatest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class file
{
    static void main(String[] args)
    {
        {
            try
            {
                FileInputStream f1 = new FileInputStream("C:/Users/messi/Downloads/SampleTest.txt");
                int a = f1.read();
                System.out.println((char)(a));
            }
            catch (FileNotFoundException e)
            {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }


}


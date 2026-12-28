/*
 * File Name        : CustomAgeInvalidException.java
 * Description      : Demonstrates defining and throwing a custom checked exception (AgeInvalid extends Exception).
 * Author           : Aditya Salunkhe
 * Input            : Age as an integer from standard input
 * Output           : Caught exception notice if age < 18, otherwise welcome message.
 * Algorithm        : Throw new AgeInvalid(...) when age < 18 and catch it in try-catch.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;

class AgeInvalid extends Exception
{
    public AgeInvalid(String str)
    {
        super(str);
    }
}

public class CustomAgeInvalidException 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int age=0;

        System.out.println("Enter Your Age");
        age=sobj.nextInt();

        try
        {
            if(age<18)
            {
                throw new AgeInvalid("You are under age");
            }
            else
            {
                System.out.println("Welcome to ----hub");
            }
        }
        catch(AgeInvalid aobj)
        {
            System.out.println("Exception occured due to age");
        }
    }
}

/*
 * File Name        : UnhandledArithmeticException.java
 * Description      : Demonstrates an unhandled ArithmeticException when dividing by zero.
 * Author           : Aditya Salunkhe
 * Input            : Two integers from standard input (enter 0 as second number to trigger exception)
 * Output           : Quotient, or ArithmeticException stack trace when divisor is 0.
 * Algorithm        : Read two integers and execute no1 / no2 without try-catch.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;
public class UnhandledArithmeticException 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int ans=0,no1=0,no2=0;

        System.out.println("enter first number");
        no1=sobj.nextInt();

        System.out.println("enter second number");
        no2=sobj.nextInt();
        
        ans=no1/no2;     //exception prone code

        System.out.println("Division is:"+ans);
    }
}

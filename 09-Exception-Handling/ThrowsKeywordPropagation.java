/*
 * File Name        : ThrowsKeywordPropagation.java
 * Description      : Demonstrates declaring 'throws ArithmeticException' in a helper method signature.
 * Author           : Aditya Salunkhe
 * Input            : Two integers from standard input
 * Output           : Division result or ArithmeticException propagated to caller.
 * Algorithm        : Declare throws ArithmeticException on Demo.division() and call from main().
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;

class Demo
{
    public static int division(int no1,int no2) throws ArithmeticException
    {
        return no1/no2;
    }
}

public class ThrowsKeywordPropagation 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int ans=0,no1=0,no2=0;

        System.out.println("enter first number");
        no1=sobj.nextInt();

        System.out.println("enter second number");
        no2=sobj.nextInt();
        
        ans=Demo.division(no1, no2);    //exception prone code

        System.out.println("Division is:"+ans);
    }
}

/*
 * File Name        : MethodExceptionPropagation.java
 * Description      : Demonstrates unchecked ArithmeticException propagation from a helper method to main().
 * Author           : Aditya Salunkhe
 * Input            : Two integers from standard input
 * Output           : Division result or runtime exception propagated from Demo.division().
 * Algorithm        : Call static Demo.division(no1, no2) without try-catch.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;

class Demo
{
    public static int division(int no1,int no2)
    {
        return no1/no2;
    }
}

public class MethodExceptionPropagation 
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

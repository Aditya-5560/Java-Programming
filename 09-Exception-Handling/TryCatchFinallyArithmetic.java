/*
 * File Name        : TryCatchFinallyArithmetic.java
 * Description      : Demonstrates handling ArithmeticException with try, catch, and finally blocks.
 * Author           : Aditya Salunkhe
 * Input            : Two integers from standard input
 * Output           : Exception details (if divisor is 0), finally message, and Division result.
 * Algorithm        : Wrap division in try, catch ArithmeticException, and always execute finally block.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;
public class TryCatchFinallyArithmetic 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int ans=0,no1=0,no2=0;

        try{
            System.out.println("enter first number");
            no1=sobj.nextInt();

            System.out.println("enter second number");
            no2=sobj.nextInt();
            
            ans=no1/no2;     //exception prone code
        }
        catch(ArithmeticException aobj)
        {
            System.out.println("Exception Occured"+aobj);
        }
        finally
        {
            System.out.println("inside finally block");
        }

        System.out.println("Division is:"+ans);
    }
}

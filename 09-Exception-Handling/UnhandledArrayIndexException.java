/*
 * File Name        : UnhandledArrayIndexException.java
 * Description      : Demonstrates an unhandled ArrayIndexOutOfBoundsException on invalid array index access.
 * Author           : Aditya Salunkhe
 * Input            : Array index integer from standard input
 * Output           : Array element or ArrayIndexOutOfBoundsException if index >= 5 or < 0.
 * Algorithm        : Direct array lookup Arr[index] without exception handling.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;
public class UnhandledArrayIndexException 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int Arr[]={11,21,51,101,111};
        int index=0;

        System.out.println("Enter the index");
        index=sobj.nextInt();

        System.out.println("Element is"+Arr[index]);

        System.out.println("end of main");
    }
}

/*
 * File Name        : TryCatchArrayIndexOutOfBounds.java
 * Description      : Demonstrates catching ArrayIndexOutOfBoundsException during user-indexed array lookup.
 * Author           : Aditya Salunkhe
 * Input            : Array index integer from standard input
 * Output           : Element at index or caught exception message followed by end of main.
 * Algorithm        : Guard Arr[index] inside try-catch(ArrayIndexOutOfBoundsException).
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;
public class TryCatchArrayIndexOutOfBounds 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int Arr[]={11,21,51,101,111};
        int index=0;

        try
        {
            System.out.println("Enter the index");
            index=sobj.nextInt();

            System.out.println("Element is"+Arr[index]);
        }
        catch(ArrayIndexOutOfBoundsException aiobj)
        {
            System.out.println("Exception occured: "+aiobj);
        }

        System.out.println("end of main");
    }
}

/*
 * File Name        : ThreadByImplementingRunnable.java
 * Description      : Demonstrates creating and starting threads by passing a Runnable implementation to Thread.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : "inside main thread" and concurrent "Thread is running" outputs.
 * Algorithm        : Implement Runnable in Demo and wrap instances in new Thread(new Demo()).
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo implements Runnable
{
    public void run()
    {
        System.out.println("Thread is running");
    }
}
public class ThreadByImplementingRunnable 
{
    public static void main(String[] args)
    {
        System.out.println("inside main thread");

        Thread dobj1=new Thread(new Demo());
        Thread dobj2=new Thread(new Demo());
    
        dobj1.start();      
        dobj2.start();      
    }
}

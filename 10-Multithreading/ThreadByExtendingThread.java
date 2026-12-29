/*
 * File Name        : ThreadByExtendingThread.java
 * Description      : Demonstrates creating and starting multiple threads by extending java.lang.Thread.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : "inside main thread" and concurrent "Thread is running" outputs.
 * Algorithm        : Subclass Thread, override run(), and call start() on two instances.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo extends Thread{
    public void run()
    {
        System.out.println("Thread is running");
    }
}
public class ThreadByExtendingThread {
    public static void main(String[] args)
    {
        System.out.println("inside main thread");

        Demo dobj1=new Demo();
        Demo dobj2=new Demo();

        dobj1.start();
        dobj2.start();
    }
}

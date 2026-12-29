/*
 * File Name        : ThreadJoinSynchronization.java
 * Description      : Demonstrates synchronizing main thread completion after worker threads using join().
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Worker outputs guaranteed before 'End of main Thread'.
 * Algorithm        : Call dobj1.join() and dobj2.join() before printing final message.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo extends Thread{
    public void run()
    {
        System.out.println("Thread is running");
    }
}
public class ThreadJoinSynchronization {
    public static void main(String[] args) throws Exception
    {
        System.out.println("inside main thread");

        Demo dobj1=new Demo();
        Demo dobj2=new Demo();

        dobj1.start();
        dobj2.start();

        dobj1.join();
        dobj2.join();

        System.out.println("End of main Thread"); 
    }
}

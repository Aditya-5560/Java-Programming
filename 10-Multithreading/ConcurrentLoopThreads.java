/*
 * File Name        : ConcurrentLoopThreads.java
 * Description      : Demonstrates interleaved concurrent loop execution (1 to 10) across two named threads.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Interleaved First_Thread and Second_Thread iterations 1..10.
 * Algorithm        : Run 1..10 loop inside run() across two named threads joined by main.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo extends Thread{
    public void run()
    {
        int i=0;
        for(i=1;i<=10;i++)
        {
            System.out.println("Thread is running..."+Thread.currentThread().getName()+""+i);
        }
    }
}
public class ConcurrentLoopThreads 
{
    public static void main(String[] args) throws Exception
    {
        System.out.println("inside main thread");

        Demo dobj1=new Demo();
        Demo dobj2=new Demo();

        dobj1.setName("First_Thread");
        dobj2.setName("Second_Thread");

        dobj1.start();
        dobj2.start();

        dobj1.join();
        dobj2.join();

        System.out.println("End of main Thread"); 
    }
}

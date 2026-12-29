/*
 * File Name        : ThreadSleepExecution.java
 * Description      : Demonstrates timed thread execution using Thread.sleep(1000) inside a loop.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Interleaved First_Thread and Second_Thread iterations paused 1 second each.
 * Algorithm        : Call Thread.sleep(1000) inside try-catch on each loop iteration.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo extends Thread{
    public void run()
    {
        try
        {
            int i=0;
            for(i=1;i<=10;i++)
            {
                System.out.println("Thread is running..."+Thread.currentThread().getName()+""+i);
                Thread.sleep(1000);
            }
        }
        catch(Exception eobj)
        {
        }
    }
}
public class ThreadSleepExecution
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

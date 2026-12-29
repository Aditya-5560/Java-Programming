/*
 * File Name        : RunnableMissingStartError.java
 * Description      : Educational negative example showing that Runnable implementations do not have a start() method directly.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Compile-time error (cannot find symbol method start() on Demo).
 * Algorithm        : Implement Runnable in Demo and attempt calling dobj1.start() directly.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 * Assumptions      : Intentionally fails compilation; see ThreadByImplementingRunnable.java for correct usage.
 */

class Demo implements Runnable
{
    public void run()
    {
        System.out.println("Thread is running");
    }
}
public class RunnableMissingStartError {
    public static void main(String[] args)
    {
        System.out.println("inside main thread");

        Demo dobj1=new Demo();
        Demo dobj2=new Demo();

        dobj1.start();      //error
        dobj2.start();      //error
    }
}

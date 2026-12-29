/*
 * File Name        : MainThreadExitBeforeChild.java
 * Description      : Demonstrates asynchronous thread scheduling where main may print its end message before child threads finish.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Interleaved main and child thread messages.
 * Algorithm        : Start two threads without join() and immediately print end of main.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo extends Thread{
    public void run()
    {
        System.out.println("Thread is running");
    }
}
public class MainThreadExitBeforeChild {
    public static void main(String[] args)
    {
        System.out.println("inside main thread");

        Demo dobj1=new Demo();
        Demo dobj2=new Demo();

        dobj1.start();
        dobj2.start();

        System.out.println("End of main Thread"); //issue
    }
}

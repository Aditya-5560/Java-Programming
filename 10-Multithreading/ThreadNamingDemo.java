/*
 * File Name        : ThreadNamingDemo.java
 * Description      : Demonstrates assigning custom thread names via setName() and reading Thread.currentThread().getName().
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Worker messages displaying First_Thread and Second_Thread before main ends.
 * Algorithm        : Set names on two Thread objects, start them, and synchronize with join().
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo extends Thread{
    public void run()
    {
        System.out.println("Thread is running..."+Thread.currentThread().getName());
    }
}
public class ThreadNamingDemo 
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

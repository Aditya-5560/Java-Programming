/*
 * File Name        : MainThreadProperties.java
 * Description      : Inspects properties of the current main thread: name, ID, alive status, and priority.
 * Author           : Aditya Salunkhe
 * Input            : None
 * Output           : Thread name, TID, alive state (true), and priority (5).
 * Algorithm        : Obtain Thread.currentThread() and print thread metadata.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

public class MainThreadProperties {
    public static void main(String[] args) {
        
        System.out.println("inside main");

        Thread t = Thread.currentThread();

        System.out.println("Current thread Name is : "+t.getName());

        System.out.println("Current Thread is TID is:"+t.getId());

        System.out.println("Thread is alive or not:"+t.isAlive());

        System.out.println("Thread Priority is :"+t.getPriority());
    }
}

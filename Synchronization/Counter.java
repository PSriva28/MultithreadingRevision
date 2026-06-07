package Synchronization;
//Writing a program to count the counter and get the final value
public class Counter{
    private int count;

    //method to increment the counter
    public synchronized void inc(){
        count++;
    }

    //method to get the value of the counter
    public synchronized int getCount(){
        return count;
    }
}


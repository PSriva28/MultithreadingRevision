package Synchronization;

public class Test {
    public static void main(String[] args) {
        
        //creating an object for the Counter class
        Counter obj = new Counter();

        //creating two threads and passing the object reference to the thread
        Thread t1 = new Thread(() -> {
            for(int i =0;i<10000;i++){
                obj.inc();
            }
        });

        Thread t2 = new Thread(() ->{
            for(int i=0;i<10000;i++){
                obj.inc();
            }
        });

        //starting the threads
        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();

        } catch(InterruptedException e){
            e.printStackTrace();
        }
            System.out.println("Final count: " + obj.getCount());
    }   
}

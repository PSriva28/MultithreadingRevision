// package creating first thread;

public class World extends Thread {
    @Override
    public void run(){
         for(int i = 0; i< 100000; i++){
            // System.out.println("World");
            System.out.println(Thread.currentThread().getName());
        }
        System.out.println("End2");
    }
}

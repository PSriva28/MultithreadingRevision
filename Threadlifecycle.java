public class Threadlifecycle extends Thread{

    @Override

    public void run(){
        System.out.println("RUNNING");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public static void main(String args[]) throws InterruptedException{
        Threadlifecycle t1 = new Threadlifecycle();
        System.out.println(t1.getState()); // NEW
        t1.start();
        System.out.println(t1.getState()); //RUNNABLE
        System.out.println(Thread.currentThread().getState()); // main thread hai jo upr vale thread ko continue kr raha hai, //RUNNABLE
        Thread.sleep(100);
        System.out.println(t1.getState());
        t1.join(); // yaha join kya karega? main method wait krega jab t1 ka kaam khtm ho jayega tab main method apna kaam chalu karega
        System.out.println(t1.getState());// after 5 ms - TERMINATED will be printed which is state of t1.
    }
}

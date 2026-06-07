public class ThreadMethods extends Thread{

    @Override
    public void run(){ //2- run method tells the thread to what task you have to perform. 
        try {
            Thread.sleep(10000); //3- sleep method 
            System.out.println("Hi");
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
    public static void main(String[] args) throws InterruptedException {
        ThreadMethods t1 = new ThreadMethods();
        t1.start(); //1- will start executing the thread. 
        t1.join();
        System.out.println("After Hi will be printed that is after 10000 secods, then this line will be pr");

    }   
}

// 3- sleep method makes the thread stop for a specified period of time, and then after the time is over it will perform the task.
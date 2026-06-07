//Second Category of thread methods include getting info about thread-
// setName 
// getName 
// currentThread 
// getId / threadId
// IsAlive


class GettingThreadInfo2 extends Thread
{
    @Override
    public void run(){
        for(int i = 0;i <5;i++){
            System.out.println("Hi");
        }

    }
    public static void main(String[] args) {
        Thread t1 = new Thread();
        System.out.println("Getting Original Name - "+ t1.getName());
        t1.setName("IstThread"); //--changing the name of thread
        // t1.getName();
        System.out.println("Getting New Name - "+ t1.getName());
        
        System.out.println("Current Thread Info - "+Thread.currentThread().getName());

        //*****Checking if the current thread is alive or not. terminated or not */
        System.out.println(t1.isAlive());
        t1.start();
        System.out.println(t1.isAlive());

        System.out.println(Thread.currentThread().threadId());

    }
}
// package creating first thread;

public class hello {
    public static void main(String[] args) {
        World obj = new World();
        obj.start();

        for(int i = 0; i< 100000; i++){
            // System.out.println("Hello");
            System.out.println(Thread.currentThread().getName());
        }
        System.out.println("End1");
    }
}

package creatingfirstthreadusingimplements;

public class hello {
    public static void main(String[] args) {

        world obj = new world();
        Thread t1 = new Thread(obj);
        t1.start();
        
        for(int i =0;i<10000;i++){
            System.out.println("Hello");
        }
    }
}

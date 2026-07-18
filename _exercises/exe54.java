package _exercises;


class A extends Thread{
    public void run(){
        for(int i=0;i<50;i++){
            System.out.println("Jeeva...");
            try {
                Thread.sleep(10);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class B extends Thread{
    public void run(){
        for(int i=0;i<50;i++){
            System.out.println("Jeni...");
            try {
                Thread.sleep(10);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class exe54 {
    public static void main(String[] args) {
        A a1 = new A();
        B b1 = new B();

        a1.start();
        b1.start();
    }
    
}

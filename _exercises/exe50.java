package _exercises;
interface a{
    void disp();
}

public class exe50 {
    public static void main(String[] args) {
        a obj = () -> System.out.println("Jeeva");
        obj.disp();
    }
    
}

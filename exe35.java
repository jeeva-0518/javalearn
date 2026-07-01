
import java.util.Random;

public class exe35 {
    public static void main(String[] args) {
        Random rand = new Random();
        int newNumber = 0;
        while(newNumber != 5){
            newNumber = rand.nextInt(10);
            System.out.println(newNumber);
        }
    }
}

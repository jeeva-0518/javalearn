
import java.util.Scanner;

public class exe32 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int[] scores = new int[a];
        
        for(int i=0; i<a; i=i+1){
            scores[i] = scan.nextInt();
        }
        int middle = a/2;
        System.out.println(scores[middle]);
    

        
        
    }
    
}

import java.util.Scanner;

public class exe29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] marks = new int[5];
        for(int i=0; i<5; i=i+1){
            marks[i] = scanner.nextInt();
          
        }
        for(int i=0; i<5; i=i+1){
            System.out.println(marks[i]);
        }
        
    }
}

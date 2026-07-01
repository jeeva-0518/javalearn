import java.util.Scanner;

public class exe30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] marks = new int[10];
        for(int i=0; i<10; i=i+1){
            marks[i] = scanner.nextInt();
          
        }
        for(int i=0; i<10; i=i+1){
            System.out.println(marks[i]);
        }
    }
}

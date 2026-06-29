import java.util.Scanner;

public class exe25 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your number1:");
        int a= scan.nextInt();
        System.out.println("enter your number2:");
        int b= scan.nextInt();

        for(int i=a;i<=b;i=i+1){
            System.out.println(i);
        }
        
    }
    
}

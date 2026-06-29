import java.util.Scanner;

public class exe18 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int mark1 = scan.nextInt();
        int mark2 = scan.nextInt();
        int mark3 = scan.nextInt();
        int mark4 = scan.nextInt();
        int mark5 = scan.nextInt();
        System.out.println("Total marks is " + (mark1 + mark2 + mark3 + mark4 + mark5));
        System.out.println("Average marks is " + (mark1 + mark2 + mark3 + mark4 + mark5) / 5);
        if ((mark1 + mark2 + mark3 + mark4 + mark5) / 5 < 50) {
            System.out.println("need to improve");
        }
        else{
            System.out.println("you are good to go");
        }
    }
    
}

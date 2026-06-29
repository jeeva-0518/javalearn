import java.util.Scanner;

public class exe22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        int result=(a>b)?a:b;
        System.out.println(result);
    }
}

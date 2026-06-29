import java.util.Scanner;

public class exe20 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your salary:");
        int salary= scan.nextInt();
        System.out.println("enter your age:");
        int age= scan.nextInt();
        if(salary>=20000||age>=25){
            System.out.println("you are eligible for loan");
            System.out.println("enter your loan amount:");
            int loan= scan.nextInt();
            if(loan<50000){
                System.out.println("loan available");
            }
            else{
                System.out.println("loan not available");
            }
        }
        else{
            System.out.println("you are not eligible for loan");
        }
    }
    
}
 
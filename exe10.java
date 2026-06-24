import java.util.Scanner;

public class exe10 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int Income=scan.nextInt();
        
        if(Income>7000){
            System.out.println("scholarship is avilable");
        }
        else{
            System.out.println("scholarship is not avilable");
        }
    }
}
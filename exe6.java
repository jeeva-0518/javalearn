import java.util.Scanner;

class exe6 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String name=scan.nextLine();
        double score=scan.nextDouble();
        scan.nextLine(); // Consume the newline character after reading the double
        String department=scan.nextLine();
        System.out.println("my name is "+name);
        System.out.println("my score is "+score/10 +"/10");
        System.out.print("my department is "+department);
       
    }
}

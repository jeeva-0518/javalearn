package _exercises;
import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
class AgeValidator {
   void checkage(int age)throws InvalidAgeException {
    try{

    if (age<0 || age>150) {
        throw new InvalidAgeException("Age is invalid");
    }else {
        System.out.println("Age is valid");
    }
}
    catch (Exception e) {
        System.out.println(e);
    }
   }
}

public class exe52 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int age = scan.nextInt();
        AgeValidator validator = new AgeValidator();
        try {
            validator.checkage(age);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
       
    }
    
}

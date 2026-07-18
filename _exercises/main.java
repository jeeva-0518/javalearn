package _exercises;
class person{
    public String name;
    protected int age;
    private String socialSecurityNumber;
    String address;

    public person(String name, int age, String socialSecurityNumber, String address) {
        this.name = name;
        this.age = age;
        this.socialSecurityNumber = socialSecurityNumber;
        this.address = address;
    }
}

class employee extends person{

    public employee(String name, int age, String socialSecurityNumber, String address) {
        super(name, age, socialSecurityNumber, address);
    }
    

}
public class main {
    public static void main(String[] args) {
        employee e1= new employee("John Doe", 30, "987-65-4321", "456 Oak Ave");
        System.out.println("Name: " + e1.name);
        System.out.println("Age: " + e1.age);
        
        System.out.println("Address: " + e1.address);
    }
    
}

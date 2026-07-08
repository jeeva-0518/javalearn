class Animal{

    Animal(String name){
        System.out.println(name);
    }
}


class Dog extends Animal{
    Dog()
    {
        super("lion");
        System.out.println("dog");
    }
}
public class exe47 {
    public static void main(String[] args) {
        Dog obj = new Dog();
    }
    
}

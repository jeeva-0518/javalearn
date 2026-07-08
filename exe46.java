class animal{
    String name;
    int age;
    void  makesound(){
        System.out.println("Animal makes sound");
    }
}
class dog extends animal{
    String breed;

    void makesound(){
        
        System.out.println("Dog barks");
    }
    void fetch(){
        System.out.println("Dog fetches");
    }

}
class cat extends animal{
    String color;
    void makesound(){
        System.out.println("Cat meows");
    }
    void scratch(){
        System.out.println("Cat scratches");
    }
}

public class exe46 {
    public static void main(String[] args) {
        dog obj = new dog();
        obj.makesound();
        obj.fetch();
        obj.name = "Buddy";
        obj.age = 3;

        
        cat obj2 = new cat();
        obj2.color = "Black";
        obj2.makesound();
        obj2.scratch();
        obj2.name = "Whiskers";
        obj2.age = 2;
    }
}

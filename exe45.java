class animal{
    void eat(){
        System.out.println("eating");
    }
}

class lion extends animal{
    void roar(){
        System.out.println("roar");
    }
}
class tiger extends lion{
    void roar(){
        System.out.println("roar");
    }
}
class cat extends animal{
    void meow(){
        System.out.println("meow");
    }
}

public class exe45 {
    public static void main(String[] args) {
        tiger obj = new tiger();
        obj.roar();
        cat obj2 = new cat();
        obj2.meow();
        obj2.eat();
    }
}

package _exercises;
class cv{
    final float PI = 3.14f;
}
class vc extends cv{
    void display(){
        System.out.println(3.77f);
    }
}

public class exe48 {
    public static void main(String[] args) {
        vc obj = new vc();
        obj.display();
    }
}
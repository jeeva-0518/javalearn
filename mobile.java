public class mobile {
String name="";
String model="";
int ram=0;
int price=0;

public static void main(String[] args) {
    mobile m1 = new mobile();
    m1.name="Samsung";
    m1.model="A12";
    m1.ram=4;
    m1.price=15000;
    
    System.out.println("Mobile name is "+m1.name);
    mobile m2 = new mobile();
    m2.name="Iphone";
    m2.model="14 pro max";
    m2.ram=6;
    m2.price=150000;
    System.out.println("Mobile model is "+m2.model);
    System.out.println("Mobile ram is "+m2.ram);
    System.out.println("Mobile price is "+m2.price);
}
}

public class store {
    void  getsoap(int money) {
        System.out.println(money);
        System.out.println("Soap is given");

    }
    void chocolate(int money1) {
        System.out.println(money1);
        System.out.println("Chocolate is given");
    }
    void getmilk(int money2) {
        System.out.println(money2);
        System.out.println("Milk is given");
    }
    public static void main(String[] args) {
        store obj = new store();
        obj.getsoap(20);
        obj.chocolate(30);
        obj.getmilk(40);
    }
}

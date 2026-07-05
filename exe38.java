public class exe38 {
    int a = 10;
    int b = 20;
    void sum() {
       
        System.out.println(a+b);
    }
    void sub() {
        
        System.out.println(a-b);
    }
    void mul() {
        
        System.out.println(a*b);
    }
    public static void main(String[] args) {
        exe38 obj = new exe38();
        obj.sum();
        obj.sub();
        obj.mul();
    }
}

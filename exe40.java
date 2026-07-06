public class exe40 {
    
    void sum(int a, int b) {

        System.err.println(a+b);

    }

    void sum(int a, int b, int c) {

        System.err.println(a+b+c);

    }
    public static void main(String[] args) {
        exe40 obj = new exe40();
        obj.sum(10, 20);
        obj.sum(10, 20, 30);

    }

}

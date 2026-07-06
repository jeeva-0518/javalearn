public class exe42 {
    int marks;
    String name;

    exe42(int a, String b)
    {
        marks=a;
        name=b;
    }
    public static void main(String[] args){
        exe42 obj = new exe42(7, "Jeeva");
        exe42 obj1 = new exe42(8, "Kumar");
        System.err.println(obj.marks);
         System.err.println(obj.name);
        System.err.println(obj1.marks);
        System.err.println(obj1.name);
    }
}

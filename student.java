public class student {

    int marks;
    String name;

    student(int a, String b)
    {
       System.err.println("Jeeva");
    }

    public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student();

        System.err.println(s1.marks);
        System.err.println(s2.name);
        
    }
    
}

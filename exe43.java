public class exe43 {
    String myname = "JEEVA";

    exe43()
    {
        System.err.println("This is constructor");
    }

    void getName(String myname)
    {
        this.myname = myname;
    }

    public static void main(String[] args) {
        exe43 obj = new exe43();
        obj.getName("Jeeva");
        System.err.println(obj.myname);
    }
}

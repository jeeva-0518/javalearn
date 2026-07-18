package _exercises;
interface readable{
    void read();
}
interface writable{
    void write();
}
interface storable{
    void store();
}
class file implements readable, writable, storable{
    public void read(){
        System.out.println("Reading file");
    }
    public void write(){
        System.out.println("Writing file");
    }
    public void store(){
        System.out.println("Storing file");
    }
}

public class exe49 {
    public static void main(String[] args) {
        file f1 = new file();
        f1.read();
        f1.write();
        f1.store();
    }
    
}

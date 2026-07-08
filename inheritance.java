class vehicle{
    String brand;
    int year;

    
    void startEngine(){
        System.out.println("Vehicle engine starts");
    }

}

class car extends vehicle{
    String fuelType;

    void startEngine(){
        System.out.println("Car engine starts");
    }
    void drive(){
        System.out.println("Car drives");
    }
}

class truck extends vehicle{

    int loadCapacity;
    
    void startEngine(){
        System.out.println("Truck engine starts");
    }
    void haul(){
        System.out.println("Truck hauls");
    }
}


public class inheritance {
    public static void main(String[] args) {
        car obj = new car();
        obj.startEngine();
        obj.drive();
        
        truck obj2 = new truck();
        
        obj2.startEngine();
        obj2.haul();
    }
    
}

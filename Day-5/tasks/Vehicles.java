package tasks;
class Vehicle{
    void start(){
        System.out.println("VEhicles are start");
    }
}
class car extends Vehicle{
    void start(){
        System.out.println("car is start...");
    }
}
class Bike extends Vehicle{
    void start(){
        System.out.println("Bike is start ...");
    }
}
class Bus extends Vehicle {
    void start(){
        System.out.println("Bus is start ....");
    }
}


public class Vehicles {
    public static void main(String[] args) {
        Vehicle v;
        v=new car(); v.start();
        v=new Bus(); v.start();
        v=new Bike();v.start();

    }
}

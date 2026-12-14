class car{
    void start(){
        System.out.println("its start");
    }
}
class vehicle extends car{
    void vehicle(){
        System.out.println("its four wheel");
    }
}


public class transports {
    public static void main(String args[]){
        vehicle v=new vehicle();
        v.start();
        v.vehicle();
    }
}


interface vechicle{
    void start();
    void stop();
    
}
class car implements vechicle{
    public void start(){
        System.out.println("car is start");
    }
    public void stop(){
        System.out.println("car is stop");
    }
    public void run(){
        System.out.println("The car is running");
    }
}


class Basic{
    public static void main(String[] args) {
        vechicle v=new car();
        v.start();v.stop();
        v.run();
    }
}
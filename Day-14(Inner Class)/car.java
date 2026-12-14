public class car{
    class Engine{
        void EngineName(){
            System.out.println("Turbo 2.5l");
        }
    }

    void carName(){
        System.out.println("Car Name is BMW");
    }
    public static void main(String args[]){
        car c=new car();
        c.carName();
        car.Engine e=c.new Engine();
        e.EngineName();
        
        
    }
}
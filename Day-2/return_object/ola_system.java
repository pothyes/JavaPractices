import java.util.Scanner;

class olacab {
    String Driver_name;
    int distance;
    double total_fare;
}
public class ola_system {
    public static void main(String[] args) {
        olacab obj_main=calculate_ride();
        System.out.println("The driver name is :"+obj_main.Driver_name);
        System.out.println("The total distance is :"+obj_main.distance);
        System.out.println("The total fare is : Rs "+obj_main.total_fare);
        
        
    }
    public static olacab calculate_ride(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=scan.nextLine();
        System.out.println("Enter a distance");
        int distance=scan.nextInt();
        olacab obj_olacab=new olacab();
        obj_olacab.Driver_name=name;
        obj_olacab.distance=distance;

        double total_fare=distance*15;
        obj_olacab.total_fare=total_fare;

        return obj_olacab;
        
    }
}

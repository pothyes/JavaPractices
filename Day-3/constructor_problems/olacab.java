import java.util.Scanner;

public class olacab{
   // String Driver_name;
    //double total_fare;

     olacab(String name,double fare){
        System.out.println("driver name: "+name);
        System.out.println("total fare "+fare );
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a driver name ");
        String name=scan.nextLine();
        System.out.println("Enter tatotal distance /KM");
        int distance=scan.nextInt();

        double total_fare=distance*15;
        olacab obj=new olacab(name, total_fare);


    }
   
}
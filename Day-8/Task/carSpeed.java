package Task;

import java.util.Scanner;

class car{
    private int speed;
    void setspeed(int speed){
        if(speed>=200 || speed<=0){
            System.out.println("Invalid speed");
        }
        else{
            this.speed=speed;
        }
    }
    int getspeed(){
        return speed;
    }
    void display(){
        System.out.println(speed);
    }
}
public class carSpeed {
    public static void main(String[] args) {
        System.out.println("Enter a speed of Car");
        Scanner scan=new Scanner(System.in);
        int speed=scan.nextInt();
        car c=new car();
        c.setspeed(speed);
        c.display();
    scan.close();
}
}

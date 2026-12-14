package nested_if;

import java.util.Scanner;

public class atm {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int pin=1234;
        int check_pin=scan.nextInt();
        int balance=scan.nextInt();
        if(pin==check_pin){
            System.out.println("your balance is:"+balance);
            System.out.println("thankyou....");
        }
        else{
            System.out.println("your pin is wrong...");
        }

    }
}

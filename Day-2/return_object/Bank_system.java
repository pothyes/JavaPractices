import java.util.Scanner;

class Account_details{
    String Holder_name;
    String Account_pin;
    String Account_status; 
}

public class Bank_system {
    public static void main(String args[]){
        Account_details obj_main=verify();
        System.out.println("the holder name is "+obj_main.Holder_name);
        System.out.println("your status is "+obj_main.Account_status);
    }
    
    public static Account_details verify(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Account holder name");
        String name=scan.nextLine();
        System.out.println("Enter a pin");
        String pin=scan.nextLine();
        String status="";
        String maskpin="";

        if(pin.length()==4){
            maskpin="****";
            status="verified";
            System.out.println("pin  :"+maskpin);
            System.out.println("statuse :"+status);
        }
        else{
            maskpin="invalid";
            status="not verified";
           System.out.println("pin  :"+maskpin);
            System.out.println("statuse :"+status);
        }
        Account_details obj=new Account_details();
        obj.Holder_name=name;
        obj.Account_pin=pin;
        obj.Account_status=status;
        
        return obj;
    }
}

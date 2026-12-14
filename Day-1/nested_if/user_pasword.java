package nested_if;

import java.util.Scanner;

public class user_pasword {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        

        System.out.println("enter your id");
        int id=scan.nextInt();
        System.out.println("enter your password");
        scan.nextLine();
        String pass=scan.nextLine();
        String password="pothyes";
        if(id==001){
             if(password.equals(pass)){
                System.out.println("Login successfull....");
            }
        }
        else{
            System.out.println("fail");
        }
    }
}

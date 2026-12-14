import java.util.Scanner;

class security{
    String Username;
    String Encrypted_password;
    String streangth_status;
    boolean isaccount_Secure;
}
public class safe {
    public static void main(String args[]){
        security obj_main=evaluvate_security();
        System.out.println("name is: "+obj_main.Username);
        System.out.println("password: "+obj_main.Encrypted_password);
        System.out.println("Streangth status: "+obj_main.streangth_status);
        System.out.println("Account secured : "+obj_main.isaccount_Secure);
        

    }
    public static security evaluvate_security(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=scan.nextLine();

        System.out.println("Enter a password");
        String password=scan.nextLine();
        String status="";
        boolean isAccount;

        if(password.length()>=8 && password.matches(".*\\d.*")){
            status="strong";
            isAccount=true;
        }
        else{
            password="UNSAFE";
            status="weak";
            isAccount=false;
        }
        security obj=new security();
        obj.Username=name;
         obj.Encrypted_password=password;
         obj.streangth_status=status;
        obj.isaccount_Secure=isAccount;
        
        return obj;
    } 
}

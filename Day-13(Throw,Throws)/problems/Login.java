import java.util.Scanner;

public class Login {
    static String Name="Pothyes";
    static int Password=1234; 

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        try {
            System.out.println("Enter a Name : ");
            String UserName=scan.nextLine();
            System.out.println("Enter a Password");
            int UserPassword=scan.nextInt();

            if(Name.equals(UserName)){
                if(Password==UserPassword){
                    System.out.println("Log in Succesfull...");
                }else{
                    throw new ArithmeticException("Password is Incorrect");
                }
            }else{
                throw new ArithmeticException("User Name is Incorrect");
            }
        } catch (ArithmeticException e) {
          System.out.println(e.getMessage());
        
    }
}
}

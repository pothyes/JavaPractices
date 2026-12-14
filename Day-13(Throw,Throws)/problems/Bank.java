import java.util.Scanner;

public class Bank {

    public static void Withdraw(int Amount,int Withdraw){
        try{
            if(Amount<Withdraw){
                throw new ArithmeticException("Insuuficient balance");
            }
            else{
                Amount=Amount-Withdraw;
                System.out.println("Amount Withdraw Succesfull Availble Balance : "+Amount);
            }
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Availble Amount ");
        int Amount=scan.nextInt();
        System.out.println("Enter a Withdraw Amount :");
        int Withdraw =scan.nextInt();
        Withdraw(Amount,Withdraw);
    }
}

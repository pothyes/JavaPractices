import java.util.InputMismatchException;
import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        try{
        System.out.println("Enter a Availble Balance : ");
        int AvailbleAmount=scan.nextInt();
        System.out.println("Enter a Withdraw Amount ");
        int Withdraw=scan.nextInt();

        if(AvailbleAmount<Withdraw){
            System.out.println("Insufficient Balance");
        }
        else{
            AvailbleAmount=AvailbleAmount-Withdraw;
            System.out.println("Availbe Amount : "+AvailbleAmount);
        }
        }catch(InputMismatchException e){
            System.out.println("Invalid Input please Enter number only : ");
        }finally{
            System.out.println("Transaction Completed ");
            System.out.println("Visit Again !");
        }
        scan.close();
    }
}

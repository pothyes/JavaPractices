import java.util.InputMismatchException;
import java.util.Scanner;

public class Intrest {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
       

        try{
             System.out.println("Enter a Amount");
            double amount=scan.nextDouble();
            System.out.println("Enter a Intrest rate :");
            double intrest=scan.nextDouble();
            intrest=intrest/100;
           

            double IntrestAmt=amount*intrest;
            System.out.println("Total Intrest : "+IntrestAmt);
            double total=IntrestAmt+amount;

            System.out.println("Total Paid Amount :" +total);
            
        }catch(InputMismatchException e){
            System.out.println("Invalid input : "+ e);
        }
        finally{
            System.out.println("Process compltede");
        }

    }
}

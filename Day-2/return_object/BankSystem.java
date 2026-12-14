import java.util.Scanner;

class bankAccount{
    String accountHolder;
    double balance;

   public  bankAccount deposit (double amount){
   
    
    return this;
    
    }
    public bankAccount withdrawl(double amount){
        
        double balance_amount=0;
        
        if(this.balance<=amount){
            System.out.println("your can withdraw");
            balance_amount= amount-this.balance;
            System.out.println("Balance amount : "+balance_amount);
        }
        else{
            System.out.println("not a efficient balance");
        }

        return this;
    }

    
}
public class BankSystem {
    public static void main(String args[]){
        bankAccount obj=new bankAccount();
        Scanner scan=new Scanner(System.in);
         System.out.println("enter a amount");
         
        double amount=scan.nextDouble();
        System.out.println("enter a withdraw amount");
       double w_amount=scan.nextDouble();
        obj.deposit(amount);
        obj.withdrawl(w_amount);
        
    }
}

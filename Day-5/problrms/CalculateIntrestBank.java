import java.util.Scanner;

class Account{
    String AccountHolder;
    double balance;
    
    Account(String AccountHolder,double balance){
        this.AccountHolder=AccountHolder;
        this.balance=balance;
    }
    void calculateIntrest(){

    }

}

class SavingAccount extends Account{
    SavingAccount(String AccountHolder,double balance){
        super(AccountHolder,balance);
    }
    void calculateIntrest(){
        double intrestRate=0.04*balance;
        double IntresAmount=intrestRate+balance;
         System.out.println("Account holder name :  "+AccountHolder);
        System.out.println("Balance  :  "+balance );
        System.out.println("Intrest : " +intrestRate);
      System.out.println("intrest Amount : "+ IntresAmount);
    }
}

class FixedDeposit extends Account{
    FixedDeposit(String AccountHolder,double balance){
        super(AccountHolder, balance);
    }
    void calculateIntrest(){
         double intrestRate=0.07*balance;
        double IntresAmount=intrestRate+balance;
        System.out.println("Account holder name :  "+AccountHolder);
        System.out.println("Balance  :  "+balance );
        System.out.println("Intrest : " +intrestRate);
      System.out.println("intrest Amount : "+ IntresAmount);
    }
}


public class CalculateIntrestBank {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Account holder name");
        String name=scan.nextLine();
        System.out.println("Enter your balance");
        double balance=scan.nextDouble();

        System.out.println("1.Saving Account  2.Fixed Deposit");
        Account a;
        int n=scan.nextInt();
        if(n==1){
            a=new SavingAccount(name, balance);
            a.calculateIntrest();
            a.displaydetails();
        }
        else{
            a=new FixedDeposit(name, balance);
             
            a.calculateIntrest();
            a.displaydetails();
           
        }

    }
}

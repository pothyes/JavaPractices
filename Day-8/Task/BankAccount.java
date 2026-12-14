package Task;

import java.util.Scanner;

class Bank{
    private int Balance;

    public void setBalance(int Balance){this.Balance=Balance;}
    

    public void Deposit(int Amount){
        if(Amount>0){
            Balance+=Amount;
        }
        else{
            System.out.println("Invalid Input");
        }
    }
    public void Withdraw(int Amount){
        if(Amount>0 && Balance>=Amount){
            Balance-=Amount;
        }
        else{
            System.out.println("Insuffecient Balance");
        }
    }
    public int getbalance(){return Balance;}
}
public class BankAccount {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        Bank b=new Bank();
        int Amount;
        int n;
        do{
        System.out.println("1.Deposit");
        System.out.println("2.Withdraw");
        System.out.println("3.Balance");
        System.out.println("4.Exit");
         n=scan.nextInt();
            switch(n){
                case 1:
                    System.out.println("Enter a Deposite Money");
                    Amount =scan.nextInt();
                    b.Deposit(Amount);
                    System.out.println("Deposit Successfully");
                    break;
                case 2:
                    System.out.println("Enter a Withdraw Amount");
                    Amount=scan.nextInt();
                    b.Withdraw(Amount);
                    System.out.println("Withdraw Successfully");
                    break;
                case 3:
                    System.out.println("Balance "+b.getbalance());
                    break;
                default:
                    System.out.println("Exit Successfully");
            }
        }while(n!=4);
        scan.close();
    }
    
}

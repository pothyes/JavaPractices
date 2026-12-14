import java.util.Scanner;

class account{
    Scanner scan=new Scanner(System.in);
    double balance;
    
    public double showBalance(){
        
        System.out.println("Enter your balance");
        double balance=scan.nextDouble();
        
        balance=balance;
        return balance;

    }
}

class Savingaccount extends account{
    double calculateIntrest(){
        System.out.println("enter a month");
        int month=scan.nextInt();

        double intrest=balance*0.02*month;
        return intrest;
    }
}

public class SavingAccount{
    public static void main(String args[]){
        Savingaccount s=new Savingaccount();

        System.out.println("your bank balance : "+s.showBalance());

        System.out.println("Your intrest amount : "+s.calculateIntrest());
        
    }
}
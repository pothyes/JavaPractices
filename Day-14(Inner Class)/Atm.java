import java.util.Scanner;

class Bank{
    String BankName="HDFC";

    class Account{
        int AccountNo;
        String AccountHolderName;
        double Balance;

        Account(int AccountNo,String AccountHolderName,double Balance){
            this.AccountHolderName=AccountHolderName;
            this.AccountNo=AccountNo;
            this.Balance=Balance;
        }

        void Deposit(double Amount){
            if(Amount<0){
                System.out.println("Deposit Amount Must be Atleat 1!");
            }
            else{
                Balance=Balance+Amount;
            }
        }
        void CheckBalance(){
            System.out.println("Amount Availbe : "+Balance);
        }

        void Display(){
            System.out.println("Bank Name   : "+BankName);
            System.out.println("Account Number : "+AccountNo);
            System.out.println("Account Holder Name: "+AccountHolderName);
            System.out.println("Balance : "+Balance);
        }

        void Withdraw(double Amount){
            if(Balance>=Amount){
                Balance-=Amount;
                System.out.println(Amount+"Withdraw Succesfully");
                System.out.println("Availbel Balance : "+Balance);
            }
            else{
                System.out.println("Insufficient Balance ");
            }
        }
    }
}

public class Atm {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Account Number");
        int n=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a Account Holder Name ");
        String Name=scan.nextLine();

        System.out.println("Enter  a Avalible Balance ");
        double Balance=scan.nextDouble();

        Bank b=new Bank();
        Bank.Account a= b.new Account(n, Name, Balance);
        int change;
        do{
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Details");
            System.out.println("4.Exit");


            change =scan.nextInt();

            switch(change){
                case 1:
                    System.out.println("Enter a Deposite Amount");
                    int Depositamount=scan.nextInt();
                    a.Deposit(Depositamount);
                    break;
                case 2:
                    System.out.println("Enter a Withdraw Amount ");
                    int Withdrawamount=scan.nextInt();
                    a.Withdraw(Withdrawamount);
                    break;
                case 3:
                    System.out.println("======Details=======");
                    a.Display();
                    break;
                case 4:
                    System.out.println("Exit successfully");
                    break;
                default:
                    System.out.println("Choose the Correct Option");
                    
            }

        }while(4!=change);
    }
}

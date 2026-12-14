import java.util.Scanner;

class Bank{
    String Bankname="State Bank Of India";

    class Account{
        int AccountNo;
        String Name;
        int Balance;
        Account(int AccountNo,String Name,int Balance){
            this.AccountNo=AccountNo;
            this.Name=Name;
            this.Balance=Balance;
        }

        void Withdraw(int Amount){
            if(Amount>Balance){
                System.out.println("Insufficient Balance");
            }
            else{
                Balance=Balance-Amount;
                System.out.println("Amount Withdraw Successfully !"+Amount);
                System.out.println("Availble Balance : "+Balance);
            }
        }
        void Deposit(int Amount){
            if(Amount<0){
                System.out.println("Deposite Amount Must Be Atleast 1!");
            }
            else{
                Balance+=Amount;
                System.out.println(Amount+" Deposit Successfullly");
                System.out.println("Availble Balance : "+Balance);
            }
        }
        void  DisplayDetails(){
            System.out.println("====Details====");
            System.out.println("Account number : "+AccountNo);
            System.out.println("Account Holder Name : "+Name);
            System.out.println("Balance : "+Balance);
        }
    }
}

public class BankManagement {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int AccountNo;
        int Amount;
        String Name;

        Bank b=new Bank();
        
        System.out.println("Enter a number of BankHolders");
        int n=scan.nextInt();
        Bank.Account a[]=new Bank.Account[n];
        
        for(int i=0;i<n;i++){
            System.out.println("Enter a Account Number");
            AccountNo=scan.nextInt();
            scan.nextLine();
            System.out.println("Enter a Account Holder Name");
            Name=scan.nextLine();
            System.out.println("Enter a Balance ");
            Amount=scan.nextInt();
            a[i]=b.new Account(AccountNo, Name, Amount);
        }
        System.out.println("====All Accounts====");
        for(int i=0;i<n;i++){
            a[i].DisplayDetails();
        }


        System.out.println("Enter a Account Numbber");
        int id=scan.nextInt();
        boolean found=false;
        int temp=0;
        for(int i=0;i<n;i++){
        if(a[i].AccountNo==id){
            found=true;
            temp=i;
            break;
        }        
    }
    if(found){
        int change;

        do{
           
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.CHeckBalance");
            System.out.println("4.Display Details");
            System.out.println("5.Exit");
             System.out.println("Enter a Choose");
             change=scan.nextInt();

             switch(change){
                case 1:
                    System.out.println("Enter a Deposite Amount");
                    int DepositAmount=scan.nextInt();
                    a[temp].Deposit(DepositAmount);
                    break;    
                case 2:
                    System.out.println("Enter a  Withdraw Amount");
                    int Withdrawamount=scan.nextInt();
                    a[temp].Withdraw(Withdrawamount);
                    break;
                case 3:
                    System.out.println("Balance : "+a[temp].Balance);
                    break;
                case 4:
                    a[temp].DisplayDetails();
                    break;
                case 5:
                    System.out.println("====Exit successfully====");
                    break;
                default:
                    System.out.println("You choose Wrong Option");
             }

        }while(5!=change);

    }    else{
        System.exit(0);
    }    
    }
}

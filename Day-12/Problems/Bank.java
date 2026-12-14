import java.util.Scanner;

class BankAccount{
    int AccountNo;
    String AccountHolder;
    int Balance;

    BankAccount(int AccountNo,String AccountHolder,int Balance){
    this.AccountNo=AccountNo;
    this.AccountHolder=AccountHolder;
    this.Balance=Balance;
    }
    void Display(){
        System.out.println("Account Number : "+AccountNo);
        System.out.println("Bank Holder Name : "+AccountHolder);
        System.out.println("Balance : "+Balance);
    }
}


public class Bank {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int no;
        String name;
        int balance;
        try{
        System.out.println("Enter a Name : ");
        name=scan.nextLine();
        System.out.println("Enter a Account number : ");
        no=scan.nextInt();
        System.out.println("Enter a Balance : ");
        balance=scan.nextInt();

        BankAccount b=new BankAccount(no, name,balance);
        b.Display();
        }catch(Exception e){
            System.out.println("Invalid Input : "+e);
        }finally{
            System.out.println("Process Completed");
        }
    }
}

package tasks;

import java.util.Scanner;

class Bank{
    double LoanAmount;
    Bank(double LoanAmount){
        this.LoanAmount=LoanAmount;
    }

    void calculateIntrest(){

    }
}
class HDFC extends Bank{
    HDFC(double LoanAmount){
        super(LoanAmount);
    }
    void calculateIntrest(){
        System.out.println("...HDFC BANK....");
        System.out.println("Loan amount : "+LoanAmount);
        double IntrestRate=0.3;
        double TotalIntrest=LoanAmount*IntrestRate;
        System.out.println("Intrest amount : "+TotalIntrest);
        double TotalPay=TotalIntrest+LoanAmount;
        System.out.println(TotalPay);
    }
}
class StateBank extends Bank{
    StateBank(double LoanAmount){
        super(LoanAmount);
    }
    void calculateIntrest(){
        System.out.println("...State Bank....");
        System.out.println("Loan amount : "+LoanAmount);
        double IntrestRate=0.2;
        double TotalIntrest=LoanAmount*IntrestRate;
        System.out.println("Intrest amount : "+TotalIntrest);
        double TotalPay=TotalIntrest+LoanAmount;
        System.out.println(TotalPay);
    }
}

class Axis extends Bank{
    Axis(double LoanAmount){
        super(LoanAmount);
    }
    void calculateIntrest(){
        System.out.println("...Axis....");
        System.out.println("Loan amount : "+LoanAmount);
        double IntrestRate=0.7;
        double TotalIntrest=LoanAmount*IntrestRate;
        System.out.println("Intrest amount : "+TotalIntrest);
        double TotalPay=TotalIntrest+LoanAmount;
        System.out.println(TotalPay);
    }
}



public class BankIntrest {
    public static void main(String[] args) {
         Scanner scan=new Scanner(System.in);
         System.out.println("Enter a Loan Amount :");
         double LoanAmount=scan.nextDouble();
        System.out.println("1.HDFC  2.State BANk   3.Axis");
       
        int n=scan.nextInt();
        Bank b;
        if(n==1){
            b=new HDFC(LoanAmount);
            b.calculateIntrest();
        }
        else if(n==2){
            b=new StateBank(LoanAmount);
            b.calculateIntrest();
        }
        else if(n==3){
            b=new Axis(LoanAmount);
            b.calculateIntrest();
        }
        scan.close();
    }
}

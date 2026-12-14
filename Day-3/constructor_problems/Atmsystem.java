import java.util.Scanner;

class bankcard {
    String holdername; //pothyes
    double balance;
    String cardType;
    double dailyLimit;
    
    bankcard(String holdername,double balance){
        this.holdername=holdername;
        this.balance=balance;
        
        if(balance>=50000){
            cardType="platinum";
            dailyLimit=100000;
        }
        else if(balance<50000){
            cardType="Gold";

            dailyLimit=25000;
        }
    }
    void add(){
        System.out.println(holdername);
    }
}
public class Atmsystem{
    public static void main(String args[]){
           Scanner scan=new Scanner(System.in);
        System.out.println("Enter a user name : ");
        String holdername=scan.nextLine();

        System.out.println("Enter a user balance: ");
        double balance=scan.nextDouble();
        scan.close();
        bankcard obj=new bankcard(holdername,balance);
        
         obj. add();
        System.out.println("Holder name  : "+holdername);
        System.out.println("Bank Balance " +balance);
        System.out.println("CardType :"+obj.cardType);
        System.out.println("Daily limit :"+obj.dailyLimit);
      
       
        
        
    }
}


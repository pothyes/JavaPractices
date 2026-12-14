import java.util.Scanner;

public class Bank2 {
    public static void checkBalance(int amount,int Withdraw){
        if(amount <Withdraw){
             throw new ArithmeticException("Insufficient Balance");
        }

    else{
        System.out.println("Withdraw Successfull");
    }
    }

    public static void Withdraw(int amount,int withdraw){
        checkBalance(amount, withdraw);
            amount=amount-withdraw;
            
            System.out.println("Availbel balnace : "+amount);
        }
        
        
    
    public static void main(String[] args) {
        System.out.println("Enyter a availbe Amount");
        Scanner scan=new Scanner(System.in);
        int amount=scan.nextInt();
        System.out.println("Enter a Withdrea Amount");
        int withdraw =scan.nextInt();

        try{
            Withdraw(amount, withdraw);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }


    }
}


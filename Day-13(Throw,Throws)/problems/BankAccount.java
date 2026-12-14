import java.util.Scanner;
     class InsufficientBalanceException extends Exception{
            InsufficientBalanceException(String Message){
                super(Message);
            }
     }
     
    public class BankAccount {
        public static void checkBalance(int Amount,int WithdrawAmount)throws InsufficientBalanceException{
        if(Amount<WithdrawAmount){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        else{
            Amount-=WithdrawAmount;
            System.out.println("Amount has been Withdraw ..Availble Amount : "+Amount);
        }
     }
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       System.out.println("Enter a Availble Amount ");
       int Amount=scan.nextInt();
       System.out.println("Enter a withdraw Amount ");
       int Withdraw=scan.nextInt();
       try{
        checkBalance(Amount, Withdraw);
       }catch(InsufficientBalanceException e){
        System.out.println(e.getMessage());
       }
        }
    }


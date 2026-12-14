import java.util.Scanner;

class InvalidPinException extends Exception{
    InvalidPinException(String Message){
        super(Message);
    }
}
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String Message){
        super(Message);
    }
}

public class Atm {

    public static void checkBalance(int amount,int Withdraw) throws InsufficientBalanceException{
        if(amount<Withdraw){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        else{
            amount-=Withdraw;
            System.out.println("Withdraw Amount : "+Withdraw);
            System.out.println("Availble Amount : "+amount);
        }
    }
    public static void checkPin(int userpin) throws InvalidPinException{
        int pin=1234;
        if(pin!=userpin){
            throw new InvalidPinException("Wrong Pin");
        }
        else{
            System.out.println("Log in Success full");
        }
    }
    public static void main(String[] args) {
        System.out.println("Enter a pin");
        Scanner scan=new Scanner(System.in);

        try{
            int pin=scan.nextInt();
            checkPin(pin);
        }catch(InvalidPinException e){
            System.out.println(e.getMessage());
            System.exit(0);
        }

        try{
            System.out.println("Enter a Availble Amount");
            int Amount =scan.nextInt();
            System.out.println("Enter a Withdraw Amount");
            int withdraw=scan.nextInt();

            checkBalance(Amount, withdraw);
        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}

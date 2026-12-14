import java.util.Scanner;

public class Bank3 {
  
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String Name;
        int Pin;
        int n;
        try{
        do{
            System.out.println("Enter a options ");
            System.out.println("1.Create Account ");
            System.out.println("2.Deposite Amount");
            System.out.println("3.Withdraw Account");
            System.out.println("4.Exit");
            n=scan.nextInt();

            switch (n){
                case 1:
                    

            }

        }while(n!=3);
    }catch(ArithmeticException e){
        System.out.println(e.getMessage());
    }
    }
}

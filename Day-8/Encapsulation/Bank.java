import java.util.Scanner;

class Account{
    private double balance;
    private boolean isActive;

    void setDeposit(double balance){
        this.balance=balance;
    }
    double getDeposit(){
        
        return balance;
    }
    void setisActive(boolean isActive){
        this.isActive=isActive;
    }
    boolean setisActive(){
        return true;
    }

    void isActivate(){
        if(isActive){
            System.out.println("Account Activated");
        }
        else{
            System.out.println("Account Activeate");
        }
    }

    void withdrawl(double amt){
        if(!isActive){
            System.out.println("Account Activated");
        }
        if(amt>balance){
            System.out.println("In Suffecient Balance");
        }
        else{
            balance =balance-amt;
        }
    }
   
}


public class Bank {
    public static void main(String[] args) {
        Account a=new Account();
        Scanner scan=new Scanner(System.in);
        int n;
        do{
            System.out.println("1.Activate  2.deactivate ");
             n=scan.nextInt();
             switch(n){
                case 1:
                    int k;
                    do{
                        System.out.println("1.Deposit  2.Withdrawl");
                        k=scan.nextInt();
                        double DepositBalance;
                        double WithdrawBalance; 
                        double balance;
                        switch (k) {
                            case 1:
                                System.out.println("Enter a Deposit Money");
                                DepositBalance=scan.nextDouble();
                                a.setDeposit(DepositBalance);
                                balance=a.getDeposit();
                                balance=a.getDeposit()+balance;
                                System.out.println("The Deposit Amount : "+balance);
                                break;

                            case 2:
                                System.out.println("Enter a withDrawn Money");
                                WithdrawBalance=scan.nextDouble();
                                if(a.getDeposit()<WithdrawBalance){
                                    System.out.println("InSuufiecient Balance ");
                                }
                                else{
                                    double balanceAmt=a.getDeposit()-WithdrawBalance;
                                    System.out.println("Balance Amount : "+balanceAmt);
                                }
                                break;
                            default:
                                System.out.println("Choose correct Option");
                                break;
                        }

                    }while(k<2);
                    case 2:
                        System.out.println("Your Accout Has Been DeActivated");
                        break;
                    default:
                        System.out.println("Choose Correct Option");
             }

        }while(n<2);
    }
}

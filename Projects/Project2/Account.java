public class Account {
    private int AccountNumber;
    String AccountHolderName;
    protected double Balance;
    public String AccountType;

    Account(int AccountNumber,String AccountHolderName,double Balance,String AccountType){
        this.AccountNumber=AccountNumber;
        this.AccountHolderName=AccountHolderName;
        this.Balance=Balance;
        this.AccountType=AccountType;
    }
    Bank b=new Bank();
    

    void Deposit(double Amount){
        if(Amount<0){
            System.out.println("Deposit Amount Atleast 1");
        }
        else{
            Balance+=Amount;
            System.out.println("Amount Deposited Successfully");
            System.out.println("Availbe Amount : "+Balance);
        }
    }
    void Withdraw(double Amount){
        if(Amount<Balance){
            Balance=Balance-Amount;
            System.out.println("Withdraw Sucessfully");
            System.out.println("Availe Amount : "+Balance);
        }
        else{
            System.out.println("Insufficient balance");
        }
    }

    void Display(){
        System.out.println("====Account Holder Detail====");
        System.out.println("Account HolderName : "+AccountHolderName);
        System.out.println("Account Number     : "+AccountNumber);
        System.out.println("Availe Balance     : "+Balance);
        System.out.println("Account Type     : "+AccountType);
    }
}

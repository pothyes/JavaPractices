import java.util.Scanner;

class Atm{
    private int Amount;
    int AccountNo;
    String Name;
    int Password;
    int withdraw;
    void Register(int AccountNo,String Name,int Password){
        this.AccountNo=AccountNo;
        this.Name=Name;
        this.Password=Password;

        System.out.println("Account Creation Succesfull");
    }
    void Login(int Password_l,String Name_l){
        if(Password==Password_l && Name.equals(Name_l)){
            System.out.println("Login Succes Full");
        }
        else{
            System.out.println("Login Faild");
        }
    }
    void setAmount(int Amount){
        if(Amount<0){
            System.out.println("Invalid Input");
        }
        else{
            
            this.Amount=Amount;
            System.out.println("Amount Deposit :"+Amount);
        }
    }
    int getAmoount(){
        return Amount;
    }
    void Withdraw(int Amount){
        if(withdraw>=this.Amount){
            System.out.println("Insuffecient Balance");
        }
        else{
            Amount=this.Amount-Amount;
            System.out.println("Availbel Balnce : "+this.Amount);
        }
    }
    void Display(){
        System.out.println("Account Holder Name : "+Name);
        System.out.println("Account Number : "+AccountNo);
        System.out.println("Avalilbe Balance : "+Amount);
    }
}


public class ApplicationAtm {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n;
        Atm a=new Atm();
       
        try{
            do{
                
                System.out.println("1.Create Account");
                System.out.println("2.Login");
                System.out.println("3.Deposit");
                System.out.println("4.Withdraw");
                System.out.println("5.Exit");

                n=scan.nextInt();

                switch(n){
                    case 1:
                        System.out.println("Enter a Account Number : ");
                        int number=scan.nextInt();
                        System.out.println("Enter a Name  ");
                        scan.nextLine();
                        String Name=scan.nextLine();
                        System.out.println("Enter  a password ");
                        int  Password=scan.nextInt();
                        a.Register(number, Name,Password );
                        break;
                    case 2:
                        scan.nextLine();
                        System.out.println("Enter a name : ");
                        Name=scan.nextLine();
                        System.out.println("Enter a Password : ");
                        Password=scan.nextInt();
                        a.Login(Password, Name);
                        break;
                    case 3:
                        System.out.println("Enter a amount");
                        int amount=scan.nextInt();
                        a.setAmount(amount);
                        break;
                        
                    case 4:
                        System.out.println("Enter a Withdraw Amount");
                        int Amount=scan.nextInt();
                        scan.nextLine();
                        a.Withdraw(Amount);
                        break;
                    case 5:
                        a.Display();
                        break;
                    default:
                        System.out.println("Invalid Input");
                }

                
            }while(n!=5);
        }catch(Exception e){
            System.out.println("Error : "+e);
        }finally{
            System.out.println("Thanks ! visit Again");
        }
    }
}

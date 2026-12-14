import java.util.Scanner;

class DigitalWallet{
    private int WalletId;
    private String OwnerName;
    private int balance;

    public void setwalletId(int WalletId)  {this.WalletId=WalletId;}
    public int getWalletId(){ return WalletId;}

    public void setOwnerName(String OwnerName){this.OwnerName=OwnerName; }
    public String getOwnerName(){return OwnerName;}

    public void setBalance(int balance){ this.balance=balance;}
    public int getbalance(){return balance ;}

    public void addMoney(int amount){
        if(amount>0){
            balance=+amount;
            System.out.println("Add Money Successfully");
        }
        else{
            System.out.println("Invalid Input");
        }
    }

    public void SendMoney(int amount){
        if(amount<balance){
            balance-=amount;
            System.out.println("Send Money SuccesFully");
        }
        else{
            System.out.println("Insuffercient balance");
        }

    }
    public void DisplayWallet(){
        System.out.println("Wallet Id : "+getWalletId());
        System.out.println("Owner Name : "+getOwnerName());
        System.out.println("Balance : "+getbalance());
    }


}



public class DigitalWalletSystem {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        DigitalWallet d=new DigitalWallet();
        int amount;
        int n;
        System.out.println("Enter a id ");
        int id=scan.nextInt();
        d.setwalletId(id);
        scan.nextLine();
        System.out.println("Enter a User Name :");
        String name=scan.nextLine();
        d.setOwnerName(name);

       do{
        
        System.out.println("1.Add Money");
        System.out.println("2.Send Money");
        System.out.println("3.Dsplay Wallet");
        System.out.println("4.Exit");
        n=scan.nextInt();

        switch(n){
            case 1:
                System.out.println("Enter a Add money");
                amount=scan.nextInt();
                d.addMoney(amount);
                break;
            case 2:
                System.out.println("Enter a Send Money");
                amount=scan.nextInt();
                d.SendMoney(amount);
                break;
            case 3:
                System.out.println("Display Wallet");
                d.DisplayWallet();
                break;
            default:
                System.out.println("Exit Successfully");
        }    
       }while(n<4);
        
    }
}

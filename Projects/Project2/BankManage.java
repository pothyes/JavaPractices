import java.util.Scanner;

public class BankManage {
    public static void main(String[] args) {
        Bank b=new Bank();
        Scanner scan=new Scanner(System.in);

        b.input("Indian Oversease Bank", "Ondipudur", "23gh67909", "COimbatore");
        
        System.out.println("Enter a Account Number : ");
        int Number=scan.nextInt();
        System.out.println("Enter a AccountHolder Name ");
        scan.nextLine();
        String name =scan.nextLine();
        System.out.println("Enter a Balance ");
        double Balance=scan.nextDouble();
        scan.nextLine();
        System.out.println("Enter a Account Type");
        String type=scan.nextLine();
        Account a=new Account(Number, name, Balance, type);
        int choose;
        do{
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Details");
            choose=scan.nextInt();
            double Amount;
            switch(choose){
                case 1:
                    System.out.println("Enter a Deposite Amount");
                    Amount=scan.nextDouble();
                    a.Deposit( Amount);
                    break;
                case 2:
                    System.out.println("Enter a Withdraw Amount ");
                    Amount=scan.nextDouble();
                    a.Withdraw(Amount);
                    break;
                case 3:
                    System.out.println("====Details====");
                    b.details();
                    a.Display();
                    break;
                case 4:
                    System.out.println("Exit Successfully");
                    break;
                default:
                    System.out.println("You choose Wrong Option");
            }
        }while(choose!=4);
    }
}

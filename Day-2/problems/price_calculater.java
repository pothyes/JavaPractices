import java.util.Scanner;

public class price_calculater {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your age");
        int age=scan.nextInt();
       System.out.println( cal_ticket(age));
        
        
    }
    public static double cal_ticket(int age){
        int prize=120;
        int  discount;
        int ticket_prize;
        if(age<=12){
            discount=prize*50/100;
            ticket_prize=prize-discount;
            return  ticket_prize;
        }
        else if(age>=65){
            discount=prize*30/100;
            ticket_prize=prize-discount;
            return ticket_prize;
        }
        else{
            return prize;
        }
    }
}

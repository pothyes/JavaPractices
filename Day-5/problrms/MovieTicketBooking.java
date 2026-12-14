import java.util.Scanner;

class Ticket{
    double price;
    int Seats;
    String MovieName;
    Ticket(double price,int Seats, String MovieName){
        this.price=price;
        this.Seats=Seats;
        this.MovieName= MovieName;
    }
    void CalculatePrice(){

    }
}
class NormalTicket extends Ticket{
    NormalTicket(double price,int Seats, String MovieName){
        super(price, Seats,MovieName);
    }
    void CalculatePrice(){
        double TicketPrice=price*Seats;
         System.out.println("Movie Name : "+MovieName);
        System.out.println("Total Ticket price : "+TicketPrice);
    }
}
class GoldenTicket extends Ticket{
    GoldenTicket(double price,int Seats, String MovieName){
        super(price,Seats,MovieName);
    }
    void CalculatePrice(){
        if(Seats>5){
             double TicketPrice=price*Seats;
             double offer=TicketPrice*0.1;
             double offerPrice=TicketPrice-offer;
             System.out.println("Movie Name : "+MovieName);
        System.out.println("Total Ticket price : "+TicketPrice);
        System.out.println("Offer Amount : "+offer);
        System.out.println("Offer price : "+offerPrice);
        }
        else{
             double TicketPrice=price*Seats;
              System.out.println("Movie Name : "+MovieName);
        System.out.println("Total Ticket price : "+TicketPrice);
        }
    }
}


public class MovieTicketBooking {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a movie name");
        String name=scan.nextLine();
        System.out.println("enter a 1.normal seat 2.golden Seats");
        int n=scan.nextInt();
        System.out.println("Enter a number a Tickets");
        int  seats=scan.nextInt();
        double TicketPrice;
        Ticket t;
        if(n==1){
            TicketPrice=150;
            t=new NormalTicket(TicketPrice, seats,name);
            t.CalculatePrice();
        }
        else{
            TicketPrice=300;
            t=new GoldenTicket(TicketPrice, seats,name);
            t.CalculatePrice();
        }
        scan.close();
    }
}

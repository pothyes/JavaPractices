import java.util.Scanner;

class cinima{

     private int totalSeats;
     private int bookedSeats;
     cinima(int totalSeats,int bookedSeats){
        this.bookedSeats=bookedSeats;
        this.totalSeats=totalSeats;
     }
     public void bookTickets(int count){
        if(count<=0){
            System.out.println("Invalid Seat Selection");
        }
        else if(totalSeats<bookedSeats+count){
            System.out.println("House Full");
        }
        else{
            bookedSeats+=count;
            System.out.println(count +"Ticket booked Success fully");
        }
     }
     public void cancelSeats(int count){
        if(count<=0 || bookedSeats<count ){
            System.out.println("invalid Selection");
        }
        else{
            bookedSeats-=count;
            System.out.println(count+" Seat canseled Succesfully");
        }
     }

     public void AvailbleSeats(){

        System.out.println("Total Availble Seats :" +(totalSeats-bookedSeats) );
     }

     void setTotalseats(int totalSeats){
        this.totalSeats=totalSeats;
     }
     int getTotalSeats(){
        return totalSeats;
     }
     void setbookedSeats(int bookedSeats){
        this.bookedSeats=bookedSeats;
     }
     int getbookedSeats(){
        return bookedSeats;
     }

}



public class TicketBooking {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n;
        
         int booked = 0;
          cinima c=new cinima(50, booked);

        do{
            System.out.println("1.booked Seats  2.Cancel Seats  3.Availble Seats");
            n=scan.nextInt();

            switch(n){
                case 1:
                    System.out.println("enter a booked Seats");
                    booked =scan.nextInt();
                   
                    c.bookTickets(booked);
                    break;
                case 2:
                    System.out.println("Enter a cancel tickets ");
                    int cancel=scan.nextInt();
                    c.cancelSeats(cancel);
                    break;
                case 3:
                    c.AvailbleSeats();
                    break;

            }
        }while(n<=3);

        
    }
}

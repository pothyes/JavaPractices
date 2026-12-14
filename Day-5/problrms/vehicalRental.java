import java.util.Scanner;

class vehical{
    int price;
    int hour;
    vehical(int price,int hour){
        this.price=price;
        this.hour=hour;
    }
   void calculateFare(){

    }
} 
class twoWheel extends vehical{
twoWheel(int price,int hour){
    super(price,hour);
}
    void calculateFare(){
        int ToatalAmount=price*hour;
        System.out.println("rental hour : "+hour);
        System.out.println("rental Amount per day : "+price);
        System.out.println("Total Amount : "+ToatalAmount);
    }
}

class bike extends twoWheel{
    boolean isHelmet;
    bike(int price,int hour,boolean isHelmet){
        
        
        super(price, hour);
        this.isHelmet=isHelmet;
        
    }
    void calculateFare(){
        int ToatalAmount;

        if(isHelmet){
           int helmetAmount=50;
        ToatalAmount=price*hour+helmetAmount;
        System.out.println("rental hour : "+hour);
        System.out.println("rental Amount per day : "+price);
        System.out.println("Total Amount : "+ToatalAmount);
        }
    else{
            ToatalAmount=price*hour;
        System.out.println("rental hour : "+hour);
        System.out.println("rental Amount per day : "+price);
        System.out.println("Total Amount : "+ToatalAmount);
        }
        }
    }
class fourwheel extends vehical{
    fourwheel(int price,int hour){
        super(price,hour);
    }
    void calculateFare(){
        int ToatalAmount=price*hour;
        System.out.println("rental hour : "+hour);
        System.out.println("rental Amount per day : "+price);
        System.out.println("Total Amount : "+ToatalAmount);
    }
}

public class vehicalRental {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a 1.Two wheeler  2.Bike  3. Fourwheeler");
        int n=scan.nextInt();
        System.out.println("Enter a hour");
        int hour=scan.nextInt();
        vehical v;
        int price;
        switch (n) {
            case 1:
                 price=20;
                    v=new twoWheel(price, hour);
                    v.calculateFare();
                break;
            case 2:
                System.out.println("You have a helmet .... yse /no");
                scan.nextLine();
                String s=scan.nextLine();
                boolean isHelmet=s.equalsIgnoreCase("yes");
                
                

                 
                 if(isHelmet){
                    price=20;
                    v=new bike(price, hour,isHelmet);
                    v.calculateFare();
                 }
                 else{
                     price=20;
                    v=new bike(price, hour,isHelmet);
                    v.calculateFare();
                 }
                break;
                 case 3:
                    price= 100;
                     v=new fourwheel(price, hour);
                    v.calculateFare();
                 break;
            default:
                System.out.println("Error");
                break;
        }
    }
}

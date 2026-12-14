import java.util.Scanner;

class order{
   double prize;
   order(double prize){
    this.prize=prize;
   }

    void calculateFnalPrize(){

    }
}
class regularCustomer extends order{
    regularCustomer(double prize){
        super(prize);
        }
    void calculateFnalPrize(){
        
         double offer=prize*0.02;
         System.out.println("Offer "+offer);
        double totalPrize=prize-offer;
         System.out.println("Final amount"+totalPrize);

    }
}

class primeCustomer extends order{
    primeCustomer(double prize){
        super(prize);
    }
    void calculateFnalPrize(){
        double offer=prize*0.05;
         System.out.println("Offer "+offer);
        double totalPrize=prize-offer;
         System.out.println("Final amount"+totalPrize);

    }
}

public class DiscountSystem {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a product prize");
        double prize=scan.nextDouble();
        scan.nextLine();
        System.out.println("You are 1.prime user 2.General user");
        int n=scan.nextInt();
        order p;

        if(n==1){
            p=new primeCustomer(prize);
            p.calculateFnalPrize();
        }
        else{
            p=new regularCustomer(prize);
            p.calculateFnalPrize();
        }
        
    }
}

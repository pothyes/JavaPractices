import java.util.Scanner;
    
class payment{
    double withdrawAmount;
        payment(double withdrawAmount){
            this.withdrawAmount=withdrawAmount;
        }
     
     double finalAmount;
    
    void processPayment(double withdrawAmount){
        System.out.println("Payment processing...");
    }
}

class creditCard extends payment{
    @Override
    
    void processPayment(double withdrawAmount){L
        System.out.println("credit card payment is 2% tax....");

        double tax=withdrawAmount*0.2;
        System.out.println(" tax Amount : "+tax);
        finalAmount=tax+withdrawAmount;
        
    }
}

class paypal extends payment{
    @Override
    void processPayment(){
        System.out.println("paypal payment no tax");
        finalAmount=withdrawAmount;
    }
}



class Employee{
    
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a payment method");
        System.out.println("1.creditcard");
        System.out.println("2.Paypal");
        int n=scan.nextInt();
        scan.nextLine();
              payment p;
        

        System.out.println("Enter a withdraw amount");
       double withdrawAmount=scan.nextDouble();

  

        switch(n){
            case 1:
                p=new creditCard();
                break;
            case 2:
                p=new paypal();
                break;
                

        }
        
    }
}
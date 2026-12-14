import java.util.Scanner;

class Consumer{
    String ConsumerName;
    double Units;
    Consumer(String ConsumerName,double Units){
        this.ConsumerName=ConsumerName;
        this.Units=Units;
    }
    void calculateBill(){

    }
}

class DomesticConsumer extends Consumer{
    DomesticConsumer(String ConsumerName,double Units){
        super(ConsumerName, Units);
    }
    void calculateBill(){
        System.out.println(".....Domestic Consumer......");
        System.out.println("Name  :  "+ConsumerName);
         System.out.println("Total Units consumer : "+Units);
        double PerUnit;
        if(Units>100){
            PerUnit=2;
            double ExtraUnit=Units-100;
            
            double Bill1=PerUnit*100;
            double Bill2=ExtraUnit*3;
            double TotalBill=Bill1+Bill2;
            System.out.println("Total bill :  "+TotalBill);
            

        }
        else{
            PerUnit=2;
            double TotalBill=PerUnit*Units;
            System.out.println("Total bill :  "+TotalBill);
        }
    }
}
class ComercialConsumer extends Consumer{
    ComercialConsumer(String ConsumerName,double Units){
        super(ConsumerName, Units);
    }
    void calculateBill(){
        System.out.println(".....Comercial Consumer......");
        System.out.println("Name  :  "+ConsumerName);
        System.out.println("Total Units consumer : "+Units);
        double PerUnit=8;
        double TotalBill=PerUnit*Units;
        System.out.println("Total bill :  "+TotalBill);
    }
}

public class ElectricityBillCalculater {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=scan.nextLine();
        double units;
        Consumer c;
        System.out.println("You are 1.DomesticConsumer or 2.ComerciaConsumer");
        double n=scan.nextInt();
        if(n==1){
        
            System.out.println("Enter a total Units : ");
            units=scan.nextDouble();
            c=new DomesticConsumer(name, units);
            c.calculateBill();

        }
        else if(n==2){
           
            System.out.println("Enter a total Units : ");
            units=scan.nextDouble();
            c=new ComercialConsumer(name, units);
            c.calculateBill();
        }
    }
}

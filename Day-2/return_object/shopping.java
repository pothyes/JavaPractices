import java.util.Scanner;

class order_details{
    String customer_name;
    double orginal_amount;
    double discount_amount;
    double final_bill;

}
public class shopping {
    public static void main(String[] args) {
        order_details objm=apply_coupen();
        System.out.println("customer name : "+objm.customer_name);
        System.out.println("discount amount : " +objm.discount_amount);
        System.out.println("Total bill : "+objm.final_bill);
        
    }
    public static order_details  apply_coupen(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a customer name :");
        String name=scan.nextLine();
        System.out.println("enter a prize :");
        double amount=scan.nextDouble();
        scan.nextLine();
        System.out.println("Enter a voucher code :");
        String voucher=scan.nextLine();
        
        double discount_amount=0;
        double bill=0;

        if(amount>1000 && voucher.equalsIgnoreCase("WELCOME10")){
            discount_amount=amount*0.10;
            bill=amount-discount_amount;
        }
        else{
            
            bill=amount;
        }
        order_details obj=new order_details();
        obj.customer_name=name;
        obj.orginal_amount=amount;
        obj.discount_amount=discount_amount;
        obj.final_bill=bill;

        return obj;

    }
}

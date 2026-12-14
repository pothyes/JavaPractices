import java.util.Scanner;

class product{
    String product_name;
    double prize;
}

public class billing {
    public static void main(String[] args) {
        product obj_billing=calculate_bill();
        double final_prize=obj_billing.prize+18;
        System.out.println("the prize of the"+obj_billing.product_name+"is :" +final_prize);
        
    }
    public static product calculate_bill(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a product name");
        String name=scan.nextLine();
        System.out.println("Enter a prize");
        double prize=scan.nextDouble();

        product obj_product=new product();
        obj_product.product_name=name;
        obj_product.prize=prize;
        return obj_product;
    }
}

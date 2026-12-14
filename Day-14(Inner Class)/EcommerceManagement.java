import java.util.Scanner;


class invalidNameException extends Exception{
    String Message;
    invalidNameException(String Message){
        this.Message=Message;
    }
}

class Ecommerce{
    class product{
        void productNames() throws invalidNameException{
            System.out.println("Enter a 5 products");
            String product[]=new String[5];
            Scanner scan=new Scanner(System.in);
            for(int i=0;i<product.length;i++){
                product[i]=scan.nextLine();
            }
            for(int i=0;i<product.length;i++){
                System.out.println("product Name  "+  (i+1)  +":"+product[i]  + "  =  "  +"product Leangth : "+product[i].length());
            }
        }
    }
}



public class EcommerceManagement{
    public static void main(String args[]){
        Ecommerce e=new Ecommerce();
        Ecommerce.product p=e.new product();
        try{
            p.productNames();
        }catch(invalidNameException e1){
            System.out.println("Invalid Product"+e1.Message);
        }
    }
}
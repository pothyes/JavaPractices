package Task;

import java.util.Scanner;

class product{
    String productName;
    int price;

    void setprice(int price){
        if(price>0){
        this.price=price;
        }
        else{
            System.out.println("Invalid Value");
        }
    }
    int getprice(){
        return price;
    }

    void setProductName(String productName){
        this.productName=productName;
    }
    String getProductName(){
        return productName;
    }
}

public class productPrice {
    public static void main(String[] args) {
        product p=new product();
        System.out.println("Enter a ProductName");
        Scanner scan=new Scanner(System.in);
        String ProductName=scan.nextLine();
        p.setProductName(ProductName);
        System.out.println(p.getProductName());
        System.out.println("Enter a price");
        int price=scan.nextInt();
        p.setprice(price);
        System.out.println(p.getprice());
        
    }
}

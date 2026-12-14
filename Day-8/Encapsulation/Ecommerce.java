import java.util.Scanner;

class product{
    private String ProductId;
    private String ProductName;
    private double price;
    private int Stock;

    public void setProductId(String ProductId){
        this.ProductId=ProductId;
    }
    public String getProductId(){
        return ProductId;
    }

    public void setProductName(String ProductName){
        this.ProductName=ProductName;
    }
    public String getProductName(){
        return ProductName;
    }
    public void setprize(double price){
        this.price=price;
    }
    
     public double getprize(){
        return price;
    }
    public void setStock(int Stock){
        this.Stock=Stock;
    }
    
    public int getstock(){
        return Stock;
    }

    void buyProduck(int quantity){
        if(Stock>quantity){
        Stock-=quantity;
        System.out.println("the product has been given");
        }
        else{
            System.out.println("Product has benn  not Availble");
        }
    }

    void addStock(int quantity){
        if(quantity<0){
            System.out.println("Enter a correct quantity");
        }
        else{
        Stock+=quantity;
        }
    }
    void buydisplay(int quantity){
        
        System.out.println("The product Id : "+ProductId);
        System.out.println("Product Name : "+ProductName);
        System.out.println("The  Price : "+price*quantity);
        System.out.println("Availble stock :"+Stock);
        
    }
    void addDisplay(){
        System.out.println("The product Id : "+ProductId);
        System.out.println("Product Name : "+ProductName);
         System.out.println("Availble stock :"+Stock);
    }

}


public class Ecommerce {
    public static void main(String[] args) {
        product p=new product();
        p.setStock(100);
        Scanner scan=new Scanner(System.in);
        int n;
        do{
                String id;
                String name;
                double price;
                
                int quantity;
            
            System.out.println("1.Buy a Product  2.Add a product");
            n=scan.nextInt();
            switch(n){
                
                case 1:
                    
                    System.out.println("Enter a product ID");
                    id=scan.nextLine();

                    p.setProductId(id);
                    scan.nextLine();
                    System.out.println("enter a Name : ");
                    name=scan.nextLine();
                    p.setProductName(name);
                    System.out.println("Enter a ProductPrice");
                    price=scan.nextDouble();
                    p.setprize(price);
                    System.out.println("Enter a quantity");
                    quantity=scan.nextInt();
                    
                    p.buyProduck(quantity);

                    p.buydisplay(quantity);
                    break;
                case 2:
                    System.out.println("Enter a product ID");
                    id=scan.nextLine();
                    p.setProductId(id);
                    scan.nextLine();
                    System.out.println("enter a Name : ");
                    name=scan.nextLine();
                    p.setProductName(name);
                    System.out.println("Enter a ProductPrice");
                    price=scan.nextDouble();
                    p.setprize(price);
                    System.out.println("Enter a adding stock ");
                    quantity=scan.nextInt();
                    p.addStock(quantity);
                    p.addDisplay();
                    break;
                    }

        }while(n<=2);
        
    }
}

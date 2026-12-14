import java.util.Scanner;

abstract class FoodItem{
    private String ItemName;
    private double price;
    final double GST=0.18;
    

    public abstract double CalculatePrice(int quantity);

    public void setItemName(String ItemName){
        if(ItemName==null){
            System.out.println("Invalid Input");
        }
        else{
            this.ItemName=ItemName;
        }
    }
    public String getItemName(){ return ItemName;}

    public void setPrice(double price){
        if(price<0){
            System.out.println("Invalid Input");
        }
        else{
            this.price=price;
        }
    }

    public double getPrice(){return price;}

   

}
    class Pizza extends FoodItem{
        @Override
        public double CalculatePrice(int quantity){
          double ProductPrice= getPrice()*quantity;
          double Tax=ProductPrice*GST;
          double TotalPrice=Tax+ProductPrice;
            
            return TotalPrice;
        }
    }
    class Burger extends FoodItem{
        @Override
        public double CalculatePrice(int quantity){
          double ProductPrice= getPrice()*quantity;
          double Tax=ProductPrice*GST;
          double TotalPrice=Tax+ProductPrice;
            
            return TotalPrice;
        }
    }

    class Dessert extends FoodItem{
        @Override
        public double CalculatePrice(int quantity){
            
          double ProductPrice= getPrice()*quantity;
          double Tax=ProductPrice*GST;
          double TotalPrice=Tax+ProductPrice;
            
            return TotalPrice;
        }
    }


public class FoodOrderingSystem {
   
        public static void main(String[] args) {

            Scanner scan=new Scanner(System.in);
             int n,quantity;
            
            
            do{
            System.out.println("1.Pizza");
            System.out.println("2.Burger");
            System.out.println("3.Dessert");
            System.out.println("4.Exit");
            n=scan.nextInt();
            FoodItem f;
            switch(n){
                case 1:
                    f=new Pizza();
                    f.setPrice(200);  //pizza price
                    System.out.println("Enter a Quantity of pizza");
                    quantity=scan.nextInt();
                    System.out.println("Pizza "+quantity);
                    System.out.println("Price : "+f.getPrice());
                   System.out.println("Total Price : "+f.CalculatePrice(quantity));
                    break;
                case 2:
                    f=new Burger();
                    f.setPrice(150);   //pizza Burger
                    System.out.println("Enter a Quantity of Burger");
                    quantity=scan.nextInt();
                    System.out.println("Burger "+quantity);
                    System.out.println("Price : "+f.getPrice());
                    System.out.println("Total Price : "+f.CalculatePrice(quantity));
                    break;
                case 3:
                     f=new Dessert();
                    f.setPrice(300);   //pizza Desrt
                    System.out.println("Enter a Quantity of Dessert");
                    quantity=scan.nextInt();
                    System.out.println("Price : "+f.getPrice());
                    System.out.println("Desert "+quantity);
                    System.out.println("Total Price : "+f.CalculatePrice(quantity));
                   
                    break;
                case 4:
                    System.out.println("Thankyou for Ordering");
                    break;
                default:
                    System.out.println("Invalid Input");
            }
            }while(n<4);
            scan.close();
        }
}

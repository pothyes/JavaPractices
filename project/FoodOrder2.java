abstract class Order{
    private String FoodName;
    private double Price;
    final double pizzaPrice=150;
    final double BurgerPrice
    abstract void CalculateBill(int Quantity);
    Order(String FoodName,double Price){
        this.FoodName=FoodName;
        this.Price=Price;
    }
    void setFoodName(String FoodName){
        if(FoodName==null){
            System.out.println("Invalid Input");
        }
        else{
            this.FoodName=FoodName;
        }
    }
    void setPrice(double Price){
        if(Price<0){
            System.out.println("Ivalid Input");
        }
        else{
            this.Price=Price;
        }
    }
    String getFoodName(){return FoodName;}
    double getPrice(){return Price ;}

}

class Pizza extends Order{
    Pizza(String FoodName,double Price){
        super(FoodName, Price);
    }
    @Override
    void CalculateBill(int Quantity) {
        
        
    }
}


public class FoodOrder2 {
    public static void main(String[] args) {
        
    }
}

abstract class FoodItem{
    private String Name;
    private double Price;

    FoodItem(String Name,Double Price){
        if(Name==null){
            System.out.println("Invalid Input");
        }
        else{
            this.Name=Name;
        }

        this.Price=Price;
        
 }

     abstract double CalculateBill();
}

class Pizza extends FoodItem{
    Pizza(String Name,double Price){
        super(Name,Price);
    }
    @Override
    double CalculateBill() {
        
        return 0;
    }
}


public class FoodOrder {
    public static void main(String[] args) {
        
    }
}

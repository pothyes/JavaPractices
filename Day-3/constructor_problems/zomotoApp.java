import java.util.Scanner;

public class zomotoApp {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a food name");
        String food_name=scan.nextLine();
        System.out.println("Enter a prize ");
        double prize= scan.nextDouble();

        fooditem obj_fooditem=new fooditem(food_name,prize);

        System.out.println("food name : "+food_name);
        System.out.println("size :"+obj_fooditem.size);


        double Tax = +Delvier_Service.calculte_tax(prize);
        System.out.println("total amount : " +Delvier_Service.generate_bill(obj_fooditem,Tax));

    }

}
class fooditem{
    String food_name;
    double prize;
    String size;

    fooditem(String food_name,double prize){
        this.food_name=food_name;
        this.prize=prize;

        if(prize>300){
            size="Jumbo";
        }
        else{
            size="Regular";
        }
    }
}
class Delvier_Service{

  public static  double calculte_tax(double prize){
    
    return prize * 0.05;
    }
    public static double generate_bill(fooditem item,double tax){

        
        double final_prize=item.prize+tax;
        
        
        if(final_prize >300){
        System.out.println("delivery : free");
        }
        else{
            System.out.println("delivery : paid");
        }
        return final_prize;
    }
}


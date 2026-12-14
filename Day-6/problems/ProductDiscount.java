package problems;


interface Discount{
    double applyDiscount(double price);
}
abstract class product{
    String name;
    double price;
    product(String name,double price){
        this.name=name;
        this.price=price;
    }
    abstract double getprice();
    public void showFinalprice(){
        getprice();
    }
}

    class Electronics extends product implements Discount{

        Electronics(String name,double price){
            super(name, price);
            System.out.println(name);
            System.out.println((price));
        }
        @Override
        double getprice() {
            return price; 
        }
        @Override
        static public double applyDiscount(double price) {
            
            return price-(price *0.1);
        }

        
        }
    

public class ProductDiscount {
    public static void main(String[] args) {
        product p;
        int i=100;
        p=new Electronics("TV", 2000);
        p.getprice();
        System.out.println(applyDiscount);
    }
}

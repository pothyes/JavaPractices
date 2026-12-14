import java.util.Scanner;

class car{
    int CarId;
    String CarName;
    double CarPrice;

    void SetCar( int CarId,String CarName,double CarPrice){
        this.CarId=CarId;
        this.CarName=CarName;
        this.CarPrice=CarPrice;
    }
    void Display(){
        System.out.println("ID    : "+CarId);
        System.out.println("Car Name : "+CarName);
        System.out.println("Price : "+CarPrice);
    }
    
}

public class CarManagement{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        car c[]=new car[3];
       
        for(int i=0;i<c.length;i++){
            c[i]=new car();
            System.out.println("Enter  a Car ID ");
            c[i].CarId=scan.nextInt();
            scan.nextLine();
            System.out.println("Enter a Car Name ");
            c[i].CarName=scan.nextLine();
            System.out.println("Enter a  Car Price ");
            c[i].CarPrice=scan.nextDouble();

             c[i].SetCar(c[i].CarId, c[i].CarName,c[i].CarPrice);
           

        }
        for(int i=0;i<c.length;i++){ 
            c[i].Display();
        }
        double Max=c[0].CarPrice;
        int i;
        int temp=0;
        for(i=1;i<c.length;i++){
             Max=c[0].CarPrice;
            if(Max<c[i].CarPrice){
                Max=c[i].CarPrice;
                temp=i;

            }  
        }
        System.out.println("===Most Expensive Car===");
        System.out.println("Car Price : "+Max);
        System.out.println("Car Name :"+c[temp].CarName);
    }
}
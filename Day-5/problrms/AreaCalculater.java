import java.util.Scanner;

class shape{
    void calculteArea(){
        System.out.println("Calcuation is process");
    }
}
class circle extends shape{
    double radius;
    circle(double radius){
        this.radius=radius;
    }
    void calculteArea(){
        

        double area=(Math.PI)*radius*radius;
        System.out.println(area);
    }
}
class rectangle extends shape{
    double leangth;
    double width;
    rectangle(double leangth,double width){
        this.leangth=leangth;
        this.width=width;
        
    }
    void calculteArea(){
       double area=leangth*width;
       System.out.println(area);
    }
}


public class AreaCalculater {
    
    public static void main(String[] args) {
       //2
       //  System.out.println(Math.PI);

        System.out.println("enter to find a area....");
        System.out.println(  "  1. circle   2.rectangle  ");
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        shape s;
        
        
        if(n==1){
            System.out.println("enter a radius ");
             double radius=scan.nextDouble();
            
            s=new circle(radius); 
             s.calculteArea();
           
            
            
        }
        else{
            System.out.println("Enter a leangth");
            double length=scan.nextDouble();
            System.out.println("Enter a breath");
            double width=scan.nextDouble();
            s=new rectangle(length,width);
            s.calculteArea();
        


            
           
        }
        scan.close();
    }
}

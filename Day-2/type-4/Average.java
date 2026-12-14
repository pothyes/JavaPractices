import java.util.Scanner;
public class Average {
   public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    int a=scan.nextInt();
    int b=scan.nextInt();
    Average obj=new Average();

    System.out.println("Average "+obj.avg(a,b));
    
   } 
   public int avg(int num1,int num2){
    int add=num1+num2;
    int result=add/2;
    return result;
   }
}

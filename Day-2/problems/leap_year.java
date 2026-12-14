import java.util.Scanner;

public class leap_year {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num1=scan.nextInt();
        int num2=scan.nextInt();
        System.out.println("total leap years "+leap(num1,num2));

    }
    public static int leap(int start,int stop){
        int count=0;
        System.out.println("leap years");
        for(int i=start;i<=stop;i++){
            if(i%4==0 && i%100!=0 ||(i%400==0)){
                count++;
                System.out.println(i);
            }
        }
        return count;
        
    }
}

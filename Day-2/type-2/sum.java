import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
            Scanner scan=new Scanner(System.in);
            int num1=scan.nextInt();
            int num2=scan.nextInt();
            sum obj=new sum();
            obj.two_sum(num1,num2);
        
    }
    public void two_sum(int a,int b){
        System.out.println(a+b);
    }
}

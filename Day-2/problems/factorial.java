package problems;

import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        System.out.println("Eneter a number");
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        System.out.println("the factorial value of "+a+" ="+calculate_factorial(a));
    }
    public static int calculate_factorial(int num){
        int sum=1;
        for(int i=1;i<=num;i++){
            sum=sum*i;
        }
        return sum;
    }
}
